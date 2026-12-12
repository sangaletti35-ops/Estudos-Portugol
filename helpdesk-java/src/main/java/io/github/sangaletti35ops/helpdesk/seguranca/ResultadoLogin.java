package io.github.sangaletti35ops.helpdesk.seguranca;

/** Resultado de uma tentativa de login. */
public enum ResultadoLogin {

    /** Usuário e senha conferem. */
    AUTENTICADO,

    /** Usuário inexistente ou senha errada. De propósito, não dizemos qual dos dois. */
    CREDENCIAIS_INVALIDAS,

    /** Conta bloqueada por excesso de tentativas erradas seguidas. */
    BLOQUEADO
}
