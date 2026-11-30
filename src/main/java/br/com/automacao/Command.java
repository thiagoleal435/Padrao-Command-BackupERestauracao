package br.com.automacao;

/**
 * Contrato comum para executar uma acao e representa-la no historico persistido.
 */
public interface Command {
    void execute();

    String serialize();
}
