
package lab_6;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Locale;

// Клас перекладача
class Translator {

    private final HashMap<String, String> dictionary =
            new HashMap<>();

    // Додавання пари слів до словника
    public void addWord(String english, String ukrainian) {

        dictionary.put(
                english.toLowerCase(Locale.ROOT),
                ukrainian
        );
    }

    // Переклад фрази
    public String translate(String phrase) {

        String[] words = phrase.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            String translation = dictionary.getOrDefault(
                    word.toLowerCase(Locale.ROOT),
                    "[" + word + "]"
            );

            result.append(translation).append(" ");
        }

        return result.toString().trim();
    }

    // Виведення словника
    public void showDictionary() {

        dictionary.forEach((english, ukrainian) ->
                System.out.println(
                        english + " - " + ukrainian
                ));
    }
}

// Головний клас
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        // Початкове наповнення словника
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("i", "я");
        translator.addWord("you", "ти");
        translator.addWord("love", "люблю");
        translator.addWord("java", "Java");
        translator.addWord("study", "вивчаю");
        translator.addWord("programming", "програмування");
        translator.addWord("good", "добрий");
        translator.addWord("morning", "ранок");
        translator.addWord("day", "день");
        translator.addWord("book", "книга");
        translator.addWord("computer", "комп'ютер");
        translator.addWord("language", "мова");
        translator.addWord("university", "університет");

        while (true) {

            System.out.println("\n=== LAB 6: TRANSLATOR ===");
            System.out.println("1. Add word");
            System.out.println("2. Translate phrase");
            System.out.println("3. Show dictionary");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {

                int choice = Integer.parseInt(
                        scanner.nextLine()
                );

                switch (choice) {

                    case 1:

                        System.out.print("English word: ");
                        String english = scanner.nextLine().trim();

                        System.out.print("Ukrainian translation: ");
                        String ukrainian = scanner.nextLine().trim();

                        if (english.isEmpty() ||
                                ukrainian.isEmpty()) {

                            System.out.println("Invalid input!");
                            break;
                        }

                        translator.addWord(english, ukrainian);

                        System.out.println("Word added!");
                        break;

                    case 2:

                        System.out.print("Enter English phrase: ");

                        String phrase = scanner.nextLine().trim();

                        System.out.println(
                                "Translation: " +
                                translator.translate(phrase)
                        );

                        break;

                    case 3:

                        translator.showDictionary();
                        break;

                    case 0:

                        scanner.close();
                        return;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Enter a number!");
            }
        }
    }
}
