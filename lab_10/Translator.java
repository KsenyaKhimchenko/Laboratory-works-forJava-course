
package lab_10;

import java.util.HashMap;
import java.util.Map;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.*;

public class Translator {

    private static final Logger logger =
            Logger.getLogger(Translator.class.getName());

    private static final Map<String, String> dictionary =
            new HashMap<>();

    private static ResourceBundle messages;

    // Налаштування системи логування
    private static void configureLogger()
            throws Exception {

        logger.setUseParentHandlers(false);
        logger.setLevel(Level.FINE);

        // Виведення повідомлень у консоль
        ConsoleHandler console = new ConsoleHandler();

        console.setLevel(Level.WARNING);
        console.setFormatter(new SimpleFormatter());

        logger.addHandler(console);

        // Запис повідомлень у текстовий файл
        FileHandler file = new FileHandler(
                "lab_10/translator.log", true
        );

        file.setLevel(Level.FINE);
        file.setEncoding("UTF-8");
        file.setFormatter(new SimpleFormatter());

        logger.addHandler(file);
    }

    // Ініціалізація словника
    private static void initializeDictionary() {

        dictionary.put("hello", "привіт");
        dictionary.put("world", "світ");
        dictionary.put("computer", "комп'ютер");
        dictionary.put("book", "книга");
        dictionary.put("student", "студент");
        dictionary.put("university", "університет");
        dictionary.put("programming", "програмування");

        logger.info("Dictionary initialized");
    }

    // Встановлення мови інтерфейсу
    private static void setLanguage(String language) {

        Locale locale = Locale.forLanguageTag(language);

        messages = ResourceBundle.getBundle(
                "location.messages", locale
        );

        logger.info("Language changed to: " + language);
    }

    // Отримання локалізованого повідомлення
    private static String text(String key) {

        return messages.getString(key);
    }

    // Виведення меню
    private static void showMenu() {

        System.out.println("\n=== " + text("title") + " ===");

        System.out.println("1. " + text("translate"));
        System.out.println("2. " + text("add"));
        System.out.println("3. " + text("show"));
        System.out.println("4. " + text("language"));
        System.out.println("0. " + text("exit"));

        System.out.print(text("choice") + ": ");
    }

    // Переклад слова
    private static void translate(Scanner scanner) {

        System.out.print(text("enter.word") + ": ");

        String word = scanner.nextLine()
                .trim()
                .toLowerCase(Locale.ROOT);

        logger.fine("Translation requested: " + word);

        if (dictionary.containsKey(word)) {

            System.out.println(
                    text("translation") + ": "
                    + dictionary.get(word)
            );

            logger.info("Word translated: " + word);

        } else {

            System.out.println(text("not.found"));

            logger.warning("Word not found: " + word);
        }
    }

    // Додавання слова до словника
    private static void addWord(Scanner scanner) {

        System.out.print(text("enter.word") + ": ");

        String word = scanner.nextLine()
                .trim()
                .toLowerCase(Locale.ROOT);

        System.out.print(text("enter.translation") + ": ");

        String translation = scanner.nextLine().trim();

        if (word.isEmpty() || translation.isEmpty()) {

            System.out.println(text("invalid"));

            logger.warning("Empty word or translation");

            return;
        }

        dictionary.put(word, translation);

        System.out.println(text("added"));

        logger.info("Word added: " + word);
    }

    // Виведення словника
    private static void showDictionary() {

        logger.fine("Displaying dictionary");

        dictionary.forEach((word, translation) ->
                System.out.println(
                        word + " - " + translation
                )
        );
    }

    // Вибір мови
    private static void chooseLanguage(Scanner scanner) {

        System.out.println("1. English");
        System.out.println("2. Українська");

        System.out.print(text("choice") + ": ");

        String choice = scanner.nextLine();

        switch (choice) {

            case "1":
                setLanguage("en");
                break;

            case "2":
                setLanguage("uk");
                break;

            default:
                System.out.println(text("invalid"));
                logger.warning("Invalid language choice");
        }
    }

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            configureLogger();

            logger.info("Application started");

            // Демонстрація різних рівнів логування
            logger.finest("FINEST test message");
            logger.fine("FINE test message");
            logger.info("INFO test message");
            logger.warning("WARNING test message");
            logger.severe("SEVERE test message");

            initializeDictionary();
            setLanguage("uk");

            boolean running = true;

            while (running) {

                showMenu();

                String choice = scanner.nextLine();

                switch (choice) {

                    case "1":
                        translate(scanner);
                        break;

                    case "2":
                        addWord(scanner);
                        break;

                    case "3":
                        showDictionary();
                        break;

                    case "4":
                        chooseLanguage(scanner);
                        break;

                    case "0":
                        running = false;
                        System.out.println(text("goodbye"));
                        break;

                    default:
                        System.out.println(text("invalid"));
                        logger.warning(
                                "Invalid menu option"
                        );
                }
            }

            logger.info("Application finished");

        } catch (Exception e) {

            logger.log(
                    Level.SEVERE,
                    "Application error",
                    e
            );

        } finally {

            for (Handler handler : logger.getHandlers()) {

                handler.close();
                logger.removeHandler(handler);
            }
        }
    }
}
