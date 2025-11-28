package app.classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Class to establish connection with sql database in pgAdmin 4
public class DatabaseConnection {
    private static final String url = "jdbc:postgresql://localhost:5433/finalproject";
    private static final String username = "postgres";
    private static final String password = "123horse";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found. Ensure it is added to project libraries.");
        }
        return DriverManager.getConnection(url, username, password);
    }
}
