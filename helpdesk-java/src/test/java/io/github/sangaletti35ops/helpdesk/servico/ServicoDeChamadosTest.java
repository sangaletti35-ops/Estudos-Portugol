package io.github.sangaletti35ops.helpdesk.servico;

import io.github.sangaletti35ops.helpdesk.RelogioDeTeste;
import io.github.sangaletti35ops.helpdesk.dominio.Categoria;
import io.github.sangaletti35ops.helpdesk.dominio.Chamado;
import io.github.sangaletti35ops.helpdesk.dominio.NivelDeAlerta;
import io.github.sangaletti35ops.helpdesk.dominio.Prioridade;
import io.github.sangaletti35ops.helpdesk.dominio.RegraDeNegocioException;
import io.github.sangaletti35ops.helpdesk.dominio.Resumo;
import io.github.sangaletti35ops.helpdesk.repositorio.RepositorioEmMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ServicoDeChamados")
class ServicoDeChamadosTest {

    private static final Instant INICIO = Instant.parse("2026-12-10T12:00:00Z");

    private RelogioDeTeste relogio;
    private ServicoDeChamados servico;

    @BeforeEach
    void prepararServicoComRelogioControlado() {
        relogio = new RelogioDeTeste(INICIO);
        servico = new ServicoDeChamados(new RepositorioEmMemoria(), relogio);
    }

    private Chamado registrar(String descricao, Prioridade prioridade) {
        return servico.registrar(descricao, Categoria.SOFTWARE, prioridade);
    }

    @Nested
    @DisplayName("ao registrar")
    class AoRegistrar {

        @Test
        @DisplayName("numera os chamados em sequência, a partir de 1")
        void numeraEmSequencia() {
            assertEquals(1, registrar("Erro no ERP", Prioridade.ALTA).id());
            assertEquals(2, registrar("Atualizar antivírus", Prioridade.BAIXA).id());
        }

        @Test
        @DisplayName("guarda descrição, categoria, prioridade e data de abertura (a v1 descartava a descrição)")
        void guardaTodosOsDados() {
            servico.registrar("  Servidor de arquivos fora do ar ", Categoria.REDE, Prioridade.ALTA);

            Chamado guardado = servico.filaDeAtendimento().getFirst();
            assertAll(
                    () -> assertEquals("Servidor de arquivos fora do ar", guardado.descricao()),
                    () -> assertEquals(Categoria.REDE, guardado.categoria()),
                    () -> assertEquals(Prioridade.ALTA, guardado.prioridade()),
                    () -> assertEquals(INICIO, guardado.abertoEm()),
                    () -> assertTrue(guardado.estaAberto()));
        }

        @Test
        @DisplayName("descrição inválida não cria chamado nem consome número")
        void descricaoInvalida() {
            assertThrows(RegraDeNegocioException.class, () -> registrar("   ", Prioridade.ALTA));

            assertTrue(servico.filaDeAtendimento().isEmpty());
            assertEquals(1, registrar("Wi-Fi caiu", Prioridade.ALTA).id());
        }
    }

    @Nested
    @DisplayName("na fila de atendimento")
    class NaFila {

        @Test
        @DisplayName("prioridade mais alta vem primeiro; na mesma prioridade, o mais antigo primeiro")
        void ordemDeAtendimento() {
            Chamado baixa = registrar("Trocar mouse", Prioridade.BAIXA);
            relogio.avancar(Duration.ofMinutes(5));
            Chamado altaAntiga = registrar("Servidor fora do ar", Prioridade.ALTA);
            relogio.avancar(Duration.ofMinutes(5));
            Chamado media = registrar("Impressora atolando papel", Prioridade.MEDIA);
            relogio.avancar(Duration.ofMinutes(5));
            Chamado altaRecente = registrar("Sistema de vendas travado", Prioridade.ALTA);

            assertEquals(List.of(altaAntiga, altaRecente, media, baixa), servico.filaDeAtendimento());
        }

        @Test
        @DisplayName("não mostra chamados resolvidos")
        void semResolvidos() {
            Chamado aberto = registrar("Teclado falhando", Prioridade.MEDIA);
            Chamado paraResolver = registrar("Senha expirada", Prioridade.ALTA);

            servico.resolver(paraResolver.id());

            assertEquals(List.of(aberto), servico.filaDeAtendimento());
        }
    }

    @Nested
    @DisplayName("ao resolver")
    class AoResolver {

        @Test
        @DisplayName("marca a data e a hora da resolução")
        void marcaResolucao() {
            Chamado chamado = registrar("VPN não conecta", Prioridade.ALTA);
            relogio.avancar(Duration.ofMinutes(30));

            Chamado resolvido = servico.resolver(chamado.id());

            assertEquals(INICIO.plus(Duration.ofMinutes(30)), resolvido.resolvidoEm());
            assertFalse(resolvido.estaAberto());
        }

        @Test
        @DisplayName("informa quando o chamado não existe")
        void chamadoInexistente() {
            RegraDeNegocioException erro = assertThrows(RegraDeNegocioException.class,
                    () -> servico.resolver(42));

            assertEquals("Chamado #42 não encontrado.", erro.getMessage());
        }

        @Test
        @DisplayName("não resolve o mesmo chamado duas vezes")
        void naoResolveDuasVezes() {
            Chamado chamado = registrar("Monitor sem imagem", Prioridade.MEDIA);
            servico.resolver(chamado.id());

            RegraDeNegocioException erro = assertThrows(RegraDeNegocioException.class,
                    () -> servico.resolver(chamado.id()));
            assertEquals("O chamado #1 já está resolvido.", erro.getMessage());
        }
    }

    @Nested
    @DisplayName("no resumo gerencial")
    class NoResumo {

        @Test
        @DisplayName("sem chamados, tudo zero e sem pendências")
        void semChamados() {
            Resumo resumo = servico.gerarResumo();

            assertEquals(0, resumo.total());
            assertEquals(NivelDeAlerta.SEM_PENDENCIAS, resumo.alerta());
        }

        @Test
        @DisplayName("conta todos por categoria e só os abertos por prioridade")
        void contagens() {
            servico.registrar("HD fazendo ruído", Categoria.HARDWARE, Prioridade.MEDIA);
            servico.registrar("Cabo de rede rompido", Categoria.REDE, Prioridade.ALTA);
            Chamado resolvido = servico.registrar("Instalar navegador", Categoria.SOFTWARE, Prioridade.ALTA);
            servico.resolver(resolvido.id());

            Resumo resumo = servico.gerarResumo();

            assertAll(
                    () -> assertEquals(3, resumo.total()),
                    () -> assertEquals(2, resumo.abertos()),
                    () -> assertEquals(1, resumo.resolvidos()),
                    () -> assertEquals(1, resumo.quantidadePor(Categoria.SOFTWARE)),
                    () -> assertEquals(1, resumo.abertosCom(Prioridade.ALTA)),
                    () -> assertEquals(1, resumo.abertosCom(Prioridade.MEDIA)),
                    () -> assertEquals(NivelDeAlerta.CRITICO, resumo.alerta()));
        }

        @Test
        @DisplayName("o alerta baixa quando o último chamado crítico é resolvido")
        void alertaBaixaAposResolverOCritico() {
            Chamado critico = servico.registrar("Servidor fora do ar", Categoria.REDE, Prioridade.ALTA);
            servico.registrar("Atualizar o Office", Categoria.SOFTWARE, Prioridade.BAIXA);
            assertEquals(NivelDeAlerta.CRITICO, servico.gerarResumo().alerta());

            servico.resolver(critico.id());

            assertEquals(NivelDeAlerta.NORMAL, servico.gerarResumo().alerta());
        }
    }
}
