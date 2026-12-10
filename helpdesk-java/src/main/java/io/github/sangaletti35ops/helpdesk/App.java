package io.github.sangaletti35ops.helpdesk;

import io.github.sangaletti35ops.helpdesk.console.ConsoleApp;
import io.github.sangaletti35ops.helpdesk.repositorio.RepositorioEmMemoria;
import io.github.sangaletti35ops.helpdesk.seguranca.Autenticador;
import io.github.sangaletti35ops.helpdesk.seguranca.GeradorDeSenha;
import io.github.sangaletti35ops.helpdesk.seguranca.HashDeSenha;
import io.github.sangaletti35ops.helpdesk.servico.ServicoDeChamados;

import java.io.Console;
import java.nio.charset.Charset;
import java.time.Clock;
import java.time.ZoneId;
import java.util.Scanner;

/**
 * Ponto de entrada: cria as peças do sistema, conecta umas às outras e inicia o console.
 *
 * <p>É o único lugar que conhece as implementações concretas (repositório em memória, relógio do
 * sistema, teclado, tela). Trocar o repositório por um banco de dados, por exemplo, mexe só aqui.
 */
public final class App {

    private static final String USUARIO_ADMIN = "admin";
    private static final String VARIAVEL_DA_SENHA = "HELPDESK_SENHA_ADMIN";

    private App() {
    }

    public static void main(String[] args) {
        // A senha não fica no código: vem de uma variável de ambiente ou é sorteada agora.
        String senhaAdmin = System.getenv(VARIAVEL_DA_SENHA);
        if (senhaAdmin == null || senhaAdmin.isBlank()) {
            senhaAdmin = GeradorDeSenha.gerar();
            System.out.printf("Senha temporária do usuário '%s': %s%n", USUARIO_ADMIN, senhaAdmin);
            System.out.printf("(Para escolher a sua, defina a variável de ambiente %s.)%n%n", VARIAVEL_DA_SENHA);
        }

        Autenticador autenticador = new Autenticador(new HashDeSenha());
        try {
            autenticador.cadastrar(USUARIO_ADMIN, senhaAdmin);
        } catch (IllegalArgumentException e) {
            System.err.println("Valor inválido em " + VARIAVEL_DA_SENHA + ": " + e.getMessage());
            System.exit(1);
        }

        ServicoDeChamados servico = new ServicoDeChamados(new RepositorioEmMemoria(), Clock.systemUTC());
        Scanner teclado = new Scanner(System.in, charsetDoTerminal());
        new ConsoleApp(teclado, System.out, autenticador, servico, ZoneId.systemDefault()).executar();
    }

    /**
     * No Windows o terminal costuma usar outra codificação (ex.: CP850). Ler o teclado com a mesma
     * codificação do terminal faz os acentos digitados ("não", "impressão") chegarem corretos.
     */
    private static Charset charsetDoTerminal() {
        Console terminal = System.console();
        return terminal != null ? terminal.charset() : Charset.defaultCharset();
    }
}
