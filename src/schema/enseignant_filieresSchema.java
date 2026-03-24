package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class enseignant_filieresSchema {
    public static void create() {

        String sql = """
         CREATE TABLE IF NOT EXISTS enseignant_filieres (
                    enseignant_id INT NOT NULL,
                    filiere VARCHAR(50) NOT NULL CHECK (
                        filiere IN ('INFORMATIQUE','GENIE_LOGICIEL','RESEAUX','DS','BI','SECURITE')
                    ),
                    PRIMARY KEY (enseignant_id, filiere),
                    FOREIGN KEY (enseignant_id) REFERENCES enseignants(id)
                );
                
              
        """;

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Table enseignant_filieres créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
