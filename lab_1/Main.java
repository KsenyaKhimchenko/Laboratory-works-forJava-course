import java.util.Scanner;

public class Main {

    // Функція переведення десяткового числа в іншу систему числення
    public static String convertToBase(int number, int base) {
        if (number == 0) {
            return "0";
        }

        String result = "";

        while (number > 0) {
            int remainder = number % base;

            // Для чисел 10-15 використовуємо A-F
            if (remainder < 10) {
                result = (char) ('0' + remainder) + result;
            } else {
                result = (char) ('A' + remainder - 10) + result;
            }

            number = number / base;
        }

        return result;
    }

    // Функція, яка виконує всі необхідні перетворення
    public static String[] convertNumber(int number) {
        String[] result = new String[3];

        result[0] = convertToBase(number, 2);
        result[1] = convertToBase(number, 8);
        result[2] = convertToBase(number, 16);

        return result;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть позитивне ціле число: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Помилка: число повинно бути позитивним.");
        } else {

            String[] result = convertNumber(number);

            System.out.println("Двійкова система: " + result[0]);
            System.out.println("Вісімкова система: " + result[1]);
            System.out.println("Шістнадцяткова система: " + result[2]);
        }

        scanner.close();
    }
}