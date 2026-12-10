package io.github.sangaletti35ops.helpdesk.dominio;

/**
 * Urgência do chamado.
 *
 * <p>A ordem de declaração importa: vai da MENOS para a MAIS urgente. Todo enum em Java é
 * {@link Comparable} pela ordem de declaração, então {@code ALTA.compareTo(BAIXA) > 0} — e a fila
 * de atendimento usa isso para colocar os chamados urgentes na frente.
 */
public enum Prioridade {
    BAIXA("Baixa"),
    MEDIA("Média"),
    ALTA("Alta");

    private final String rotulo;

    Prioridade(String rotulo) {
        this.rotulo = rotulo;
    }

    /** Nome para exibir ao usuário. */
    public String rotulo() {
        return rotulo;
    }
}
