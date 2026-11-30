package br.com.automacao;

public interface Command {
    void execute();

    String serialize();
}
