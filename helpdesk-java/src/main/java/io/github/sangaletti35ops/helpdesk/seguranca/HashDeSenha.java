package io.github.sangaletti35ops.helpdesk.seguranca;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;

/**
 * Transforma senhas em hashes PBKDF2 com salt, para que nenhuma senha seja guardada em texto puro.
 *
 * <ul>
 *   <li><b>Hash</b>: caminho de mão única. Dá para conferir uma senha, mas não para recuperá-la.</li>
 *   <li><b>Salt</b>: bytes aleatórios por senha. Duas pessoas com a mesma senha ficam com hashes
 *       diferentes, e tabelas de hashes pré-calculados deixam de servir para o atacante.</li>
 *   <li><b>Iterações</b>: o cálculo é repetido muitas vezes de propósito, para tornar caro
 *       testar milhões de senhas por força bruta.</li>
 * </ul>
 *
 * <p>Formato guardado: {@code iteracoes:saltBase64:hashBase64}. Guardar as iterações junto do hash
 * permite aumentar o custo no futuro sem invalidar as senhas já cadastradas.
 */
public final class HashDeSenha {

    /** Valor recomendado pela OWASP (Password Storage Cheat Sheet) para PBKDF2-HMAC-SHA256. */
    public static final int ITERACOES_RECOMENDADAS = 600_000;

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int BYTES_DE_SALT = 16;
    private static final int BITS_DO_HASH = 256;

    private final int iteracoes;
    private final SecureRandom aleatorio = new SecureRandom();

    public HashDeSenha() {
        this(ITERACOES_RECOMENDADAS);
    }

    /** Permite reduzir o custo nos testes automatizados, onde a velocidade importa mais. */
    public HashDeSenha(int iteracoes) {
        if (iteracoes < 1) {
            throw new IllegalArgumentException("O número de iterações deve ser positivo.");
        }
        this.iteracoes = iteracoes;
    }

    /** Gera o hash de uma senha, com um salt aleatório novo. */
    public String gerar(String senha) {
        Objects.requireNonNull(senha, "senha");
        byte[] salt = new byte[BYTES_DE_SALT];
        aleatorio.nextBytes(salt);
        byte[] hash = calcular(senha, salt, iteracoes);

        Base64.Encoder base64 = Base64.getEncoder();
        return iteracoes + ":" + base64.encodeToString(salt) + ":" + base64.encodeToString(hash);
    }

    /** Diz se a senha informada corresponde ao hash guardado. */
    public boolean confere(String senha, String hashGuardado) {
        Objects.requireNonNull(senha, "senha");
        String[] partes = Objects.requireNonNull(hashGuardado, "hashGuardado").split(":");
        if (partes.length != 3) {
            throw new IllegalArgumentException("Hash guardado em formato inválido.");
        }
        int iteracoesGuardadas = Integer.parseInt(partes[0]);
        byte[] salt = Base64.getDecoder().decode(partes[1]);
        byte[] esperado = Base64.getDecoder().decode(partes[2]);

        byte[] calculado = calcular(senha, salt, iteracoesGuardadas);
        // Comparação em tempo constante: o tempo de resposta não revela quantos bytes "acertaram".
        return MessageDigest.isEqual(esperado, calculado);
    }

    private static byte[] calcular(String senha, byte[] salt, int iteracoes) {
        PBEKeySpec especificacao = new PBEKeySpec(senha.toCharArray(), salt, iteracoes, BITS_DO_HASH);
        try {
            return SecretKeyFactory.getInstance(ALGORITMO).generateSecret(especificacao).getEncoded();
        } catch (GeneralSecurityException e) {
            // Todo Java é obrigado a oferecer este algoritmo (ver Javadoc de SecretKeyFactory).
            throw new IllegalStateException("Algoritmo " + ALGORITMO + " indisponível nesta JVM.", e);
        } finally {
            especificacao.clearPassword();
        }
    }
}
