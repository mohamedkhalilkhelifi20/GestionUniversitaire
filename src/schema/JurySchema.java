package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class JurySchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS jury_membre (
                id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                soutenance_id INT NOT NULL,
                enseignant_id INT NOT NULL,
                role VARCHAR(20) CHECK (role IN ('PRESIDENT','EXAMINATEUR')),
                
                FOREIGN KEY (soutenance_id) REFERENCES soutenances(id),
                FOREIGN KEY (enseignant_id) REFERENCES enseignants(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table JURY_MEMBRE créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
