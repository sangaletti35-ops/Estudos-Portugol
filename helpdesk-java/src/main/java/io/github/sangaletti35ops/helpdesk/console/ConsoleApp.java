package io.github.sangaletti35ops.helpdesk.console;

import io.github.sangaletti35ops.helpdesk.dominio.Categoria;
import io.github.sangaletti35ops.helpdesk.dominio.Chamado;
import io.github.sangaletti35ops.helpdesk.dominio.NivelDeAlerta;
import io.github.sangaletti35ops.helpdesk.dominio.Prioridade;
import io.github.sangaletti35ops.helpdesk.dominio.RegraDeNegocioException;
import io.github.sangaletti35ops.helpdesk.dominio.Resumo;
import io.github.sangaletti35ops.helpdesk.seguranca.Autenticador;
import io.github.sangaletti35ops.helpdesk.servico.ServicoDeChamados;

import java.io.PrintStream;
import java.io.Serial;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.IntPredicate;

/**
 * Interface de texto (console) do Help Desk.
 *
 * <p>É a ÚNICA classe do sistema que lê o teclado e escreve na tela. As regras ficam em
 * {@link ServicoDeChamados}, {@link Autenticador} e no domínio, que por isso podem ser testados
 * sem console nenhum.
 *
 * <p>A entrada ({@link Scanner}) e a saída ({@link PrintStream}) são recebidas no construtor. Em
 * produção, são o teclado e a tela; nos testes, um texto pronto e um buffer na memória. Assim um
 * teste automatizado consegue "digitar" uma sessão inteira e conferir tudo o que o sistema
 * respondeu.
 */
public final class ConsoleApp {

    private static final DateTimeFormatter FORMATO_DE_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final int LARGURA_MAXIMA_DA_DESCRICAO = 45;

    private final Scanner entrada;
    private final PrintStream saida;
    private final Autenticador autenticador;
    private final ServicoDeChamados servico;
    private final ZoneId fusoHorario;

    public ConsoleApp(Scanner entrada, PrintStream saida, Autenticador autenticador,
                      ServicoDeChamados servico, ZoneId fusoHorario) {
        this.entrada = Objects.requireNonNull(entrada, "entrada");
        this.saida = Objects.requireNonNull(saida, "saida");
        this.autenticador = Objects.requireNonNull(autenticador, "autenticador");
        this.servico = Objects.requireNonNull(servico, "servico");
        this.fusoHorario = Objects.requireNonNull(fusoHorario, "fusoHorario");
    }

    /** Executa a sessão completa: login e, se ele der certo, o menu até o usuário sair. */
    public void executar() {
        saida.println("==============================================");
        saida.println("   HELP DESK · Controle de Chamados (v2.0)");
        saida.println("==============================================");
        try {
            if (autenticar()) {
                menuPrincipal();
            }
        } catch (EntradaEncerradaException e) {
            saida.println();
            saida.println("Entrada encerrada. Sistema finalizado.");
        }
    }

    // ------------------------------------------------------------------------------- login

    private boolean autenticar() {
        for (int tentativa = 1; tentativa <= Autenticador.TENTATIVAS_MAXIMAS; tentativa++) {
            String usuario = lerLinha("Usuário: ");
            String senha = lerLinha("Senha: ");
            switch (autenticador.autenticar(usuario, senha)) {
                case AUTENTICADO -> {
                    saida.printf("Acesso permitido. Bem-vindo(a), %s!%n", usuario.strip());
                    return true;
                }
                case BLOQUEADO -> {
                    saida.println("Conta bloqueada por excesso de tentativas. Procure o administrador.");
                    return false;
                }
                case CREDENCIAIS_INVALIDAS -> {
                    int restantes = Autenticador.TENTATIVAS_MAXIMAS - tentativa;
                    saida.println(restantes > 0
                            ? "Usuário ou senha inválidos. Tentativas restantes: " + restantes
                            : "Usuário ou senha inválidos.");
                }
            }
        }
        saida.println("Número máximo de tentativas atingido. Encerrando por segurança.");
        return false;
    }

    // ------------------------------------------------------------------------------- menu

    private void menuPrincipal() {
        OpcaoDoMenu opcao;
        do {
            exibirMenu();
            opcao = lerOpcaoDoMenu();
            switch (opcao) {
                case REGISTRAR -> registrarChamados();
                case FILA -> exibirFila(servico.filaDeAtendimento());
                case RESOLVER -> resolverChamado();
                case RESUMO -> exibirResumo();
                case SAIR -> saida.println("Sessão encerrada. Até logo!");
            }
        } while (opcao != OpcaoDoMenu.SAIR);
    }

    private void exibirMenu() {
        saida.println();
        saida.println("--------------- MENU PRINCIPAL ---------------");
        for (OpcaoDoMenu opcao : OpcaoDoMenu.values()) {
            saida.printf("[%d] %s%n", opcao.numero, opcao.descricao);
        }
    }

    private OpcaoDoMenu lerOpcaoDoMenu() {
        int numero = lerInteiro("Escolha uma opção: ", OpcaoDoMenu::existe,
                "Opção inválida. Digite um dos números do menu.");
        return OpcaoDoMenu.doNumero(numero);
    }

    // ------------------------------------------------------------------- [1] registrar

    private void registrarChamados() {
        do {
            saida.println();
            saida.println("--- Novo chamado ---");
            String descricao = lerDescricao();
            Categoria categoria = escolher("Categoria:", Categoria.values(), Categoria::rotulo);
            Prioridade prioridade = escolher("Prioridade:", Prioridade.values(), Prioridade::rotulo);

            Chamado chamado = servico.registrar(descricao, categoria, prioridade);
            saida.printf("Chamado #%d registrado: %s, prioridade %s.%n",
                    chamado.id(), categoria.rotulo(), prioridade.rotulo());
        } while (confirmar("Deseja registrar outro chamado? (s/n): "));
    }

    /** Pergunta de novo até a descrição ser válida; a regra em si mora no domínio. */
    private String lerDescricao() {
        while (true) {
            try {
                return Chamado.validarDescricao(lerLinha("Descreva o problema: "));
            } catch (RegraDeNegocioException e) {
                saida.println(e.getMessage());
            }
        }
    }

    // ------------------------------------------------------------------------ [2] fila

    private void exibirFila(List<Chamado> fila) {
        saida.println();
        if (fila.isEmpty()) {
            saida.println("Nenhum chamado aberto. Fila zerada!");
            return;
        }
        saida.printf("--- Fila de atendimento: %d chamado(s) aberto(s) ---%n", fila.size());
        for (Chamado chamado : fila) {
            saida.printf("#%-4d %-6s %-9s %s  %s%n",
                    chamado.id(),
                    chamado.prioridade().rotulo().toUpperCase(Locale.ROOT),
                    chamado.categoria().rotulo(),
                    formatar(chamado.abertoEm()),
                    abreviar(chamado.descricao()));
        }
    }

    // -------------------------------------------------------------------- [3] resolver

    private void resolverChamado() {
        List<Chamado> fila = servico.filaDeAtendimento();
        if (fila.isEmpty()) {
            saida.println();
            saida.println("Não há chamados abertos para resolver.");
            return;
        }
        exibirFila(fila);
        int id = lerInteiro("Número do chamado a resolver (0 para voltar): ", numero -> numero >= 0,
                "Digite o número do chamado (ou 0 para voltar).");
        if (id == 0) {
            return;
        }
        try {
            Chamado resolvido = servico.resolver(id);
            saida.printf("Chamado #%d resolvido em %s.%n", resolvido.id(), formatar(resolvido.resolvidoEm()));
        } catch (RegraDeNegocioException e) {
            saida.println(e.getMessage());
        }
    }

    // ---------------------------------------------------------------------- [4] resumo

    private void exibirResumo() {
        Resumo resumo = servico.gerarResumo();
        saida.println();
        saida.println("--- Resumo gerencial ---");
        saida.printf("Chamados registrados: %d (abertos: %d | resolvidos: %d)%n",
                resumo.total(), resumo.abertos(), resumo.resolvidos());
        saida.println("Por categoria:");
        for (Categoria categoria : Categoria.values()) {
            saida.printf("  %-9s %d%n", categoria.rotulo(), resumo.quantidadePor(categoria));
        }
        saida.println("Abertos por prioridade:");
        for (Prioridade prioridade : List.of(Prioridade.values()).reversed()) {
            saida.printf("  %-9s %d%n", prioridade.rotulo(), resumo.abertosCom(prioridade));
        }
        NivelDeAlerta alerta = resumo.alerta();
        saida.printf("[%s] %s%n", alerta.rotulo(), alerta.mensagem());
    }

    // ----------------------------------------------------------------------- leitura

    /** Mostra as opções numeradas a partir de 1 e devolve a escolhida. */
    private <T> T escolher(String titulo, T[] opcoes, Function<T, String> rotulo) {
        saida.println(titulo);
        for (int i = 0; i < opcoes.length; i++) {
            saida.printf("  [%d] %s%n", i + 1, rotulo.apply(opcoes[i]));
        }
        int escolha = lerInteiro("Opção: ", numero -> numero >= 1 && numero <= opcoes.length,
                "Opção inválida. Digite um número de 1 a " + opcoes.length + ".");
        return opcoes[escolha - 1];
    }

    /**
     * Lê um número inteiro, repetindo a pergunta até a resposta ser válida.
     *
     * <p>Na versão em Portugol, um tipo ou prioridade inválidos eram aceitos em silêncio (e
     * contados como "Rede" ou "Alta"), e um texto no lugar do número interrompia o programa.
     */
    private int lerInteiro(String pergunta, IntPredicate valido, String mensagemDeErro) {
        while (true) {
            String resposta = lerLinha(pergunta).strip();
            try {
                int numero = Integer.parseInt(resposta);
                if (valido.test(numero)) {
                    return numero;
                }
            } catch (NumberFormatException e) {
                // Texto que não é número: cai na mesma mensagem de erro, logo abaixo.
            }
            saida.println(mensagemDeErro);
        }
    }

    private boolean confirmar(String pergunta) {
        while (true) {
            String resposta = lerLinha(pergunta).strip().toLowerCase(Locale.ROOT);
            switch (resposta) {
                case "s", "sim" -> {
                    return true;
                }
                case "n", "nao", "não" -> {
                    return false;
                }
                default -> saida.println("Responda com 's' para sim ou 'n' para não.");
            }
        }
    }

    private String lerLinha(String pergunta) {
        saida.print(pergunta);
        saida.flush();
        if (!entrada.hasNextLine()) {
            throw new EntradaEncerradaException();
        }
        return entrada.nextLine();
    }

    private String formatar(Instant instante) {
        return FORMATO_DE_DATA.format(instante.atZone(fusoHorario));
    }

    private static String abreviar(String texto) {
        return texto.length() <= LARGURA_MAXIMA_DA_DESCRICAO
                ? texto
                : texto.substring(0, LARGURA_MAXIMA_DA_DESCRICAO - 3) + "...";
    }

    /** Não há mais nada para ler: Ctrl+D (Ctrl+Z no Windows) no terminal, ou fim do texto de um teste. */
    private static final class EntradaEncerradaException extends RuntimeException {
        @Serial
        private static final long serialVersionUID = 1L;
    }

    /** Número e texto de cada opção ficam juntos, então o menu exibido e o menu tratado nunca divergem. */
    private enum OpcaoDoMenu {
        REGISTRAR(1, "Registrar novo chamado"),
        FILA(2, "Ver fila de atendimento"),
        RESOLVER(3, "Resolver chamado"),
        RESUMO(4, "Resumo gerencial"),
        SAIR(0, "Sair");

        private final int numero;
        private final String descricao;

        OpcaoDoMenu(int numero, String descricao) {
            this.numero = numero;
            this.descricao = descricao;
        }

        static boolean existe(int numero) {
            return Arrays.stream(values()).anyMatch(opcao -> opcao.numero == numero);
        }

        static OpcaoDoMenu doNumero(int numero) {
            return Arrays.stream(values())
                    .filter(opcao -> opcao.numero == numero)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Opção inexistente: " + numero));
        }
    }
}
