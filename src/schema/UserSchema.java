package schema;

import database.DBConnection;

import java.sql.Connection;
import java.sql.Statement;

public class UserSchema {

    public static void create() {

        String sql = """
    CREATE TABLE IF NOT EXISTS users (
        id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
        nom VARCHAR(100) NOT NULL,
        prenom VARCHAR(100) NOT NULL,
        email VARCHAR(150) UNIQUE NOT NULL,
        password_hash VARCHAR(255) NOT NULL,
        role VARCHAR(20) NOT NULL CHECK (role IN ('ETUDIANT','ENSEIGNANT','ADMIN')),
        actif BOOLEAN DEFAULT TRUE,
        date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );
""";


        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            System.out.println("Table USERS créée !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
