package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class SujetSchema {
    public static void create() {
        String sql = """
            CREATE TABLE IF NOT EXISTS sujets (
                id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                matiere_id INT NOT NULL,
                titre VARCHAR(200) NOT NULL,
                description TEXT,

                origine VARCHAR(20) CHECK (origine IN ('ENSEIGNANT','ETUDIANT')),
                statut VARCHAR(20) CHECK (statut IN ('BROUILLON','PUBLIE','REFUSE')),

                createur_id INT NOT NULL,
                date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                FOREIGN KEY (matiere_id) REFERENCES matieres(id),
                FOREIGN KEY (createur_id) REFERENCES users(id)
            );
        """;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table Sujet créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

