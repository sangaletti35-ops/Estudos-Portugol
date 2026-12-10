package io.github.sangaletti35ops.helpdesk.dominio;

import java.io.Serial;

/**
 * Uma regra de negócio foi violada (ex.: descrição vazia, chamado já resolvido).
 *
 * <p>A mensagem é escrita para o usuário final, então a interface pode exibi-la como está.
 * Erros de programação (ex.: passar {@code null}) usam as exceções padrão do Java, como
 * {@link NullPointerException} e {@link IllegalArgumentException}: esses não são culpa do
 * usuário e não devem ser "tratados" com uma mensagem amigável, e sim corrigidos no código.
 */
public class RegraDeNegocioException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}
