package br.com.automacao;

public class GarageDoor {
    public enum State {
        OPEN, CLOSED, STOPPED
    }

    private State state = State.STOPPED;

    public void up() {
        state = State.OPEN;
    }

    public void down() {
        state = State.CLOSED;
    }

    public void stop() {
        state = State.STOPPED;
    }

    @Override
    public String toString() {
        return "estado=" + state;
    }
}
