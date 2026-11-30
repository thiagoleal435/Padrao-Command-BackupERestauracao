package br.com.automacao;

/**
 * Representa o portao da garagem e seu estado de movimento.
 */
public class GarageDoor {
    /** Estados usados na simulacao do portao. */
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
