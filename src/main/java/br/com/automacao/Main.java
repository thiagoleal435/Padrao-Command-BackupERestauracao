package br.com.automacao;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Ponto de entrada que configura a residencia e demonstra sua recuperacao apos uma pane.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        Path historyFile = args.length == 0
                ? Path.of("data", "residencia.commands")
                : Path.of(args[0]);
        SmartHome configuredHome = new SmartHome();
        CommandHistory history = new CommandHistory(historyFile, configuredHome);

        // A sequencia exercita as operacoes disponiveis; o estado final depende da ordem.
        List<Command> setup = List.of(
                command(configuredHome, SmartHomeCommand.Action.SOUND_ON),
                command(configuredHome, SmartHomeCommand.Action.SOUND_SET_CD),
                command(configuredHome, SmartHomeCommand.Action.SOUND_SET_DVD),
                command(configuredHome, SmartHomeCommand.Action.SOUND_SET_RADIO),
                command(configuredHome, SmartHomeCommand.Action.SOUND_SET_VOLUME, 18),
                command(configuredHome, SmartHomeCommand.Action.SOUND_OFF),
                command(configuredHome, SmartHomeCommand.Action.TV_ON),
                command(configuredHome, SmartHomeCommand.Action.TV_SET_INPUT_CHANNEL, 42),
                command(configuredHome, SmartHomeCommand.Action.TV_SET_VOLUME, 23),
                command(configuredHome, SmartHomeCommand.Action.TV_OFF),
                command(configuredHome, SmartHomeCommand.Action.FAN_HIGH),
                command(configuredHome, SmartHomeCommand.Action.FAN_MEDIUM),
                command(configuredHome, SmartHomeCommand.Action.FAN_LOW),
                command(configuredHome, SmartHomeCommand.Action.FAN_OFF),
                command(configuredHome, SmartHomeCommand.Action.FAN_LOW),
                command(configuredHome, SmartHomeCommand.Action.GARAGE_UP),
                command(configuredHome, SmartHomeCommand.Action.GARAGE_DOWN),
                command(configuredHome, SmartHomeCommand.Action.GARAGE_STOP),
                command(configuredHome, SmartHomeCommand.Action.HOT_TUB_CIRCULATE),
                command(configuredHome, SmartHomeCommand.Action.HOT_TUB_JETS_ON),
                command(configuredHome, SmartHomeCommand.Action.HOT_TUB_JETS_OFF),
                command(configuredHome, SmartHomeCommand.Action.HOT_TUB_SET_TEMPERATURE, 37),
                command(configuredHome, SmartHomeCommand.Action.LIGHT_ON),
                command(configuredHome, SmartHomeCommand.Action.LIGHT_OFF),
                command(configuredHome, SmartHomeCommand.Action.LIGHT_ON),
                command(configuredHome, SmartHomeCommand.Action.SECURITY_ARM),
                command(configuredHome, SmartHomeCommand.Action.SECURITY_DISARM),
                command(configuredHome, SmartHomeCommand.Action.SECURITY_ARM)
        );

        for (Command command : setup) {
            history.executeAndStore(command);
        }

        String expectedState = configuredHome.toString();
        System.out.println("Estado antes da pane:");
        System.out.println(expectedState);

        // Uma nova instancia representa os dispositivos reiniciados depois da pane.
        SmartHome recoveredHome = new SmartHome();
        CommandHistory recoveredHistory = new CommandHistory(historyFile, recoveredHome);
        int replayedCommands = recoveredHistory.load();

        System.out.println("\nEstado apos a recuperacao (" + replayedCommands + " comandos):");
        System.out.println(recoveredHome);
        if (!expectedState.equals(recoveredHome.toString())) {
            throw new IllegalStateException("A recuperacao nao restaurou o estado dos dispositivos.");
        }
    }

    private static Command command(SmartHome home, SmartHomeCommand.Action action) {
        return new SmartHomeCommand(home, action);
    }

    /** Cria um comando que precisa carregar um valor, como volume, canal ou temperatura. */
    private static Command command(SmartHome home, SmartHomeCommand.Action action, int value) {
        return new SmartHomeCommand(home, action, Integer.toString(value));
    }
}
