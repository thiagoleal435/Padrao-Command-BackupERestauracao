package br.com.automacao;

/**
 * Representa o aparelho de som, incluindo alimentacao, fonte selecionada e volume.
 */
public class Sound {
    private boolean on;
    private String source = "nenhuma";
    private int volume;

    public void on() {
        on = true;
    }

    public void off() {
        on = false;
    }

    public void setCd() {
        source = "CD";
    }

    public void setDvd() {
        source = "DVD";
    }

    public void setRadio() {
        source = "radio";
    }

    public void setVolume(int volume) {
        if (volume < 0 || volume > 100) {
            throw new IllegalArgumentException("O volume deve estar entre 0 e 100.");
        }
        this.volume = volume;
    }

    @Override
    public String toString() {
        return "ligado=" + on + ", fonte=" + source + ", volume=" + volume;
    }
}
