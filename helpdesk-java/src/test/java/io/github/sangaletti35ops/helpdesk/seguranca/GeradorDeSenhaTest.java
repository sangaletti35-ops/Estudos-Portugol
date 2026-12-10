package io.github.sangaletti35ops.helpdesk.seguranca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("GeradorDeSenha")
class GeradorDeSenhaTest {

    private static final int AMOSTRAS = 1_000;

    @Test
    @DisplayName("gera no formato xxxx-xxxx-xxxx, só com caracteres permitidos")
    void formato() {
        String caractere = "[" + GeradorDeSenha.CARACTERES_PERMITIDOS + "]";
        String formato = caractere + "{4}-" + caractere + "{4}-" + caractere + "{4}";

        for (int i = 0; i < AMOSTRAS; i++) {
            String senha = GeradorDeSenha.gerar();
            assertTrue(senha.matches(formato), "fora do formato: " + senha);
        }
    }

    @Test
    @DisplayName("não usa caracteres que se confundem na leitura (0, O, 1, l, I)")
    void semCaracteresAmbiguos() {
        for (char ambiguo : "0O1lI".toCharArray()) {
            assertEquals(-1, GeradorDeSenha.CARACTERES_PERMITIDOS.indexOf(ambiguo), "contém " + ambiguo);
        }
    }

    @Test
    @DisplayName("não repete senhas: 1.000 geradas, 1.000 diferentes")
    void naoRepete() {
        Set<String> senhas = new HashSet<>();
        for (int i = 0; i < AMOSTRAS; i++) {
            senhas.add(GeradorDeSenha.gerar());
        }

        assertEquals(AMOSTRAS, senhas.size());
    }

    @Test
    @DisplayName("gera senhas aceitas pela política do Autenticador")
    void atendeAPoliticaDeSenha() {
        assertTrue(GeradorDeSenha.gerar().length() >= Autenticador.TAMANHO_MINIMO_DA_SENHA);
    }
}
