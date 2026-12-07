
import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    public static Connection getConnection()
            throws SQLException, IOException {

        Properties properties = new Properties();

        try (InputStream input =
                DatabaseConnection.class
                        .getClassLoader()
                        .getResourceAsStream("db.properties")) {

            if (input == null) {

                throw new IOException(
                        "db.properties not found"
                );
            }

            properties.load(input);
        }

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(
                url, user, password
        );
    }
}
