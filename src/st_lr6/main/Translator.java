package st_lr6.main;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Translator {

    private final Map<String, String> dictionary;
    private final String dictionaryFilename;

    public Translator(String filename) {
        if (filename == null || filename.isBlank()) {
            throw new IllegalArgumentException("Ім'я файлу не може бути порожнім або null");
        }
        this.dictionary = new HashMap<>();
        this.dictionaryFilename = filename;
        loadFromFile();
    }

    private void loadFromFile() {
        File file = new File(dictionaryFilename);
        try (Scanner fileScanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    dictionary.put(parts[0].toLowerCase().trim(), parts[1].trim());
                }
            }
            System.out.println("Словник успішно завантажено з " + dictionaryFilename);
        } catch (FileNotFoundException e) {
            System.out.println("Файл " + dictionaryFilename + " не знайдено. Створюємо новий...");
            createInitialFile();
            loadFromFile();
        } catch (IOException e) {
            System.err.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    private void createInitialFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(dictionaryFilename))) {
            out.println("hello:привіт");
            out.println("world:світ");
            out.println("java:джава");
            out.println("task:завдання");
            out.println("simple:простий");
            out.println("menu:меню");
            out.println("file:файл");
            out.println("read:читати");
            out.println("write:писати");
            out.println("add:додати");
            out.println("dictionary:словник");
            out.println("translate:перекласти");
            out.println("word:слово");
            out.println("phrase:фраза");
            out.println("cat:кіт");
            out.println("dog:собака");
            out.println("sun:сонце");
            out.println("moon:місяць");
            out.println("water:вода");
            out.println("code:код");
            System.out.println("Створено " + dictionaryFilename + " з 20 словами.");
        } catch (IOException e) {
            System.err.println("Помилка при створенні файлу: " + e.getMessage());
        }
    }

    public void addWord(String english, String ukrainian) {
        dictionary.put(english.toLowerCase().trim(), ukrainian.trim());
        appendWordToFile(english.trim(), ukrainian.trim());
    }

    private void appendWordToFile(String english, String ukrainian) {
        try (FileWriter fw = new FileWriter(dictionaryFilename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(english + ":" + ukrainian);
        } catch (IOException e) {
            System.err.println("Помилка при дозаписі у файл: " + e.getMessage());
        }
    }

    public void displayDictionary() {
        if (dictionary.isEmpty()) {
            System.out.println("Словник порожній.");
            return;
        }
        System.out.println("--- Словник (" + dictionary.size() + ") ---");
        dictionary.forEach((englishKey, ukrainianValue) -> System.out.println(englishKey + " -> " + ukrainianValue));
        System.out.println("---------------------------------");
    }
    public String translate(String phrase) {
        StringBuilder translatedPhrase = new StringBuilder();
        String[] words = phrase.split(" ");
        for (String word : words) {
            if (word.isEmpty()) continue;
            String coreWord = word.replaceAll("[^a-zA-Z]", "");
            String punctuation = word.replaceAll("[a-zA-Z]", "");
            if (coreWord.isEmpty()) {
                translatedPhrase.append(punctuation).append(" ");
                continue;
            }
            boolean startsWithCapital = Character.isUpperCase(coreWord.charAt(0));
            String baseTranslation = dictionary.get(coreWord.toLowerCase());
            if (baseTranslation == null) {
                translatedPhrase.append(word).append(" ");
            } else {
                String finalWord;
                if (startsWithCapital) {
                    finalWord = capitalize(baseTranslation);
                } else {
                    finalWord = baseTranslation;
                }
                translatedPhrase.append(finalWord).append(punctuation).append(" ");
            }
        }
        return translatedPhrase.toString().trim();
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public boolean containsWord(String english) {
        return dictionary.containsKey(english.toLowerCase().trim());
    }

    public String getTranslation(String english) {
        return dictionary.get(english.toLowerCase().trim());
    }
}