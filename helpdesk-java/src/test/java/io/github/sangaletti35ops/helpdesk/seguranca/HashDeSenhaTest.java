package io.github.sangaletti35ops.helpdesk.seguranca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("HashDeSenha")
class HashDeSenhaTest {

    private final HashDeSenha hashDeSenha = new HashDeSenha(1_000);

    @Test
    @DisplayName("confere a senha certa e recusa qualquer outra")
    void confereSoASenhaCerta() {
        String hash = hashDeSenha.gerar("Senha@123");

        assertTrue(hashDeSenha.confere("Senha@123", hash));
        assertFalse(hashDeSenha.confere("senha@123", hash));
        assertFalse(hashDeSenha.confere("Senha@1234", hash));
        assertFalse(hashDeSenha.confere("", hash));
    }

    @Test
    @DisplayName("a mesma senha gera hashes diferentes a cada vez (salt aleatório)")
    void saltAleatorio() {
        assertNotEquals(hashDeSenha.gerar("mesma-senha"), hashDeSenha.gerar("mesma-senha"));
    }

    @Test
    @DisplayName("guarda iterações, salt e hash, e nunca a senha em si")
    void formatoGuardado() {
        String hash = hashDeSenha.gerar("minha-senha-secreta");
        String[] partes = hash.split(":");

        assertEquals(3, partes.length);
        assertEquals("1000", partes[0]);
        assertEquals(16, Base64.getDecoder().decode(partes[1]).length, "salt de 16 bytes");
        assertEquals(32, Base64.getDecoder().decode(partes[2]).length, "hash de 256 bits");
        assertFalse(hash.contains("minha-senha-secreta"));
    }

    @Test
    @DisplayName("confere com as iterações gravadas no hash: dá para aumentar o custo sem invalidar senhas antigas")
    void usaAsIteracoesGravadas() {
        String hashAntigo = new HashDeSenha(500).gerar("senha-antiga");

        assertTrue(new HashDeSenha(2_000).confere("senha-antiga", hashAntigo));
    }

    @Test
    @DisplayName("por padrão, usa as iterações recomendadas pela OWASP")
    void padraoRecomendadoPelaOwasp() {
        String hash = new HashDeSenha().gerar("qualquer-senha");

        assertTrue(hash.startsWith(HashDeSenha.ITERACOES_RECOMENDADAS + ":"));
    }

    @ParameterizedTest(name = "hash [{0}]")
    @ValueSource(strings = {"", "abc", "1:2", "1:2:3:4", "x:AAAA:AAAA", "1:@@@@:AAAA"})
    @DisplayName("recusa hash guardado em formato inválido")
    void recusaFormatoInvalido(String hashInvalido) {
        assertThrows(IllegalArgumentException.class, () -> hashDeSenha.confere("senha", hashInvalido));
    }

    @ParameterizedTest(name = "iterações {0}")
    @ValueSource(ints = {0, -1})
    @DisplayName("exige número de iterações positivo")
    void exigeIteracoesPositivas(int iteracoes) {
        assertThrows(IllegalArgumentException.class, () -> new HashDeSenha(iteracoes));
    }
}
