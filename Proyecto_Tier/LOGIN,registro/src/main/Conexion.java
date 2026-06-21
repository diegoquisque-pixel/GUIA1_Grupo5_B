package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexion JDBC con MySQL.
 * Cambia PASSWORD si tu usuario root usa otra contrasena.
 */
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/tierliebe_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el Driver JDBC de MySQL. Agrega mysql-connector-j.jar en Libraries.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
