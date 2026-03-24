package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class NoteSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS notes (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                projet_id INT NOT NULL,
                enseignant_id INT NOT NULL,
                critere VARCHAR(150),
                note NUMERIC(5,2),
                commentaire TEXT,
                
                FOREIGN KEY (projet_id) REFERENCES projets(id),
                FOREIGN KEY (enseignant_id) REFERENCES enseignants(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table Note créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
