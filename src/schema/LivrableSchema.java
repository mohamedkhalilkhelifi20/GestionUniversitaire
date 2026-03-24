package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class LivrableSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS livrables (
                id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                projet_id INT NOT NULL,
                type VARCHAR(50),
                fichier VARCHAR(255),
                version VARCHAR(20),
                date_depot TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                commentaire_encadrant TEXT,
                valide BOOLEAN DEFAULT FALSE,

                FOREIGN KEY (projet_id) REFERENCES projets(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table LIVRABLES créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
