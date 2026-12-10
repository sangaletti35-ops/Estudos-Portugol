package io.github.sangaletti35ops.helpdesk.seguranca;

import java.security.SecureRandom;

/** Gera senhas temporárias aleatórias, para que nenhuma senha precise ficar escrita no código. */
public final class GeradorDeSenha {

    /** Letras e números, sem os que se confundem na leitura: 0/O e 1/l/I. */
    static final String CARACTERES_PERMITIDOS =
            "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789";

    private static final int QUANTIDADE_DE_BLOCOS = 3;
    private static final int CARACTERES_POR_BLOCO = 4;

    /** {@link SecureRandom}, e não {@code Random}: uma senha não pode ser previsível. */
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private GeradorDeSenha() {
    }

    /** Gera uma senha no formato {@code xxxx-xxxx-xxxx} (cerca de 70 bits de entropia). */
    public static String gerar() {
        StringBuilder senha = new StringBuilder();
        for (int bloco = 0; bloco < QUANTIDADE_DE_BLOCOS; bloco++) {
            if (bloco > 0) {
                senha.append('-');
            }
            for (int i = 0; i < CARACTERES_POR_BLOCO; i++) {
                int sorteado = ALEATORIO.nextInt(CARACTERES_PERMITIDOS.length());
                senha.append(CARACTERES_PERMITIDOS.charAt(sorteado));
            }
        }
        return senha.toString();
    }
}
