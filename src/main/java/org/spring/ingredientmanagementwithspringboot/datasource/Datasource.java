package org.spring.ingredientmanagementwithspringboot.datasource;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
public class Datasource {

    private final Dotenv dotenv = Dotenv.configure()
            .directory("./")
            .ignoreIfMissing()
            .load();

    public Connection getConnection() {
        try {
            // Récupération des variables
            String jdbcURl = dotenv.get("DB_URL");
            String user = dotenv.get("DB_USERNAME");
            String password = dotenv.get("DB_PASSWORD");

            // LOG DE DÉBOGAGE (À supprimer après réussite)
            if (jdbcURl == null) {
                throw new RuntimeException("ERREUR : La variable DB_URL est vide. Vérifiez l'emplacement du fichier .env");
            }

            return DriverManager.getConnection(jdbcURl, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur de connexion : " + e.getMessage());
        }
    }
    public void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}