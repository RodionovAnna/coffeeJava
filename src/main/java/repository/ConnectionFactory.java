package repository;

import exception.DBException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class ConnectionFactory {
    public static Connection getConnection() throws ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        String url = "jdbc:postgresql://db:5432/coffee";
        try {
            return DriverManager.getConnection(url, "postgres", "741852");
        } catch (SQLException e) {
            throw new DBException(e);
        }
    }
}
