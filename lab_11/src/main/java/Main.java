
import java.sql.*;
import java.util.Scanner;

public class Main {

    // Виведення результатів SQL-запиту
    private static void printResults(ResultSet rs)
            throws SQLException {

        ResultSetMetaData metadata = rs.getMetaData();

        int columns = metadata.getColumnCount();
        boolean found = false;

        while (rs.next()) {

            found = true;

            for (int i = 1; i <= columns; i++) {

                System.out.print(
                        metadata.getColumnLabel(i)
                        + ": " + rs.getString(i)
                );

                if (i < columns) {
                    System.out.print(" | ");
                }
            }

            System.out.println();
        }

        if (!found) {
            System.out.println("Дані не знайдено.");
        }
    }

    // 1. Список усіх співробітників
    private static void showEmployees(Connection connection)
            throws SQLException {

        String sql = """
                SELECT e.id, e.surname, e.name,
                       e.position, TRIM(d.name) AS department
                FROM employees e
                JOIN departments d
                    ON e.department_id = d.id
                ORDER BY e.id
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            printResults(rs);
        }
    }

    // 2. Список усіх завдань
    private static void showTasks(Connection connection)
            throws SQLException {

        String sql = """
                SELECT t.id, t.description,
                       e.surname, e.name
                FROM tasks t
                JOIN employees e
                    ON t.employee_id = e.id
                ORDER BY t.id
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            printResults(rs);
        }
    }

    // Допоміжний метод: список відділів
    private static void showDepartments(Connection connection)
            throws SQLException {

        String sql = """
                SELECT id, TRIM(name) AS name, phone
                FROM departments
                ORDER BY id
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            printResults(rs);
        }
    }

    // 3. Співробітники зазначеного відділу
    private static void showEmployeesByDepartment(
            Connection connection, int departmentId)
            throws SQLException {

        String sql = """
                SELECT id, surname, name, position
                FROM employees
                WHERE department_id = ?
                ORDER BY id
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, departmentId);

            try (ResultSet rs = statement.executeQuery()) {
                printResults(rs);
            }
        }
    }

    // 4. Додавання завдання співробітнику
    private static void addTask(
            Connection connection,
            int employeeId,
            String description)
            throws SQLException {

        if (description.isBlank()
                || description.length() > 50) {

            System.out.println(
                    "Опис повинен містити від 1 до 50 символів."
            );

            return;
        }

        String sql = """
                INSERT INTO tasks (description, employee_id)
                VALUES (?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, description);
            statement.setInt(2, employeeId);

            statement.executeUpdate();

            System.out.println("Завдання успішно додано.");
        }
    }

    // 5. Завдання зазначеного співробітника
    private static void showEmployeeTasks(
            Connection connection, int employeeId)
            throws SQLException {

        String sql = """
                SELECT id, description, employee_id
                FROM tasks
                WHERE employee_id = ?
                ORDER BY id
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            try (ResultSet rs = statement.executeQuery()) {
                printResults(rs);
            }
        }
    }

    // 6. Видалення співробітника
    private static void deleteEmployee(
            Connection connection, int employeeId)
            throws SQLException {

        String sql = """
                DELETE FROM employees
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            int deleted = statement.executeUpdate();

            if (deleted > 0) {

                System.out.println(
                        "Співробітника та його завдання видалено."
                );

            } else {

                System.out.println(
                        "Співробітника не знайдено."
                );
            }
        }
    }

    // Консольне меню
    private static void showMenu() {

        System.out.println("\n=== LAB 11: DATABASES ===");

        System.out.println("1. Список всіх співробітників");
        System.out.println("2. Список всіх завдань");
        System.out.println("3. Співробітники відділу");
        System.out.println("4. Додати завдання");
        System.out.println("5. Завдання співробітника");
        System.out.println("6. Видалити співробітника");
        System.out.println("7. Список відділів");
        System.out.println("0. Вихід");

        System.out.print("Оберіть пункт меню: ");
    }

    private static int readId(
            Scanner scanner, String message) {

        System.out.print(message);

        return Integer.parseInt(
                scanner.nextLine().trim()
        );
    }

    public static void main(String[] args) {

        try (Connection connection =
                     DatabaseConnection.getConnection();

             Scanner scanner = new Scanner(System.in)) {

            System.out.println(
                    "Підключення до PostgreSQL успішне!"
            );

            boolean running = true;

            while (running) {

                showMenu();

                String choice = scanner.nextLine().trim();

                try {

                    switch (choice) {

                        case "1":
                            showEmployees(connection);
                            break;

                        case "2":
                            showTasks(connection);
                            break;

                        case "3":

                            showDepartments(connection);

                            int departmentId = readId(
                                    scanner,
                                    "Номер відділу: "
                            );

                            showEmployeesByDepartment(
                                    connection, departmentId
                            );

                            break;

                        case "4":

                            int employeeId = readId(
                                    scanner,
                                    "Номер співробітника: "
                            );

                            System.out.print("Опис завдання: ");

                            String description =
                                    scanner.nextLine();

                            addTask(
                                    connection,
                                    employeeId,
                                    description
                            );

                            break;

                        case "5":

                            int taskEmployeeId = readId(
                                    scanner,
                                    "Номер співробітника: "
                            );

                            showEmployeeTasks(
                                    connection, taskEmployeeId
                            );

                            break;

                        case "6":

                            int deleteId = readId(
                                    scanner,
                                    "Номер співробітника: "
                            );

                            deleteEmployee(
                                    connection, deleteId
                            );

                            break;

                        case "7":
                            showDepartments(connection);
                            break;

                        case "0":
                            running = false;
                            System.out.println("До побачення!");
                            break;

                        default:
                            System.out.println(
                                    "Некоректний пункт меню."
                            );
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Помилка: введіть ціле число."
                    );

                } catch (SQLException e) {

                    System.out.println(
                            "Помилка SQL: " + e.getMessage()
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Помилка підключення: " + e.getMessage()
            );
        }
    }
}
