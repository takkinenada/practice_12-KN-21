package practice_12;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;1
import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final String FILE_NAME = "document.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=== Меню текстового редактора ===");
            System.out.println("1. Записати до файлу");
            System.out.println("2. Прочитати увесь вміст файлу");
            System.out.println("3. Вийти з редактора");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                writeToFile(scanner);
            } else if (choice.equals("2")) {
                readFromFile();
            } else if (choice.equals("3")) {
                System.out.println("Роботу завершено. Вихід з редактора...");
                isRunning = false;
            } else {
                System.out.println("Невідома команда! Будь ласка, оберіть 1, 2 або 3.");
            }
        }

        scanner.close();
    }

    private static void writeToFile(Scanner scanner) {
        System.out.print("Введіть рядок для запису: ");
        String textLine = scanner.nextLine();

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(textLine + "\n");
            System.out.println("-> Рядок успішно записано до файлу.");
        } catch (IOException e) {
            System.out.println("-> Помилка запису до файлу: " + e.getMessage());
        }
    }

    private static void readFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("-> Файл ще не створено або він порожній. Спочатку запишіть щось до нього.");
            return;
        }

        System.out.println("\n--- Вміст файлу ---");
        try (FileReader reader = new FileReader(file)) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println("-------------------");
        } catch (IOException e) {
            System.out.println("-> Помилка читання з файлу: " + e.getMessage());
        }
    }
}