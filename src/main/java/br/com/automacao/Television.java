package br.com.automacao;

/**
 * Representa a televisao e mantem seu estado de energia, canal e volume.
 */
public class Television {
    private boolean on;
    private int inputChannel = 1;
    private int volume;

    public void on() {
        on = true;
    }

    public void off() {
        on = false;
    }

    public void setInputChannel(int channel) {
        if (channel < 1) {
            throw new IllegalArgumentException("O canal deve ser maior que zero.");
        }
        inputChannel = channel;
    }

    public void setVolume(int volume) {
        if (volume < 0 || volume > 100) {
            throw new IllegalArgumentException("O volume deve estar entre 0 e 100.");
        }
        this.volume = volume;
    }

    @Override
    public String toString() {
        return "ligada=" + on + ", canal=" + inputChannel + ", volume=" + volume;
    }
}
