package io.github.sangaletti35ops.helpdesk.dominio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Chamado")
class ChamadoTest {

    private static final Instant ABERTURA = Instant.parse("2026-12-10T12:00:00Z");

    private static Chamado chamadoAberto() {
        return Chamado.abrir(1, "Impressora não liga", Categoria.HARDWARE, Prioridade.MEDIA, ABERTURA);
    }

    @Test
    @DisplayName("nasce aberto, sem data de resolução e sem espaços nas pontas da descrição")
    void nasceAberto() {
        Chamado chamado = Chamado.abrir(1, "  Impressora não liga  ", Categoria.HARDWARE,
                Prioridade.MEDIA, ABERTURA);

        assertAll(
                () -> assertEquals("Impressora não liga", chamado.descricao()),
                () -> assertTrue(chamado.estaAberto()),
                () -> assertNull(chamado.resolvidoEm()),
                () -> assertEquals(ABERTURA, chamado.abertoEm()));
    }

    @ParameterizedTest(name = "descrição [{0}]")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t", "\n"})
    @DisplayName("recusa descrição vazia ou só com espaços")
    void recusaDescricaoVazia(String descricao) {
        RegraDeNegocioException erro = assertThrows(RegraDeNegocioException.class,
                () -> Chamado.abrir(1, descricao, Categoria.REDE, Prioridade.ALTA, ABERTURA));

        assertEquals("A descrição do problema é obrigatória.", erro.getMessage());
    }

    @Test
    @DisplayName("aceita descrição no limite de tamanho e recusa um caractere a mais")
    void limiteDeTamanhoDaDescricao() {
        String noLimite = "x".repeat(Chamado.TAMANHO_MAXIMO_DA_DESCRICAO);

        assertEquals(noLimite, Chamado.validarDescricao(noLimite));
        RegraDeNegocioException erro = assertThrows(RegraDeNegocioException.class,
                () -> Chamado.validarDescricao(noLimite + "x"));
        assertEquals("A descrição deve ter no máximo 500 caracteres (foram digitados 501).", erro.getMessage());
    }

    @Test
    @DisplayName("resolver devolve uma cópia resolvida e não altera o original (imutabilidade)")
    void resolverNaoAlteraOOriginal() {
        Chamado aberto = chamadoAberto();
        Instant resolucao = ABERTURA.plus(Duration.ofHours(2));

        Chamado resolvido = aberto.resolver(resolucao);

        assertAll(
                () -> assertTrue(aberto.estaAberto(), "o original continua aberto"),
                () -> assertFalse(resolvido.estaAberto()),
                () -> assertEquals(resolucao, resolvido.resolvidoEm()),
                () -> assertEquals(aberto.id(), resolvido.id()),
                () -> assertEquals(aberto.descricao(), resolvido.descricao()));
    }

    @Test
    @DisplayName("não pode ser resolvido duas vezes")
    void naoResolveDuasVezes() {
        Chamado resolvido = chamadoAberto().resolver(ABERTURA);

        RegraDeNegocioException erro = assertThrows(RegraDeNegocioException.class,
                () -> resolvido.resolver(ABERTURA));
        assertEquals("O chamado #1 já está resolvido.", erro.getMessage());
    }

    @Test
    @DisplayName("não pode ser resolvido antes de ser aberto")
    void naoResolveAntesDeAbrir() {
        Chamado aberto = chamadoAberto();
        Instant antesDaAbertura = ABERTURA.minusSeconds(1);

        assertThrows(IllegalArgumentException.class, () -> aberto.resolver(antesDaAbertura));
    }

    @ParameterizedTest(name = "id {0}")
    @ValueSource(longs = {0, -1})
    @DisplayName("exige id positivo")
    void exigeIdPositivo(long id) {
        assertThrows(IllegalArgumentException.class,
                () -> Chamado.abrir(id, "Mouse quebrado", Categoria.HARDWARE, Prioridade.BAIXA, ABERTURA));
    }

    @Test
    @DisplayName("exige categoria, prioridade e data de abertura")
    void exigeCamposObrigatorios() {
        assertAll(
                () -> assertThrows(NullPointerException.class,
                        () -> Chamado.abrir(1, "Sem categoria", null, Prioridade.BAIXA, ABERTURA)),
                () -> assertThrows(NullPointerException.class,
                        () -> Chamado.abrir(1, "Sem prioridade", Categoria.REDE, null, ABERTURA)),
                () -> assertThrows(NullPointerException.class,
                        () -> Chamado.abrir(1, "Sem data", Categoria.REDE, Prioridade.BAIXA, null)));
    }
}
