package pawpal;

import javax.swing.JOptionPane;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Dnevnik {
    // Fajl u koji se upisuju aktivnosti
    private static final Path FAJL = Path.of("dnevnik.txt");

    // Kako se ispisuje vrijeme, npr. 04.12.2026. 11:15:32
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy. HH:mm:ss");

    // Dodaj jedan red u dnevnik: vrijeme + sta se desilo
    public static void zapisi(String aktivnost) {
        String red = LocalDateTime.now().format(FORMAT) + " - " + aktivnost + "\n";
        try {
            Files.writeString(FAJL, red, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Greška pri upisu u dnevnik: " + ex.getMessage());
        }
    }
}