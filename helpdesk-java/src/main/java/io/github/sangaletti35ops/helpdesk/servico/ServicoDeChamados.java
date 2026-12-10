package io.github.sangaletti35ops.helpdesk.servico;

import io.github.sangaletti35ops.helpdesk.dominio.Categoria;
import io.github.sangaletti35ops.helpdesk.dominio.Chamado;
import io.github.sangaletti35ops.helpdesk.dominio.Prioridade;
import io.github.sangaletti35ops.helpdesk.dominio.RegraDeNegocioException;
import io.github.sangaletti35ops.helpdesk.dominio.Resumo;
import io.github.sangaletti35ops.helpdesk.repositorio.RepositorioDeChamados;

import java.time.Clock;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Regras de negócio do Help Desk: registrar, priorizar, resolver e resumir chamados.
 *
 * <p>Esta classe não lê o teclado nem escreve na tela. Por isso pode ser testada isoladamente e
 * reaproveitada por qualquer interface: console, desktop (Swing), API web...
 */
public final class ServicoDeChamados {

    /**
     * Ordem da fila: prioridade mais alta primeiro; na mesma prioridade, o mais antigo primeiro
     * (quem chegou antes é atendido antes).
     */
    private static final Comparator<Chamado> ORDEM_DE_ATENDIMENTO =
            Comparator.comparing(Chamado::prioridade).reversed()
                    .thenComparing(Chamado::abertoEm)
                    .thenComparingLong(Chamado::id);

    private final RepositorioDeChamados repositorio;
    private final Clock relogio;

    /**
     * @param repositorio onde os chamados são guardados
     * @param relogio     fonte da data/hora atual; nos testes, um relógio controlado torna o
     *                    resultado previsível
     */
    public ServicoDeChamados(RepositorioDeChamados repositorio, Clock relogio) {
        this.repositorio = Objects.requireNonNull(repositorio, "repositorio");
        this.relogio = Objects.requireNonNull(relogio, "relogio");
    }

    /**
     * Registra um novo chamado, aberto no momento atual.
     *
     * @throws RegraDeNegocioException se a descrição for inválida
     */
    public Chamado registrar(String descricao, Categoria categoria, Prioridade prioridade) {
        // Valida ANTES de reservar o número, para não "queimar" ids com chamados que nem existiram.
        String descricaoValida = Chamado.validarDescricao(descricao);
        Objects.requireNonNull(categoria, "categoria");
        Objects.requireNonNull(prioridade, "prioridade");

        Chamado chamado = Chamado.abrir(repositorio.proximoId(), descricaoValida, categoria,
                prioridade, Instant.now(relogio));
        repositorio.salvar(chamado);
        return chamado;
    }

    /** Chamados abertos, na ordem em que devem ser atendidos. */
    public List<Chamado> filaDeAtendimento() {
        return repositorio.listarTodos().stream()
                .filter(Chamado::estaAberto)
                .sorted(ORDEM_DE_ATENDIMENTO)
                .toList();
    }

    /**
     * Marca o chamado como resolvido.
     *
     * @throws RegraDeNegocioException se o chamado não existir ou já estiver resolvido
     */
    public Chamado resolver(long id) {
        Chamado chamado = repositorio.buscarPorId(id)
                .orElseThrow(() -> new RegraDeNegocioException("Chamado #" + id + " não encontrado."));
        Chamado resolvido = chamado.resolver(Instant.now(relogio));
        repositorio.salvar(resolvido);
        return resolvido;
    }

    /** Consolida os números de todos os chamados para o relatório gerencial. */
    public Resumo gerarResumo() {
        List<Chamado> todos = repositorio.listarTodos();
        Map<Categoria, Long> porCategoria = todos.stream()
                .collect(Collectors.groupingBy(Chamado::categoria, Collectors.counting()));
        Map<Prioridade, Long> abertosPorPrioridade = todos.stream()
                .filter(Chamado::estaAberto)
                .collect(Collectors.groupingBy(Chamado::prioridade, Collectors.counting()));
        return new Resumo(porCategoria, abertosPorPrioridade);
    }
}
