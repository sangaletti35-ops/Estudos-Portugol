package io.github.sangaletti35ops.helpdesk.dominio;

import java.time.Instant;
import java.util.Objects;

/**
 * Um chamado de suporte técnico.
 *
 * <p>É um {@code record}, portanto imutável: "resolver" um chamado não altera este objeto, cria
 * outro com a data de resolução preenchida. Objetos imutáveis são mais fáceis de testar e não
 * mudam "por baixo dos panos" enquanto outra parte do sistema os está usando.
 *
 * <p>O construtor valida todos os campos, então é impossível existir um chamado inválido.
 *
 * @param id          número do chamado (positivo)
 * @param descricao   descrição do problema, sem espaços nas pontas
 * @param categoria   área técnica responsável
 * @param prioridade  urgência
 * @param abertoEm    momento da abertura
 * @param resolvidoEm momento da resolução, ou {@code null} enquanto o chamado estiver aberto
 */
public record Chamado(
        long id,
        String descricao,
        Categoria categoria,
        Prioridade prioridade,
        Instant abertoEm,
        Instant resolvidoEm) {

    public static final int TAMANHO_MAXIMO_DA_DESCRICAO = 500;

    public Chamado {
        if (id <= 0) {
            throw new IllegalArgumentException("O id do chamado deve ser positivo: " + id);
        }
        descricao = validarDescricao(descricao);
        Objects.requireNonNull(categoria, "categoria");
        Objects.requireNonNull(prioridade, "prioridade");
        Objects.requireNonNull(abertoEm, "abertoEm");
        if (resolvidoEm != null && resolvidoEm.isBefore(abertoEm)) {
            throw new IllegalArgumentException("Um chamado não pode ser resolvido antes de ser aberto.");
        }
    }

    /** Abre um novo chamado, ainda não resolvido. */
    public static Chamado abrir(long id, String descricao, Categoria categoria, Prioridade prioridade,
                                Instant agora) {
        return new Chamado(id, descricao, categoria, prioridade, agora, null);
    }

    /**
     * Devolve uma cópia deste chamado marcada como resolvida.
     *
     * @throws RegraDeNegocioException se o chamado já estiver resolvido
     */
    public Chamado resolver(Instant agora) {
        if (!estaAberto()) {
            throw new RegraDeNegocioException("O chamado #" + id + " já está resolvido.");
        }
        return new Chamado(id, descricao, categoria, prioridade, abertoEm,
                Objects.requireNonNull(agora, "agora"));
    }

    public boolean estaAberto() {
        return resolvidoEm == null;
    }

    /**
     * Valida a descrição e a devolve sem espaços nas pontas.
     *
     * <p>É pública para que a interface possa avisar o usuário assim que ele digita, sem esperar
     * o chamado inteiro ser preenchido.
     *
     * @throws RegraDeNegocioException se a descrição estiver vazia ou for longa demais
     */
    public static String validarDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new RegraDeNegocioException("A descrição do problema é obrigatória.");
        }
        String semEspacosNasPontas = descricao.strip();
        if (semEspacosNasPontas.length() > TAMANHO_MAXIMO_DA_DESCRICAO) {
            throw new RegraDeNegocioException(String.format(
                    "A descrição deve ter no máximo %d caracteres (foram digitados %d).",
                    TAMANHO_MAXIMO_DA_DESCRICAO, semEspacosNasPontas.length()));
        }
        return semEspacosNasPontas;
    }
}
