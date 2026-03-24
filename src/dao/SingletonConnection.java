package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {
    private static Connection cnx;
    private SingletonConnection()  {
        try {
            cnx = DriverManager.getConnection("jdbc:postgresql://localhost:5432/universite","postgres","medkh");

        }catch (SQLException e) {
            throw new RuntimeException("Erreur de connexion PostgreSQL : " + e.getMessage());
        }

    }

    public static Connection getInstance()
    {
        if(cnx == null)
            new SingletonConnection();
        return cnx;
    }
}
