package utils;

import java.io.*;

/**
 * Клас для збереження та відтворення логів боїв у текстовому файлі.
 */
public class FileManager {
    /**
     * Шлях до файлу, куди зберігається лог бою.
     */
    private static final String FILE_PATH = "battle_log.txt";

    /**
     * Записує текст логу бою у файл.
     *
     * @param data Текст для збереження у файл (лог бою)
     */
    public static void saveBattle(String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(data);
            System.out.println("Бій збережено у " + FILE_PATH);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Зчитує та виводить на консоль лог бою з файлу.
     * Якщо файл відсутній або виникла помилка читання ― повідомляє користувача.
     */
    public static void loadBattle() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            System.out.println("=== Відтворення бою ===");
            String line;
            while ((line = reader.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.out.println("Помилка зчитування файлу!");
        }
    }
}
