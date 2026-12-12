package io.github.sangaletti35ops.helpdesk.dominio;

/** Área técnica responsável por atender o chamado. */
public enum Categoria {
    HARDWARE("Hardware"),
    SOFTWARE("Software"),
    REDE("Rede");

    private final String rotulo;

    Categoria(String rotulo) {
        this.rotulo = rotulo;
    }

    /** Nome para exibir ao usuário. */
    public String rotulo() {
        return rotulo;
    }
}
