import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        InputService inputService =
                new InputService(scanner);

        List<CuratorJournalEntry> journal =
                new ArrayList<>();

        boolean running = true;

        while (running) {

            System.out.println("\n==============================");
            System.out.println("      ЖУРНАЛ КУРАТОРА");
            System.out.println("==============================");
            System.out.println("1. Додати запис");
            System.out.println("2. Показати всі записи");
            System.out.println("0. Вийти");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    CuratorJournalEntry entry =
                            inputService.readEntry();

                    journal.add(entry);

                    System.out.println(
                            "\nЗапис успішно додано!"
                    );

                    break;

                case "2":

                    showAllEntries(journal);

                    break;

                case "0":

                    running = false;

                    System.out.println(
                            "Програму завершено."
                    );

                    break;

                default:

                    System.out.println(
                            "Помилка! Оберіть 1, 2 або 0."
                    );
            }
        }

        scanner.close();
    }

    private static void showAllEntries(
            List<CuratorJournalEntry> journal
    ) {

        if (journal.isEmpty()) {

            System.out.println(
                    "\nЖурнал поки що порожній."
            );

            return;
        }

        System.out.println("\n=== Усі записи журналу ===");

        for (int i = 0; i < journal.size(); i++) {

            System.out.println(
                    "\nЗапис №" + (i + 1)
            );

            System.out.println(
                    "------------------------------"
            );

            System.out.println(
                    journal.get(i)
            );
        }
    }
}