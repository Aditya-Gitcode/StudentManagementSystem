package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Gives the rest of the program a connection to the MySQL database. */
public class DBConnection {

    // Change these 3 values to match your own MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found. Put the mysql-connector-j jar in the lib folder.");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
