package br.com.automacao;

public class SecurityControl {
    private boolean armed;

    public void arm() {
        armed = true;
    }

    public void disarm() {
        armed = false;
    }

    @Override
    public String toString() {
        return "armado=" + armed;
    }
}
