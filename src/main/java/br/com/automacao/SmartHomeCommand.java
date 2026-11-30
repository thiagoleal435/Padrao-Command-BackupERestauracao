package br.com.automacao;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;

/**
 * Encapsula uma acao de dispositivo e seus argumentos para execucao e persistencia.
 */
public class SmartHomeCommand implements Command {
    /** Acoes disponiveis para os dispositivos da residencia. */
    public enum Action {
        SOUND_ON,
        SOUND_OFF,
        SOUND_SET_CD,
        SOUND_SET_DVD,
        SOUND_SET_RADIO,
        SOUND_SET_VOLUME,
        TV_ON,
        TV_OFF,
        TV_SET_INPUT_CHANNEL,
        TV_SET_VOLUME,
        FAN_HIGH,
        FAN_MEDIUM,
        FAN_LOW,
        FAN_OFF,
        GARAGE_UP,
        GARAGE_DOWN,
        GARAGE_STOP,
        HOT_TUB_CIRCULATE,
        HOT_TUB_JETS_ON,
        HOT_TUB_JETS_OFF,
        HOT_TUB_SET_TEMPERATURE,
        LIGHT_ON,
        LIGHT_OFF,
        SECURITY_ARM,
        SECURITY_DISARM
    }

    private final SmartHome receiver;
    private final Action action;
    private final String argument;

    public SmartHomeCommand(SmartHome receiver, Action action) {
        this(receiver, action, null);
    }

    public SmartHomeCommand(SmartHome receiver, Action action, String argument) {
        this.receiver = Objects.requireNonNull(receiver, "O receptor da residencia e obrigatorio.");
        this.action = Objects.requireNonNull(action, "A acao do comando e obrigatoria.");
        this.argument = argument;
        validateArgument();
    }

    @Override
    public void execute() {
        switch (action) {
            case SOUND_ON -> receiver.getSound().on();
            case SOUND_OFF -> receiver.getSound().off();
            case SOUND_SET_CD -> receiver.getSound().setCd();
            case SOUND_SET_DVD -> receiver.getSound().setDvd();
            case SOUND_SET_RADIO -> receiver.getSound().setRadio();
            case SOUND_SET_VOLUME -> receiver.getSound().setVolume(parseArgument());
            case TV_ON -> receiver.getTelevision().on();
            case TV_OFF -> receiver.getTelevision().off();
            case TV_SET_INPUT_CHANNEL -> receiver.getTelevision().setInputChannel(parseArgument());
            case TV_SET_VOLUME -> receiver.getTelevision().setVolume(parseArgument());
            case FAN_HIGH -> receiver.getCeilingFan().high();
            case FAN_MEDIUM -> receiver.getCeilingFan().medium();
            case FAN_LOW -> receiver.getCeilingFan().low();
            case FAN_OFF -> receiver.getCeilingFan().off();
            case GARAGE_UP -> receiver.getGarageDoor().up();
            case GARAGE_DOWN -> receiver.getGarageDoor().down();
            case GARAGE_STOP -> receiver.getGarageDoor().stop();
            case HOT_TUB_CIRCULATE -> receiver.getHotTub().circulate();
            case HOT_TUB_JETS_ON -> receiver.getHotTub().jetsOn();
            case HOT_TUB_JETS_OFF -> receiver.getHotTub().jetsOff();
            case HOT_TUB_SET_TEMPERATURE -> receiver.getHotTub().setTemperature(parseArgument());
            case LIGHT_ON -> receiver.getLight().on();
            case LIGHT_OFF -> receiver.getLight().off();
            case SECURITY_ARM -> receiver.getSecurityControl().arm();
            case SECURITY_DISARM -> receiver.getSecurityControl().disarm();
        }
    }

    @Override
    public String serialize() {
        String encodedArgument = argument == null
                ? "-"
                : Base64.getUrlEncoder().withoutPadding()
                        .encodeToString(argument.getBytes(StandardCharsets.UTF_8));
        return action.name() + "\t" + encodedArgument;
    }

    /**
     * Recria um comando a partir de uma linha persistida e associa o receptor ativo.
     */
    public static SmartHomeCommand fromRecord(SmartHome receiver, String record) {
        String[] fields = record.split("\t", -1);
        if (fields.length != 2) {
            throw new IllegalArgumentException("Registro de comando invalido.");
        }

        Action action = Action.valueOf(fields[0]);
        String argument = fields[1].equals("-")
                ? null
                : new String(Base64.getUrlDecoder().decode(fields[1]), StandardCharsets.UTF_8);
        // O registro guarda a acao e seus dados; o receptor e ligado novamente ao reconstruir o comando.
        return new SmartHomeCommand(receiver, action, argument);
    }

    private void validateArgument() {
        boolean requiresArgument = action == Action.SOUND_SET_VOLUME
                || action == Action.TV_SET_INPUT_CHANNEL
                || action == Action.TV_SET_VOLUME
                || action == Action.HOT_TUB_SET_TEMPERATURE;
        if (requiresArgument != (argument != null)) {
            throw new IllegalArgumentException(
                    requiresArgument ? "Esta acao exige um valor." : "Esta acao nao aceita um valor.");
        }
        if (requiresArgument) {
            int value = parseArgument();
            if ((action == Action.SOUND_SET_VOLUME || action == Action.TV_SET_VOLUME)
                    && (value < 0 || value > 100)) {
                throw new IllegalArgumentException("O volume deve estar entre 0 e 100.");
            }
            if (action == Action.TV_SET_INPUT_CHANNEL && value < 1) {
                throw new IllegalArgumentException("O canal deve ser maior que zero.");
            }
            if (action == Action.HOT_TUB_SET_TEMPERATURE && (value < 15 || value > 40)) {
                throw new IllegalArgumentException("A temperatura deve estar entre 15 e 40 graus.");
            }
        }
    }

    private int parseArgument() {
        try {
            return Integer.parseInt(argument);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("O valor do comando deve ser um numero inteiro.", exception);
        }
    }
}
