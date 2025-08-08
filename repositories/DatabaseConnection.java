package repositories    ;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // URL de connexion, à adapter (host, port, nom BD)
    private static final String URL = "jdbc:postgresql://localhost:5432/maxit221";

    // Identifiants PostgreSQL
    private static final String USER = "postgres";
    private static final String PASSWORD = "aichaly7654321";

    static {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("fichier drive PostgreSQL chargé.");
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement du driver PostgreSQL");
            e.printStackTrace();
        }
    }

    // Méthode pour récupérer la connexion
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
