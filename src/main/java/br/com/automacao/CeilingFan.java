package br.com.automacao;

/**
 * Representa o ventilador de teto e permite selecionar uma de suas velocidades.
 */
public class CeilingFan {
    /** Velocidades possiveis, incluindo o estado desligado. */
    public enum Speed {
        OFF, LOW, MEDIUM, HIGH
    }

    private Speed speed = Speed.OFF;

    public void high() {
        speed = Speed.HIGH;
    }

    public void medium() {
        speed = Speed.MEDIUM;
    }

    public void low() {
        speed = Speed.LOW;
    }

    public void off() {
        speed = Speed.OFF;
    }

    public Speed getSpeed() {
        return speed;
    }

    @Override
    public String toString() {
        return "velocidade=" + speed;
    }
}
