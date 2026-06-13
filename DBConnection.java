package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection - Singleton-style JDBC connection helper.
 *
 * NOTE: For production use, replace this with a connection pool
 * (e.g., Apache DBCP or HikariCP) to handle concurrent requests safely.
 *
 * Assumptions:
 *  - MySQL running on localhost:3306
 *  - Database name: ipl_db
 *  - Default credentials: root / password  (update as needed)
 */
public class DBConnection {

    // ── Configuration ──────────────────────────────────────────────────────────
    private static final String URL      = "jdbc:mysql://localhost:3306/ipl_db?useSSL=false&serverTimezone=UTC";
    private static final String USER     = "root";
    private static final String PASSWORD = "Tiger#5valli"; // ← change before running

    private static Connection con;

    /** Returns a shared Connection, creating it on first call. */
    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("[DBConnection] Connected to ipl_db successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("[DBConnection] MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("[DBConnection] Connection failed: " + e.getMessage());
        }
        return con;
    }

    /** Closes the shared connection (call on application shutdown). */
    public static void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("[DBConnection] Connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("[DBConnection] Error closing connection: " + e.getMessage());
        }
    }

    // Private constructor - utility class, not meant to be instantiated
    private DBConnection() {}
}
