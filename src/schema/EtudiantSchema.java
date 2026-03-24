package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class EtudiantSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS etudiants (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                user_id INT UNIQUE NOT NULL,
                matricule VARCHAR(50) UNIQUE NOT NULL,
                
                -- ENUM niveau
                niveau VARCHAR(10) CHECK (niveau IN ('L1','L2','L3', 'PREPA1', 'PREPA2','M1','M2','G1','G2','G3')),
                
                -- ENUM filiere
                filiere VARCHAR(50) CHECK (
                    filiere IN ('INFORMATIQUE','GENIE_LOGICIEL','RESEAUX','DS','BI','SECURITE','AUTRE')
                ),

                FOREIGN KEY (user_id) REFERENCES users(id)
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table ETUDIANTS créée (avec ENUM niveau & filiere) !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
