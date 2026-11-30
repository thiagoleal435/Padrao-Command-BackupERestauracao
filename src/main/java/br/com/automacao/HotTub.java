package br.com.automacao;

/**
 * Representa a banheira e controla circulacao, jatos e temperatura.
 */
public class HotTub {
    private boolean circulating;
    private boolean jetsOn;
    private int temperature;

    public void circulate() {
        circulating = true;
    }

    public void jetsOn() {
        jetsOn = true;
    }

    public void jetsOff() {
        jetsOn = false;
    }

    public void setTemperature(int temperature) {
        if (temperature < 15 || temperature > 40) {
            throw new IllegalArgumentException("A temperatura deve estar entre 15 e 40 graus.");
        }
        this.temperature = temperature;
    }

    @Override
    public String toString() {
        return "circulando=" + circulating + ", jatos=" + jetsOn + ", temperatura=" + temperature;
    }
}
