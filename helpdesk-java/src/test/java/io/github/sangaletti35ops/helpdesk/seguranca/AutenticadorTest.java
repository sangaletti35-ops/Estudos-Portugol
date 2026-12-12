package io.github.sangaletti35ops.helpdesk.seguranca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Locale;

import static io.github.sangaletti35ops.helpdesk.seguranca.ResultadoLogin.AUTENTICADO;
import static io.github.sangaletti35ops.helpdesk.seguranca.ResultadoLogin.BLOQUEADO;
import static io.github.sangaletti35ops.helpdesk.seguranca.ResultadoLogin.CREDENCIAIS_INVALIDAS;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Autenticador")
class AutenticadorTest {

    /** Poucas iterações deixam os testes rápidos; a lógica testada é exatamente a mesma. */
    private static final int ITERACOES_PARA_TESTE = 1_000;
    private static final String SENHA = "Suporte@2026";

    private Autenticador autenticador;

    @BeforeEach
    void cadastrarAdmin() {
        autenticador = new Autenticador(new HashDeSenha(ITERACOES_PARA_TESTE));
        autenticador.cadastrar("admin", SENHA);
    }

    private void errarTodasAsTentativas(String usuario) {
        for (int i = 0; i < Autenticador.TENTATIVAS_MAXIMAS; i++) {
            autenticador.autenticar(usuario, "senha-errada");
        }
    }

    @Test
    @DisplayName("autentica com usuário e senha corretos")
    void autenticaComCredenciaisCorretas() {
        assertEquals(AUTENTICADO, autenticador.autenticar("admin", SENHA));
    }

    @Nested
    @DisplayName("regressão da v1 (Portugol), que usava OU no lugar de E")
    class RegressaoDaV1 {

        @Test
        @DisplayName("usuário certo com senha errada NÃO entra")
        void usuarioCertoComSenhaErrada() {
            assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", "qualquer-coisa"));
        }

        @Test
        @DisplayName("senha certa com usuário errado NÃO entra")
        void senhaCertaComUsuarioErrado() {
            assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("visitante", SENHA));
        }
    }

    @Test
    @DisplayName("usuário ignora maiúsculas e espaços nas pontas; a senha diferencia maiúsculas")
    void normalizacaoDoUsuario() {
        assertEquals(AUTENTICADO, autenticador.autenticar("  ADMIN ", SENHA));
        assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", SENHA.toUpperCase(Locale.ROOT)));
    }

    @Test
    @DisplayName("senha vazia não autentica")
    void senhaVazia() {
        assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", ""));
    }

    @Test
    @DisplayName("usuário inexistente recebe a mesma resposta que senha errada (não revela quem existe)")
    void usuarioInexistente() {
        assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("ninguem", "senha-errada"));
        assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", "senha-errada"));
    }

    @Nested
    @DisplayName("bloqueio por tentativas")
    class Bloqueio {

        @Test
        @DisplayName("bloqueia na 3ª falha seguida, e a partir daí nem a senha correta funciona")
        void bloqueiaNaTerceiraFalha() {
            assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", "errada-1"));
            assertEquals(CREDENCIAIS_INVALIDAS, autenticador.autenticar("admin", "errada-2"));
            assertEquals(BLOQUEADO, autenticador.autenticar("admin", "errada-3"));

            assertTrue(autenticador.estaBloqueado("admin"));
            assertEquals(BLOQUEADO, autenticador.autenticar("admin", SENHA));
        }

        @Test
        @DisplayName("um login correto zera a contagem de falhas")
        void loginCorretoZeraFalhas() {
            autenticador.autenticar("admin", "errada-1");
            autenticador.autenticar("admin", "errada-2");
            autenticador.autenticar("admin", SENHA);

            autenticador.autenticar("admin", "errada-3");
            autenticador.autenticar("admin", "errada-4");

            assertFalse(autenticador.estaBloqueado("admin"));
        }

        @Test
        @DisplayName("o bloqueio de uma conta não afeta as outras")
        void bloqueioIsolado() {
            autenticador.cadastrar("maria", "outra-senha-forte");
            errarTodasAsTentativas("admin");

            assertEquals(AUTENTICADO, autenticador.autenticar("maria", "outra-senha-forte"));
        }

        @Test
        @DisplayName("cadastrar uma nova senha desbloqueia a conta")
        void novaSenhaDesbloqueia() {
            errarTodasAsTentativas("admin");

            autenticador.cadastrar("admin", "nova-senha-forte");

            assertEquals(AUTENTICADO, autenticador.autenticar("admin", "nova-senha-forte"));
        }
    }

    @Nested
    @DisplayName("ao cadastrar")
    class AoCadastrar {

        @ParameterizedTest(name = "usuário [{0}]")
        @NullAndEmptySource
        @ValueSource(strings = {"   "})
        @DisplayName("exige nome de usuário")
        void exigeUsuario(String usuario) {
            assertThrows(IllegalArgumentException.class, () -> autenticador.cadastrar(usuario, "senha-forte-123"));
        }

        @Test
        @DisplayName("exige senha com pelo menos 8 caracteres")
        void exigeSenhaMinima() {
            assertThrows(IllegalArgumentException.class, () -> autenticador.cadastrar("joao", "1234567"));
            assertThrows(IllegalArgumentException.class, () -> autenticador.cadastrar("joao", null));
            assertDoesNotThrow(() -> autenticador.cadastrar("joao", "12345678"));
        }
    }
}
