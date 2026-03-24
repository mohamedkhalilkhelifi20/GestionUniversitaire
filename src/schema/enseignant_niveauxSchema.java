package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class enseignant_niveauxSchema {
    public static void create() {

        String sql = """
          CREATE TABLE IF NOT EXISTS enseignant_niveaux (
                  enseignant_id INT NOT NULL,
                  niveau VARCHAR(10) NOT NULL CHECK (
                      niveau IN ('L1','L2','L3','PREPA1','PREPA2','M1','M2','G1','G2','G3')
                  ),
                  PRIMARY KEY (enseignant_id, niveau),
                  FOREIGN KEY (enseignant_id) REFERENCES enseignants(id)
              );
              
        """;

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Table enseignant_niveaux créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
