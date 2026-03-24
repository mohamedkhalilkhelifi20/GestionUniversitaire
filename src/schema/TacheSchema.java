package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class TacheSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS taches (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                projet_id INT NOT NULL,
                titre VARCHAR(200) NOT NULL,
                description TEXT,
                assigne_a INT,
                statut VARCHAR(20) CHECK (statut IN ('A_FAIRE','EN_COURS','TERMINEE')),
                progression INT DEFAULT 0,
                date_debut DATE,
                date_fin_prevue DATE,
                date_fin_reelle DATE,

                FOREIGN KEY (projet_id) REFERENCES projets(id),
                FOREIGN KEY (assigne_a) REFERENCES etudiants(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table TACHES créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
