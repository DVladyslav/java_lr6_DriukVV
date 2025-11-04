package st_lr6.test;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import st_lr6.main.Translator;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TranslatorTest {

    @TempDir
    Path tempDir;

    @Test
    void loadFromFile_shouldCreateAndLoadInitialFile_whenFileDoesNotExist() {
        File testFile = tempDir.resolve("new_dict.txt").toFile();
        String filepath = testFile.getAbsolutePath();
        assertFalse(testFile.exists());
        Translator translator = new Translator(filepath);
        assertTrue(testFile.exists());
        assertEquals("привіт", translator.getTranslation("hello"));
        assertEquals("код", translator.getTranslation("code"));
    }

    @Test
    void loadFromFile_shouldLoadExistingFile() throws IOException {
        File testFile = tempDir.resolve("existing_dict.txt").toFile();
        try (PrintWriter out = new PrintWriter(testFile, StandardCharsets.UTF_8)) {
            out.println("apple:яблуко");
            out.println("banana:банан");
        }
        Translator translator = new Translator(testFile.getAbsolutePath());
        assertEquals("яблуко", translator.getTranslation("apple"));
        assertEquals("банан", translator.getTranslation("banana"));
        assertNull(translator.getTranslation("hello"));
    }

    @Test
    void addWord_shouldAppendToFile() throws IOException {
        File testFile = tempDir.resolve("append_test.txt").toFile();
        Translator translator = new Translator(testFile.getAbsolutePath());
        assertEquals("джава", translator.getTranslation("java"));
        translator.addWord("computer", "комп'ютер");
        assertEquals("комп'ютер", translator.getTranslation("computer"));
        List<String> lines = Files.readAllLines(testFile.toPath(), StandardCharsets.UTF_8);
        String lastLine = lines.getLast();
        assertEquals("computer:комп'ютер", lastLine);
        assertEquals("hello:привіт", lines.getFirst());
    }

    @Test
    void translate_shouldWorkCorrectly() {
        File testFile = tempDir.resolve("translate_test.txt").toFile();
        Translator translator = new Translator(testFile.getAbsolutePath());
        translator.addWord("is", "є");
        String phrase1 = "Hello, world!";
        assertEquals("Привіт, світ!", translator.translate(phrase1));
        String phrase2 = "HeLLo, unknown word.";
        assertEquals("Привіт, unknown слово.", translator.translate(phrase2));
        String phrase3 = "Hello java code.";
        assertEquals("Привіт джава код.", translator.translate(phrase3));
        String phrase4 = "Hello Unknown Word.";
        assertEquals("Привіт Unknown Слово.", translator.translate(phrase4));
        String phrase5 = "Java is simple code. (Test)";
        assertEquals("Джава є простий код. (Test)", translator.translate(phrase5));
        assertEquals("", translator.translate(""));
        assertEquals(".,.!", translator.translate(".,.!"));
    }
}