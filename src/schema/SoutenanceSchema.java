package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class SoutenanceSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS soutenances (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                projet_id INT NOT NULL,
                date TIMESTAMP,
                salle VARCHAR(50),
                statut VARCHAR(20) CHECK (statut IN ('PLANIFIEE','REALISEE','ANNULEE')),
                
                FOREIGN KEY (projet_id) REFERENCES projets(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table SOUTENANCES créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
