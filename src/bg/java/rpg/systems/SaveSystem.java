package bg.java.rpg.systems;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Записва и чете историята на битките.
 * Демонстрира Работа с файлове (File I/O).
 */
public class SaveSystem {
    private static final String FILE_NAME = "highscores.txt";

    public static void saveResult(String result) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(result);
            writer.newLine();
            System.out.println("Резултатът е записан във файл.");
        } catch (IOException e) {
            System.err.println("Грешка при писане във файл: " + e.getMessage());
        }
    }

    public static List<String> loadHistory() {
        List<String> history = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()) return history;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            System.err.println("Грешка при четене на файл: " + e.getMessage());
        }
        return history;
    }
}
