package io.github.sangaletti35ops.helpdesk.dominio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Resumo")
class ResumoTest {

    @Test
    @DisplayName("sem chamados: tudo zero e nenhuma pendência (a v1 dizia \"somente baixa prioridade\")")
    void semChamados() {
        Resumo resumo = new Resumo(Map.of(), Map.of());

        assertAll(
                () -> assertEquals(0, resumo.total()),
                () -> assertEquals(0, resumo.abertos()),
                () -> assertEquals(0, resumo.resolvidos()),
                () -> assertEquals(0, resumo.quantidadePor(Categoria.REDE)),
                () -> assertEquals(NivelDeAlerta.SEM_PENDENCIAS, resumo.alerta()));
    }

    @ParameterizedTest(name = "abertos: alta={0}, média={1}, baixa={2} → {3}")
    @CsvSource({
            "0, 0, 0, SEM_PENDENCIAS",
            "0, 0, 2, NORMAL",
            "0, 1, 5, ATENCAO",
            "1, 0, 0, CRITICO",
            "2, 3, 4, CRITICO"
    })
    @DisplayName("o alerta é definido pelo chamado aberto mais urgente")
    void alertaPeloMaisUrgente(long alta, long media, long baixa, NivelDeAlerta esperado) {
        Resumo resumo = new Resumo(
                Map.of(Categoria.HARDWARE, alta + media + baixa),
                Map.of(Prioridade.ALTA, alta, Prioridade.MEDIA, media, Prioridade.BAIXA, baixa));

        assertEquals(esperado, resumo.alerta());
    }

    @Test
    @DisplayName("total, abertos e resolvidos são calculados a partir das contagens")
    void totaisCalculados() {
        Resumo resumo = new Resumo(
                Map.of(Categoria.HARDWARE, 2L, Categoria.REDE, 3L),
                Map.of(Prioridade.ALTA, 1L, Prioridade.BAIXA, 1L));

        assertAll(
                () -> assertEquals(5, resumo.total()),
                () -> assertEquals(2, resumo.abertos()),
                () -> assertEquals(3, resumo.resolvidos()),
                () -> assertEquals(0, resumo.quantidadePor(Categoria.SOFTWARE)),
                () -> assertEquals(0, resumo.abertosCom(Prioridade.MEDIA)));
    }

    @Test
    @DisplayName("é imutável: alterar o mapa original depois não altera o resumo")
    void imutavel() {
        Map<Categoria, Long> porCategoria = new EnumMap<>(Categoria.class);
        porCategoria.put(Categoria.REDE, 1L);
        Resumo resumo = new Resumo(porCategoria, Map.of());

        porCategoria.put(Categoria.REDE, 99L);

        assertEquals(1, resumo.quantidadePor(Categoria.REDE));
        assertThrows(UnsupportedOperationException.class,
                () -> resumo.porCategoria().put(Categoria.HARDWARE, 1L));
    }
}
