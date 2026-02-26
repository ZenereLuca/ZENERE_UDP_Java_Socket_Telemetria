import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() {
        String url = "jdbc:sqlite:database/telemetry.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Connessione al database avvenuta con successo!");
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }
}
