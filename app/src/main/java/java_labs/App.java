import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Translator translator = new Translator();
        translator.preload();

        Scanner scanner = new Scanner(System.in);

        System.out.println("English–Ukrainian Phrase Translator");
        System.out.println("====================================");

        // Adding custom words from the user
        System.out.print("Do you want to add your own words to the dictionary? (yes/no): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
            while (true) {
                System.out.print("Enter an English word (or 'stop' to finish): ");
                String eng = scanner.nextLine().trim().toLowerCase();
                if (eng.equals("stop"))
                    break;

                System.out.print("Enter the Ukrainian translation: ");
                String ukr = scanner.nextLine().trim().toLowerCase();
                translator.addWord(eng, ukr);
                System.out.println("Added: " + eng + " → " + ukr);
            }
        }

        // Phrase translation
        System.out.println("\nEnter an English phrase to translate:");
        String phrase = scanner.nextLine();

        String translated = translator.translate(phrase);
        System.out.println("\nTranslation into Ukrainian:");
        System.out.println(translated);
    }
}
