package br.com.automacao;

public class CeilingFan {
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
