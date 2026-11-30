package br.com.automacao;

/**
 * Fachada que agrupa os dispositivos controlados e permite consultar seu estado conjunto.
 */
public class SmartHome {
    private final Sound sound = new Sound();
    private final Television television = new Television();
    private final CeilingFan ceilingFan = new CeilingFan();
    private final GarageDoor garageDoor = new GarageDoor();
    private final HotTub hotTub = new HotTub();
    private final Light light = new Light();
    private final SecurityControl securityControl = new SecurityControl();

    public Sound getSound() {
        return sound;
    }

    public Television getTelevision() {
        return television;
    }

    public CeilingFan getCeilingFan() {
        return ceilingFan;
    }

    public GarageDoor getGarageDoor() {
        return garageDoor;
    }

    public HotTub getHotTub() {
        return hotTub;
    }

    public Light getLight() {
        return light;
    }

    public SecurityControl getSecurityControl() {
        return securityControl;
    }

    @Override
    public String toString() {
        return "Som: " + sound
                + "\nTV: " + television
                + "\nVentilador: " + ceilingFan
                + "\nPortao: " + garageDoor
                + "\nBanheira: " + hotTub
                + "\nLuz: " + light
                + "\nSeguranca: " + securityControl;
    }
}
