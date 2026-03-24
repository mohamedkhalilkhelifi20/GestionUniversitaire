package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class EnseignantSchema {

    public static void create() {

        String sql = """
            CREATE TABLE IF NOT EXISTS enseignants (
               id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                user_id INT UNIQUE NOT NULL,
                grade VARCHAR(50),
                specialite VARCHAR(100),
                FOREIGN KEY (user_id) REFERENCES users(id)
            );
        """;

        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Table ENSEIGNANTS créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
