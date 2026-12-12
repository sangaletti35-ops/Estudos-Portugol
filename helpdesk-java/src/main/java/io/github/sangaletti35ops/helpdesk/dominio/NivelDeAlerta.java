package io.github.sangaletti35ops.helpdesk.dominio;

/** Situação geral da fila, do ponto de vista de quem gerencia o suporte. */
public enum NivelDeAlerta {
    SEM_PENDENCIAS("OK", "Nenhum chamado pendente."),
    NORMAL("OK", "Somente chamados de baixa prioridade pendentes."),
    ATENCAO("ATENÇÃO", "Existem chamados de prioridade média pendentes."),
    CRITICO("CRÍTICO", "Existem chamados críticos que exigem atenção imediata!");

    private final String rotulo;
    private final String mensagem;

    NivelDeAlerta(String rotulo, String mensagem) {
        this.rotulo = rotulo;
        this.mensagem = mensagem;
    }

    public String rotulo() {
        return rotulo;
    }

    public String mensagem() {
        return mensagem;
    }
}
