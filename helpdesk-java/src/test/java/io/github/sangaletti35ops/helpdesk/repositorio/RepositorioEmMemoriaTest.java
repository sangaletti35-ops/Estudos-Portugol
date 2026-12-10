package io.github.sangaletti35ops.helpdesk.repositorio;

import io.github.sangaletti35ops.helpdesk.dominio.Categoria;
import io.github.sangaletti35ops.helpdesk.dominio.Chamado;
import io.github.sangaletti35ops.helpdesk.dominio.Prioridade;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("RepositorioEmMemoria")
class RepositorioEmMemoriaTest {

    private static final Instant AGORA = Instant.parse("2026-12-10T12:00:00Z");

    private final RepositorioEmMemoria repositorio = new RepositorioEmMemoria();

    private Chamado novoChamado(String descricao) {
        return Chamado.abrir(repositorio.proximoId(), descricao, Categoria.REDE, Prioridade.BAIXA, AGORA);
    }

    @Test
    @DisplayName("gera ids em sequência")
    void idsEmSequencia() {
        assertEquals(1, repositorio.proximoId());
        assertEquals(2, repositorio.proximoId());
    }

    @Test
    @DisplayName("salvar com um id existente substitui, mantendo a ordem de registro")
    void substituiMantendoAOrdem() {
        Chamado primeiro = novoChamado("Primeiro");
        Chamado segundo = novoChamado("Segundo");
        repositorio.salvar(primeiro);
        repositorio.salvar(segundo);

        Chamado primeiroResolvido = primeiro.resolver(AGORA);
        repositorio.salvar(primeiroResolvido);

        assertEquals(List.of(primeiroResolvido, segundo), repositorio.listarTodos());
    }

    @Test
    @DisplayName("busca por id")
    void buscaPorId() {
        Chamado chamado = novoChamado("Wi-Fi lento");
        repositorio.salvar(chamado);

        assertEquals(Optional.of(chamado), repositorio.buscarPorId(chamado.id()));
        assertEquals(Optional.empty(), repositorio.buscarPorId(99));
    }

    @Test
    @DisplayName("a lista devolvida não pode ser alterada por fora")
    void listaImutavel() {
        repositorio.salvar(novoChamado("Mouse sem pilha"));

        List<Chamado> todos = repositorio.listarTodos();

        assertThrows(UnsupportedOperationException.class, todos::clear);
    }
}
