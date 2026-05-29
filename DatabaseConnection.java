import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection.java
 * Utility class that creates and returns a JDBC connection to MySQL.
 *
 * Pattern used: Utility / Helper class (no need to instantiate).
 *
 * JDBC URL format:
 *   jdbc:mysql://<host>:<port>/<database>?useSSL=false&allowPublicKeyRetrieval=true
 */
public class DatabaseConnection {

    // ── Connection Settings ── CHANGE THESE TO MATCH YOUR MySQL SETUP ─────────
    private static final String URL      = "jdbc:mysql://localhost:3306/payroll_db"
                                           + "?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USERNAME = "root";       // your MySQL username
    private static final String PASSWORD = "root";       // your MySQL password

    // ── Private Constructor ───────────────────────────────────────────────────
    // Prevent instantiation — this is a utility class.
    private DatabaseConnection() {}

    // ── getConnection ─────────────────────────────────────────────────────────
    /**
     * Opens and returns a new JDBC connection.
     * The caller is responsible for closing it (use try-with-resources).
     *
     * @return  Connection object
     * @throws  SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        // DriverManager looks up the right driver via the jdbc:mysql:// prefix.
        // The MySQL Connector/J driver registers itself automatically (JDBC 4+).
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
