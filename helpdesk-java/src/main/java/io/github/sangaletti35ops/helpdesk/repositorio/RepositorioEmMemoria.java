package io.github.sangaletti35ops.helpdesk.repositorio;

import io.github.sangaletti35ops.helpdesk.dominio.Chamado;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Guarda os chamados na memória do programa: os dados se perdem quando ele é encerrado.
 *
 * <p>Não é thread-safe: pensado para a aplicação de console, com um usuário por vez.
 */
public final class RepositorioEmMemoria implements RepositorioDeChamados {

    /** {@link LinkedHashMap} mantém a ordem de inserção, mesmo quando um chamado é substituído. */
    private final Map<Long, Chamado> chamadosPorId = new LinkedHashMap<>();
    private long ultimoId;

    @Override
    public long proximoId() {
        ultimoId++;
        return ultimoId;
    }

    @Override
    public void salvar(Chamado chamado) {
        Objects.requireNonNull(chamado, "chamado");
        chamadosPorId.put(chamado.id(), chamado);
    }

    @Override
    public Optional<Chamado> buscarPorId(long id) {
        return Optional.ofNullable(chamadosPorId.get(id));
    }

    @Override
    public List<Chamado> listarTodos() {
        return List.copyOf(chamadosPorId.values());
    }
}
