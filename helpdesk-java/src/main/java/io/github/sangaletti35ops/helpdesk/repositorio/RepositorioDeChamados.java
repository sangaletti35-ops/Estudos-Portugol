package io.github.sangaletti35ops.helpdesk.repositorio;

import io.github.sangaletti35ops.helpdesk.dominio.Chamado;

import java.util.List;
import java.util.Optional;

/**
 * Onde os chamados ficam guardados.
 *
 * <p>É uma interface para que o serviço não dependa de COMO os dados são guardados. Hoje existe a
 * implementação em memória; uma versão com banco de dados (JDBC) pode ser criada implementando
 * esta interface, sem alterar uma linha sequer do serviço.
 */
public interface RepositorioDeChamados {

    /** Reserva o próximo número de chamado, como uma sequence de banco de dados. */
    long proximoId();

    /** Insere o chamado ou, se já existir um com o mesmo id, substitui. */
    void salvar(Chamado chamado);

    Optional<Chamado> buscarPorId(long id);

    /** Todos os chamados, na ordem em que foram registrados. */
    List<Chamado> listarTodos();
}
