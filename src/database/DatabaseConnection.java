package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hospital_db";

    private static final String USER = "root";

    private static final String PASSWORD = "Hospital@123";

    public static Connection getConnection() {

        Connection conn = null;

        try {

            conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println(
                    "Database Connected Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return conn;
    }
}