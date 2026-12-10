package io.github.sangaletti35ops.helpdesk.dominio;

import java.util.Map;

/**
 * Números consolidados dos chamados, para o relatório gerencial.
 *
 * <p>Total, abertos e resolvidos são <em>calculados</em> a partir das contagens em vez de
 * guardados à parte: assim nunca ficam inconsistentes entre si.
 *
 * @param porCategoria         quantidade de chamados (abertos e resolvidos) por categoria
 * @param abertosPorPrioridade quantidade de chamados ainda abertos, por prioridade
 */
public record Resumo(Map<Categoria, Long> porCategoria, Map<Prioridade, Long> abertosPorPrioridade) {

    public Resumo {
        // Cópias imutáveis: quem criou o resumo não consegue alterá-lo depois.
        porCategoria = Map.copyOf(porCategoria);
        abertosPorPrioridade = Map.copyOf(abertosPorPrioridade);
    }

    public long quantidadePor(Categoria categoria) {
        return porCategoria.getOrDefault(categoria, 0L);
    }

    public long abertosCom(Prioridade prioridade) {
        return abertosPorPrioridade.getOrDefault(prioridade, 0L);
    }

    public long total() {
        return somar(porCategoria);
    }

    public long abertos() {
        return somar(abertosPorPrioridade);
    }

    public long resolvidos() {
        return total() - abertos();
    }

    /**
     * O alerta é definido pelo chamado aberto MAIS urgente.
     *
     * <p>Na versão em Portugol, com zero chamados o relatório dizia "Somente chamados de baixa
     * prioridade registrados". Aqui, não ter pendências é um caso próprio.
     */
    public NivelDeAlerta alerta() {
        if (abertosCom(Prioridade.ALTA) > 0) {
            return NivelDeAlerta.CRITICO;
        }
        if (abertosCom(Prioridade.MEDIA) > 0) {
            return NivelDeAlerta.ATENCAO;
        }
        if (abertos() > 0) {
            return NivelDeAlerta.NORMAL;
        }
        return NivelDeAlerta.SEM_PENDENCIAS;
    }

    private static long somar(Map<?, Long> contagens) {
        return contagens.values().stream().mapToLong(Long::longValue).sum();
    }
}
