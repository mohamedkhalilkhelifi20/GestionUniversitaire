package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class ProjetSchema {
    public static void create() {
        String sql = """
                    CREATE TABLE IF NOT EXISTS projets (
                        id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        matiere_id INT NOT NULL,
                        sujet_id INT NOT NULL,
                        encadrant_id INT NOT NULL,
                
                        titre VARCHAR(200) NOT NULL,
                        description TEXT,
                
                        type_projet VARCHAR(20) CHECK (type_projet IN ('INDIVIDUEL','GROUPE')),
                        statut VARCHAR(20) CHECK (statut IN ('EN_COURS','SOUTENANCE','TERMINE','ANNULE')),
                
                        progression_globale INT DEFAULT 0,
                        date_debut DATE,
                        date_fin_prevue DATE,
                        date_fin_reelle DATE,
                
                        FOREIGN KEY (matiere_id) REFERENCES matieres(id),
                        FOREIGN KEY (sujet_id) REFERENCES sujets(id),
                        FOREIGN KEY (encadrant_id) REFERENCES enseignants(id)
                    );
                """;
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table PROJETS créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
