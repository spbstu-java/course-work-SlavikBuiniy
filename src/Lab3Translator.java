import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Lab3Translator {

    public static String translateText(String dictionaryPath, String inputText) {
        StringBuilder output = new StringBuilder();

        try {
            Dictionary dictionary = new Dictionary();
            dictionary.loadFromFile(dictionaryPath);
            Translator translator = new Translator(dictionary);

            String translatedText = translator.translate(inputText);
            output.append("Перевод: ").append(translatedText);

        } catch (InvalidFileFormatException | FileReadException e) {
            output.append("Ошибка: ").append(e.getMessage());
        }

        return output.toString();
    }
}

class Dictionary {
    private Map<String, String> translations;

    public Dictionary() {
        this.translations = new HashMap<>();
    }

    public void loadFromFile(String filePath) throws InvalidFileFormatException, FileReadException {
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            for (String line : lines) {
                String[] parts = line.split("\\|");
                if (parts.length != 2) {
                    throw new InvalidFileFormatException("Неверный формат файла: " + line);
                }
                translations.put(parts[0].trim().toLowerCase(), parts[1].trim());
            }
        } catch (IOException e) {
            throw new FileReadException("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    public Map<String, String> getTranslations() {
        return this.translations;
    }
}

class Translator {
    private final Map<String, String> translations;

    public Translator(Dictionary dictionary) {
        translations = dictionary.getTranslations();
    }

    public String translate(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        StringBuilder translatedText = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String wordToTranslate = null;
            String maxLengthTranslation = words[i];

            for (int j = 1; j <= words.length - i; j++) {
                String phrase = String.join(" ", Arrays.copyOfRange(words, i, i + j));
                if (translations.containsKey(phrase)) {
                    wordToTranslate = translations.get(phrase);
                    maxLengthTranslation = phrase;
                }
            }

            translatedText.append(wordToTranslate != null ? wordToTranslate : maxLengthTranslation).append(" ");
            i += maxLengthTranslation.split("\\s+").length - 1;
        }
        return translatedText.toString().trim();
    }
}

class FileReadException extends RuntimeException {
    public FileReadException(String message) {
        super(message);
    }
}

class InvalidFileFormatException extends RuntimeException {
    public InvalidFileFormatException(String message) {
        super(message);
    }
}