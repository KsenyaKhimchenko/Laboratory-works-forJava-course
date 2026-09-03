import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputService {

    private final Scanner scanner;

    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public InputService(Scanner scanner) {
        this.scanner = scanner;
    }

    public CuratorJournalEntry readEntry() {

        System.out.println("\n=== Створення запису в журналі куратора ===");

        String lastName = readName("Введіть прізвище студента: ");
        String firstName = readName("Введіть ім'я студента: ");
        LocalDate birthDate = readBirthDate();
        String phone = readPhone();
        String street = readStreet();
        String house = readHouse();
        int apartment = readApartment();

        return new CuratorJournalEntry(
                lastName,
                firstName,
                birthDate,
                phone,
                street,
                house,
                apartment
        );
    }

    private String readName(String message) {

        while (true) {

            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (value.matches("[А-Яа-яІіЇїЄєҐґA-Za-z'’-]{2,50}")) {
                return value;
            }

            System.out.println(
                    "Помилка! Значення повинно містити тільки літери."
            );
        }
    }

    private LocalDate readBirthDate() {

        while (true) {

            System.out.print(
                    "Введіть дату народження (дд.мм.рррр): "
            );

            String value = scanner.nextLine().trim();

            try {

                LocalDate birthDate =
                        LocalDate.parse(value, dateFormatter);

                if (birthDate.isAfter(LocalDate.now())) {
                    System.out.println(
                            "Помилка! Дата народження не може бути в майбутньому."
                    );
                    continue;
                }

                return birthDate;

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Помилка! Використовуйте формат дд.мм.рррр."
                );
            }
        }
    }

    private String readPhone() {

        while (true) {

            System.out.print(
                    "Введіть номер телефону (+380XXXXXXXXX): "
            );

            String phone = scanner.nextLine().trim();

            if (phone.matches("\\+380\\d{9}")) {
                return phone;
            }

            System.out.println(
                    "Помилка! Номер повинен мати формат +380XXXXXXXXX."
            );
        }
    }

    private String readStreet() {

        while (true) {

            System.out.print("Введіть назву вулиці: ");
            String street = scanner.nextLine().trim();

            if (!street.isEmpty()) {
                return street;
            }

            System.out.println(
                    "Помилка! Назва вулиці не може бути порожньою."
            );
        }
    }

    private String readHouse() {

        while (true) {

            System.out.print("Введіть номер будинку: ");
            String house = scanner.nextLine().trim();

            if (house.matches("[0-9]+[A-Za-zА-Яа-яІіЇїЄєҐґ]?")) {
                return house;
            }

            System.out.println(
                    "Помилка! Введіть коректний номер будинку."
            );
        }
    }

    private int readApartment() {

        while (true) {

            System.out.print("Введіть номер квартири: ");
            String value = scanner.nextLine().trim();

            try {

                int apartment = Integer.parseInt(value);

                if (apartment > 0) {
                    return apartment;
                }

                System.out.println(
                        "Помилка! Номер квартири повинен бути більше 0."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Помилка! Номер квартири повинен бути числом."
                );
            }
        }
    }
}