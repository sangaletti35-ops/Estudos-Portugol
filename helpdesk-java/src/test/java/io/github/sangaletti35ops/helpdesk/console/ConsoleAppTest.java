package io.github.sangaletti35ops.helpdesk.console;

import io.github.sangaletti35ops.helpdesk.RelogioDeTeste;
import io.github.sangaletti35ops.helpdesk.dominio.Categoria;
import io.github.sangaletti35ops.helpdesk.dominio.Prioridade;
import io.github.sangaletti35ops.helpdesk.dominio.Resumo;
import io.github.sangaletti35ops.helpdesk.repositorio.RepositorioEmMemoria;
import io.github.sangaletti35ops.helpdesk.seguranca.Autenticador;
import io.github.sangaletti35ops.helpdesk.seguranca.HashDeSenha;
import io.github.sangaletti35ops.helpdesk.servico.ServicoDeChamados;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes de ponta a ponta: "digitam" uma sessão inteira e conferem o que apareceu na tela. */
@DisplayName("ConsoleApp (ponta a ponta)")
class ConsoleAppTest {

    private static final String SENHA = "Suporte@2026";

    /** 12:00 em UTC são 09:00 em Brasília: os testes conferem também a conversão de fuso. */
    private static final Instant MEIO_DIA_UTC = Instant.parse("2026-12-10T12:00:00Z");
    private static final ZoneId BRASILIA = ZoneId.of("America/Sao_Paulo");

    private Autenticador autenticador;
    private ServicoDeChamados servico;

    @BeforeEach
    void preparar() {
        autenticador = new Autenticador(new HashDeSenha(1_000));
        autenticador.cadastrar("admin", SENHA);
        servico = new ServicoDeChamados(new RepositorioEmMemoria(), new RelogioDeTeste(MEIO_DIA_UTC));
    }

    /** "Digita" as linhas no console e devolve tudo o que apareceu na tela. */
    private String executar(String... linhasDigitadas) {
        String teclado = linhasDigitadas.length == 0 ? "" : String.join("\n", linhasDigitadas) + "\n";
        ByteArrayOutputStream tela = new ByteArrayOutputStream();

        new ConsoleApp(new Scanner(teclado), new PrintStream(tela, true, StandardCharsets.UTF_8),
                autenticador, servico, BRASILIA).executar();

        return tela.toString(StandardCharsets.UTF_8);
    }

    /** Faz um login válido e depois "digita" as linhas informadas. */
    private String executarLogado(String... linhasAposOLogin) {
        List<String> linhas = new ArrayList<>(List.of("admin", SENHA));
        linhas.addAll(List.of(linhasAposOLogin));
        return executar(linhas.toArray(String[]::new));
    }

    private static int ocorrencias(String texto, String trecho) {
        int total = 0;
        for (int i = texto.indexOf(trecho); i >= 0; i = texto.indexOf(trecho, i + trecho.length())) {
            total++;
        }
        return total;
    }

    @Test
    @DisplayName("sessão completa: registra, prioriza, resolve e resume")
    void sessaoCompleta() {
        String tela = executarLogado(
                "1",                                               // registrar
                "Impressora do RH sem toner", "1", "1", "s",       // #1: Hardware, Baixa; registrar outro
                "Servidor de arquivos fora do ar", "3", "3", "n",  // #2: Rede, Alta
                "2",                                               // ver a fila
                "3", "2",                                          // resolver o #2
                "4",                                               // resumo
                "0");                                              // sair

        assertAll(
                () -> assertTrue(tela.contains("Acesso permitido. Bem-vindo(a), admin!")),
                () -> assertTrue(tela.contains("Chamado #1 registrado: Hardware, prioridade Baixa.")),
                () -> assertTrue(tela.contains("Chamado #2 registrado: Rede, prioridade Alta.")),
                () -> assertTrue(tela.contains("Chamado #2 resolvido em 10/12/2026 09:00.")),
                () -> assertTrue(tela.contains("Chamados registrados: 2 (abertos: 1 | resolvidos: 1)")),
                () -> assertTrue(tela.contains("[OK] Somente chamados de baixa prioridade pendentes.")),
                () -> assertTrue(tela.contains("Sessão encerrada. Até logo!")));
    }

    @Test
    @DisplayName("a fila mostra o chamado urgente primeiro, com a hora no fuso de Brasília")
    void filaPriorizada() {
        String tela = executarLogado(
                "1", "Trocar mouse do financeiro", "1", "1", "s",
                "Sistema de vendas travado", "2", "3", "n",
                "2",
                "0");

        String fila = tela.substring(tela.indexOf("--- Fila de atendimento"));
        assertTrue(fila.indexOf("#2") < fila.indexOf("#1"), "o ALTA (#2) deve vir antes do BAIXA (#1)");
        assertTrue(fila.contains("#2    ALTA   Software  10/12/2026 09:00  Sistema de vendas travado"));
    }

    @Nested
    @DisplayName("regressões da v1 (Portugol)")
    class RegressoesDaV1 {

        @Test
        @DisplayName("usuário certo com senha errada não entra; na 3ª tentativa a conta é bloqueada")
        void loginExigeUsuarioESenha() {
            String tela = executar("admin", "errada-1", "admin", "errada-2", "admin", "errada-3");

            assertAll(
                    () -> assertTrue(tela.contains("Usuário ou senha inválidos. Tentativas restantes: 2")),
                    () -> assertTrue(tela.contains("Usuário ou senha inválidos. Tentativas restantes: 1")),
                    () -> assertTrue(tela.contains("Conta bloqueada por excesso de tentativas.")),
                    () -> assertFalse(tela.contains("MENU PRINCIPAL"), "não pode chegar ao menu"));
        }

        @Test
        @DisplayName("tipo de chamado inválido é recusado (a v1 o contava como \"Rede\")")
        void categoriaInvalida() {
            String tela = executarLogado("1", "Mouse quebrado", "9", "abc", "1", "1", "n", "0");

            assertEquals(2, ocorrencias(tela, "Opção inválida. Digite um número de 1 a 3."));
            Resumo resumo = servico.gerarResumo();
            assertEquals(1, resumo.quantidadePor(Categoria.HARDWARE));
            assertEquals(0, resumo.quantidadePor(Categoria.REDE));
        }

        @Test
        @DisplayName("prioridade inválida é recusada (a v1 a contava como \"Alta\")")
        void prioridadeInvalida() {
            executarLogado("1", "Atualizar o Java", "2", "7", "1", "n", "0");

            Resumo resumo = servico.gerarResumo();
            assertEquals(0, resumo.abertosCom(Prioridade.ALTA));
            assertEquals(1, resumo.abertosCom(Prioridade.BAIXA));
        }

        @Test
        @DisplayName("descrição vazia é recusada na hora (a v1 aceitava e ainda descartava a descrição)")
        void descricaoVazia() {
            String tela = executarLogado("1", "", "   ", "Teclado falhando", "1", "2", "n", "0");

            assertEquals(2, ocorrencias(tela, "A descrição do problema é obrigatória."));
            assertEquals("Teclado falhando", servico.filaDeAtendimento().getFirst().descricao());
        }

        @Test
        @DisplayName("resumo sem chamados diz que não há pendências (a v1 dizia \"somente baixa prioridade\")")
        void resumoSemChamados() {
            String tela = executarLogado("4", "0");

            assertTrue(tela.contains("[OK] Nenhum chamado pendente."));
        }

        @Test
        @DisplayName("texto no lugar de número não quebra o menu")
        void textoNoLugarDeNumero() {
            String tela = executarLogado("abc", "7", "0");

            assertEquals(2, ocorrencias(tela, "Opção inválida. Digite um dos números do menu."));
            assertTrue(tela.contains("Sessão encerrada."));
        }
    }

    @Test
    @DisplayName("tentativas com usuários diferentes também se esgotam")
    void tentativasEsgotadas() {
        String tela = executar("maria", "x", "joao", "y", "ana", "z");

        assertTrue(tela.contains("Número máximo de tentativas atingido."));
        assertFalse(tela.contains("MENU PRINCIPAL"));
    }

    @Test
    @DisplayName("pergunta de novo quando a resposta de s/n é inválida")
    void confirmacaoInvalida() {
        String tela = executarLogado("1", "Wi-Fi caiu", "3", "3", "talvez", "N", "0");

        assertTrue(tela.contains("Responda com 's' para sim ou 'n' para não."));
        assertTrue(tela.contains("Sessão encerrada."));
    }

    @Nested
    @DisplayName("ao resolver")
    class AoResolver {

        @Test
        @DisplayName("avisa quando não há chamados abertos")
        void semChamadosAbertos() {
            assertTrue(executarLogado("3", "0").contains("Não há chamados abertos para resolver."));
        }

        @Test
        @DisplayName("avisa quando o número não existe, e 0 volta ao menu sem resolver nada")
        void numeroInexistente() {
            String tela = executarLogado(
                    "1", "VPN não conecta", "3", "3", "n",
                    "3", "42",
                    "3", "abc", "0",
                    "0");

            assertTrue(tela.contains("Chamado #42 não encontrado."));
            assertTrue(tela.contains("Digite o número do chamado (ou 0 para voltar)."));
            assertTrue(servico.filaDeAtendimento().getFirst().estaAberto());
        }

        @Test
        @DisplayName("avisa quando o chamado já foi resolvido")
        void chamadoJaResolvido() {
            String tela = executarLogado(
                    "1", "Monitor sem imagem", "1", "2", "s", "Senha expirada", "2", "2", "n",
                    "3", "1",
                    "3", "1",
                    "0");

            assertTrue(tela.contains("O chamado #1 já está resolvido."));
        }
    }

    @Test
    @DisplayName("fila vazia tem mensagem própria")
    void filaVazia() {
        assertTrue(executarLogado("2", "0").contains("Nenhum chamado aberto. Fila zerada!"));
    }

    @Test
    @DisplayName("descrições longas são abreviadas na fila, mas guardadas completas")
    void descricaoLongaAbreviada() {
        String longa = "Computador da recepção reinicia sozinho várias vezes ao dia desde segunda";

        String tela = executarLogado("1", longa, "1", "2", "n", "2", "0");

        assertTrue(tela.contains(longa.substring(0, 42) + "..."));
        assertEquals(longa, servico.filaDeAtendimento().getFirst().descricao());
    }

    @Test
    @DisplayName("se a entrada acabar no meio (Ctrl+D), encerra sem erro e sem registrar pela metade")
    void entradaEncerradaNoMeio() {
        String tela = executarLogado("1", "Monitor piscando");

        assertTrue(tela.contains("Entrada encerrada. Sistema finalizado."));
        assertTrue(servico.filaDeAtendimento().isEmpty());
    }

    @Test
    @DisplayName("sem entrada nenhuma, encerra sem erro")
    void semEntrada() {
        assertTrue(executar().contains("Entrada encerrada. Sistema finalizado."));
    }
}
