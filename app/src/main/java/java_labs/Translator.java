import java.util.HashMap;
import java.util.Map;

public class Translator {
    private final Map<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        dictionary.put(english.toLowerCase(), ukrainian.toLowerCase());
    }

    public String translate(String phrase) {
        StringBuilder result = new StringBuilder();
        String[] words = phrase.toLowerCase().split("\\s+");

        for (String word : words) {
            String translated = dictionary.getOrDefault(word, "[" + word + "]");
            result.append(translated).append(" ");
        }

        return result.toString().trim();
    }

    public void preload() {
        addWord("hello", "привіт");
        addWord("world", "світ");
        addWord("my", "мій");
        addWord("name", "ім'я");
        addWord("is", "є");
        addWord("cat", "кіт");
        addWord("dog", "пес");
        addWord("friend", "друг");
    }
}