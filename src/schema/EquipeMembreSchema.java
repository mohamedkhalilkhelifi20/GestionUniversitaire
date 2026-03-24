package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class EquipeMembreSchema {

    public static void create() {

        String sql = """
    CREATE TABLE IF NOT EXISTS equipe_membre (
        equipe_id INT NOT NULL,
        etudiant_id INT NOT NULL,
        
        PRIMARY KEY (equipe_id, etudiant_id),

        FOREIGN KEY (equipe_id) REFERENCES equipes(id),
        FOREIGN KEY (etudiant_id) REFERENCES etudiants(id)
    );
""";


        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table EQUIPE_MEMBRE créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
