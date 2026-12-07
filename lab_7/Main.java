
package lab_7;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    // Обчислення середньої довжини рядків
    public static double averageLength(String[] strings) {

        return Arrays.stream(strings)
                .mapToInt(s -> s.length())
                .average()
                .orElse(0);
    }

    // Рядки, довжина яких менша за середню
    public static String[] shorterThanAverage(String[] strings) {

        double average = averageLength(strings);

        return Arrays.stream(strings)
                .filter(s -> s.length() < average)
                .toArray(String[]::new);
    }

    // Рядки, довжина яких більша за середню
    public static String[] longerThanAverage(String[] strings) {

        double average = averageLength(strings);

        return Arrays.stream(strings)
                .filter(s -> s.length() > average)
                .toArray(String[]::new);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LAB 7: LAMBDA EXPRESSIONS ===");

        try {

            System.out.print("Enter number of strings: ");
            int n = Integer.parseInt(scanner.nextLine());

            if (n <= 0) {
                System.out.println("Invalid number!");
                return;
            }

            String[] strings = new String[n];

            for (int i = 0; i < n; i++) {

                System.out.print("String " + (i + 1) + ": ");
                strings[i] = scanner.nextLine();
            }

            System.out.println("\nInitial array:");
            System.out.println(Arrays.toString(strings));

            System.out.printf(
                    "%nAverage length: %.2f%n",
                    averageLength(strings)
            );

            System.out.println("\nShorter than average:");
            System.out.println(
                    Arrays.toString(shorterThanAverage(strings))
            );

            System.out.println("\nLonger than average:");
            System.out.println(
                    Arrays.toString(longerThanAverage(strings))
            );

        } catch (NumberFormatException e) {

            System.out.println("Invalid input!");

        } finally {

            scanner.close();
        }
    }
}
