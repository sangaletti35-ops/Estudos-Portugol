package io.github.sangaletti35ops.helpdesk.seguranca;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/**
 * Confere usuário e senha, e bloqueia a conta após tentativas erradas seguidas.
 *
 * <p>Correções em relação à versão 1, em Portugol:
 * <ul>
 *   <li>a v1 liberava o acesso se o usuário <b>OU</b> a senha estivessem certos; aqui é preciso
 *       acertar os <b>dois</b>;</li>
 *   <li>a v1 permitia tentativas infinitas, um convite a "chutar" senhas; aqui a conta é
 *       bloqueada após {@value #TENTATIVAS_MAXIMAS} erros seguidos;</li>
 *   <li>a v1 tinha a senha escrita no código; aqui só o hash da senha é guardado.</li>
 * </ul>
 *
 * <p>Não é thread-safe: pensado para a aplicação de console, com um usuário por vez.
 */
public final class Autenticador {

    public static final int TENTATIVAS_MAXIMAS = 3;
    public static final int TAMANHO_MINIMO_DA_SENHA = 8;

    private final HashDeSenha hashDeSenha;
    private final Map<String, String> hashPorUsuario = new HashMap<>();
    private final Map<String, Integer> falhasSeguidasPorUsuario = new HashMap<>();

    /**
     * Hash conferido quando o usuário não existe. Assim a resposta demora o mesmo tempo nos dois
     * casos, e ninguém descobre, cronometrando, quais usuários existem no sistema.
     */
    private final String hashParaUsuarioInexistente;

    public Autenticador(HashDeSenha hashDeSenha) {
        this.hashDeSenha = Objects.requireNonNull(hashDeSenha, "hashDeSenha");
        this.hashParaUsuarioInexistente = hashDeSenha.gerar("usuario-inexistente");
    }

    /**
     * Cadastra um usuário ou troca a senha dele (o que também o desbloqueia).
     * Só o hash da senha é guardado.
     *
     * @throws IllegalArgumentException se o usuário estiver vazio ou a senha for curta demais
     */
    public void cadastrar(String usuario, String senha) {
        String chave = normalizar(usuario);
        if (chave.isEmpty()) {
            throw new IllegalArgumentException("O nome de usuário é obrigatório.");
        }
        if (senha == null || senha.length() < TAMANHO_MINIMO_DA_SENHA) {
            throw new IllegalArgumentException(
                    "A senha deve ter pelo menos " + TAMANHO_MINIMO_DA_SENHA + " caracteres.");
        }
        hashPorUsuario.put(chave, hashDeSenha.gerar(senha));
        falhasSeguidasPorUsuario.remove(chave);
    }

    /**
     * Tenta autenticar. O nome de usuário ignora maiúsculas/minúsculas e espaços nas pontas;
     * a senha, não.
     */
    public ResultadoLogin autenticar(String usuario, String senha) {
        Objects.requireNonNull(senha, "senha");
        String chave = normalizar(usuario);
        if (estaBloqueado(chave)) {
            return ResultadoLogin.BLOQUEADO;
        }

        String hashCadastrado = hashPorUsuario.get(chave);
        boolean usuarioExiste = hashCadastrado != null;
        // O hash é calculado SEMPRE, mesmo para usuário inexistente (ver hashParaUsuarioInexistente).
        boolean senhaConfere = hashDeSenha.confere(senha,
                usuarioExiste ? hashCadastrado : hashParaUsuarioInexistente);

        if (usuarioExiste && senhaConfere) { // na v1, em Portugol, aqui estava um "ou"
            falhasSeguidasPorUsuario.remove(chave);
            return ResultadoLogin.AUTENTICADO;
        }
        int falhasSeguidas = falhasSeguidasPorUsuario.merge(chave, 1, Integer::sum);
        return falhasSeguidas >= TENTATIVAS_MAXIMAS
                ? ResultadoLogin.BLOQUEADO
                : ResultadoLogin.CREDENCIAIS_INVALIDAS;
    }

    public boolean estaBloqueado(String usuario) {
        return falhasSeguidasPorUsuario.getOrDefault(normalizar(usuario), 0) >= TENTATIVAS_MAXIMAS;
    }

    private static String normalizar(String usuario) {
        return usuario == null ? "" : usuario.strip().toLowerCase(Locale.ROOT);
    }
}
