
package lab_10;

import java.lang.reflect.Field;
import java.util.Scanner;

public class ReflectionDemo {

    // Зміна значення рядка через рефлексію
    public static void changeString(
            String original, String replacement)
            throws ReflectiveOperationException {

        Field valueField =
                String.class.getDeclaredField("value");

        valueField.setAccessible(true);

        if (valueField.getType() == char[].class) {

            // Java 8
            valueField.set(
                    original,
                    replacement.toCharArray()
            );

        } else {

            // Java 9+
            byte[] newValue =
                    (byte[]) valueField.get(replacement);

            valueField.set(original, newValue.clone());

            Field coderField =
                    String.class.getDeclaredField("coder");

            coderField.setAccessible(true);

            coderField.setByte(
                    original,
                    coderField.getByte(replacement)
            );
        }

        // Скидання кешованого хеш-коду
        Field hashField =
                String.class.getDeclaredField("hash");

        hashField.setAccessible(true);
        hashField.setInt(original, 0);

        try {

            Field hashIsZeroField =
                    String.class.getDeclaredField("hashIsZero");

            hashIsZeroField.setAccessible(true);
            hashIsZeroField.setBoolean(original, false);

        } catch (NoSuchFieldException ignored) {
            // Для старих версій Java
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== REFLECTION DEMO ===");

        try {

            // Спосіб 1: строковий літерал
            String literal = "OriginalLab10";

            System.out.println("\nString literal:");
            System.out.println("Before: " + literal);

            changeString(literal, "ModifiedLab10");

            System.out.println("After: " + literal);

            // Спосіб 2: введення з клавіатури
            System.out.print("\nEnter a string: ");
            String input = scanner.nextLine();

            System.out.print("Enter replacement: ");
            String replacement = scanner.nextLine();

            System.out.println("Before: " + input);

            changeString(input, replacement);

            System.out.println("After: " + input);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            scanner.close();
        }
    }
}
