package br.com.automacao;

/**
 * Representa uma luz que pode ser ligada ou desligada.
 */
public class Light {
    private boolean on;

    public void on() {
        on = true;
    }

    public void off() {
        on = false;
    }

    @Override
    public String toString() {
        return "ligada=" + on;
    }
}
