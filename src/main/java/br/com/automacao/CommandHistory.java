package br.com.automacao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Mantem os comandos executados e grava ou reaplica seu historico em disco.
 */
public class CommandHistory {
    private final Path file;
    private final SmartHome receiver;
    private final List<Command> commands = new ArrayList<>();

    public CommandHistory(Path file, SmartHome receiver) {
        this.file = Objects.requireNonNull(file, "O arquivo do historico e obrigatorio.");
        this.receiver = Objects.requireNonNull(receiver, "O receptor da residencia e obrigatorio.");
    }

    public void executeAndStore(Command command) throws IOException {
        Objects.requireNonNull(command, "O comando e obrigatorio.");
        command.execute();
        commands.add(command);
        try {
            store();
        } catch (IOException exception) {
            commands.remove(commands.size() - 1);
            throw exception;
        }
    }

    /**
     * Grava o historico completo por substituicao atomica quando suportada pelo sistema.
     */
    public void store() throws IOException {
        Path target = file.toAbsolutePath();
        Path parent = target.getParent();
        Files.createDirectories(parent);
        Path temporaryFile = Files.createTempFile(parent, target.getFileName().toString(), ".tmp");
        try {
            List<String> records = commands.stream().map(Command::serialize).toList();
            Files.write(temporaryFile, records, StandardCharsets.UTF_8);
            try {
                Files.move(temporaryFile, target,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporaryFile, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    /**
     * Reconstrui os comandos do arquivo e executa-os em ordem no receptor atual.
     */
    public int load() throws IOException {
        commands.clear();
        if (!Files.exists(file)) {
            return 0;
        }

        List<Command> loadedCommands = new ArrayList<>();
        List<String> records = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (int index = 0; index < records.size(); index++) {
            try {
                loadedCommands.add(SmartHomeCommand.fromRecord(receiver, records.get(index)));
            } catch (IllegalArgumentException exception) {
                throw new IOException("Comando invalido na linha " + (index + 1) + " do historico.", exception);
            }
        }

        // Reexecutar em ordem restaura o estado final sem gravar entradas duplicadas.
        for (Command command : loadedCommands) {
            try {
                command.execute();
                commands.add(command);
            } catch (RuntimeException exception) {
                throw new IOException("Falha ao reaplicar o comando " + commands.size() + " do historico.", exception);
            }
        }
        return commands.size();
    }

    public int size() {
        return commands.size();
    }
}
