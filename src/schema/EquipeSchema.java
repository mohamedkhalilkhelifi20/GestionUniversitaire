package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class EquipeSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS equipes (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                projet_id INT NOT NULL,
                nom_equipe VARCHAR(100),
                taille_min INT DEFAULT 1,
                taille_max INT DEFAULT 5,
                FOREIGN KEY (projet_id) REFERENCES projets(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table EQUIPES créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
