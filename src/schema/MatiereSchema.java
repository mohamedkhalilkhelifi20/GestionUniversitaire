package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class MatiereSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS matieres (
                id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                nom VARCHAR(150) NOT NULL,
                enseignant_id INT NOT NULL,

                niveau VARCHAR(10) NOT NULL CHECK (
                    niveau IN ('L1','L2','L3','PREPA1','PREPA2','M1','M2','G1','G2','G3')
                ),

                filiere VARCHAR(50) NOT NULL CHECK (
                    filiere IN ('INFORMATIQUE','GENIE_LOGICIEL','RESEAUX','DS','BI','SECURITE')
                ),

                mode_projet VARCHAR(20) NOT NULL CHECK (
                    mode_projet IN ('PROF_ONLY','ETUD_ONLY','MIXED')
                ),

                type_projet VARCHAR(20) NOT NULL CHECK (
                    type_projet IN ('INDIVIDUEL','GROUPE')
                ),

                evaluation VARCHAR(30) NOT NULL CHECK (
                    evaluation IN ('EXAMEN','PROJET','PROJET_SOUTENANCE','MIXTE')
                ),

                FOREIGN KEY (enseignant_id)
                    REFERENCES enseignants(id)
                    ON DELETE CASCADE
              
            );
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Table MATIERES créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
