package st_lr6.main;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            Translator translator = new Translator("dictionary.txt");
            boolean running = true;
            while (running) {
                printMenu();
                String input = scanner.nextLine();
                switch (input) {
                    case "1":
                        translator.displayDictionary();
                        break;
                    case "2":
                        doAddWord(scanner, translator);
                        break;
                    case "3":
                        doTranslate(scanner, translator);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Завершення роботи...");
                        break;
                    default:
                        System.out.println("Невірний вибір. Будь ласка, введіть число від 0 до 3.");
                }
                if(running) {
                    System.out.println("\n(Натисніть Enter, щоб повернутися в меню...)");
                    scanner.nextLine();
                }
            }
        } catch (Exception e) {
            System.err.println("Сталася критична помилка: " + e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
        System.out.println("1. Відобразити словник");
        System.out.println("2. Наповнити словник");
        System.out.println("3. Перекласти слово або фразу");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    private static void doAddWord(Scanner scanner, Translator translator) {
        System.out.println("\n--- Додавання слова ---");
        System.out.print("Введіть англійське слово: ");
        String english = scanner.nextLine().trim();
        System.out.print("Введіть український переклад: ");
        String ukrainian = scanner.nextLine().trim();
        if (english.isEmpty() || ukrainian.isEmpty()) {
            System.out.println("Помилка! Обидва слова не можуть бути порожніми.");
            return;
        }
        if (translator.containsWord(english)) {
            String oldTranslation = translator.getTranslation(english);
            System.out.println("--- ПОПЕРЕДЖЕННЯ ---");
            System.out.println("Слово '" + english + "' вже є у словнику з перекладом: '" + oldTranslation + "'.");
            System.out.print("Бажаєте оновити переклад на '" + ukrainian + "'? (y/n): ");
            String confirmation = scanner.nextLine().trim();
            if (confirmation.equalsIgnoreCase("y")) {
                translator.addWord(english, ukrainian);
                System.out.println("Пару '" + english + "' -> '" + ukrainian + "' ОНОВЛЕНО (і збережено у файл).");
            } else {
                System.out.println("Дію скасовано. Старий переклад '" + oldTranslation + "' залишено.");
            }
        } else {
            translator.addWord(english, ukrainian);
            System.out.println("Пару '" + english + "' -> '" + ukrainian + "' ДОДАНО (і збережено у файл).");
        }
    }

    private static void doTranslate(Scanner scanner, Translator translator) {
        System.out.println("\n--- Переклад фрази ---");
        System.out.print("Введіть фразу англійською: ");
        String phrase = scanner.nextLine();
        if (phrase.trim().isEmpty()) {
            System.out.println("Фраза порожня. Нічого перекладати.");
            return;
        }
        String translation = translator.translate(phrase);
        System.out.println("-------------------------");
        System.out.println("Переклад: " + translation);
        System.out.println("-------------------------");
    }
}