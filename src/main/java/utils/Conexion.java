package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url = "jdbc:mysql://localhost:3306/DAWPC1v102";
    private static final String username = "root";
    private static final String password = "";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException e){
            System.out.println("No se encontró el driver: " + e);
        }catch (SQLException sqle) {
            System.out.println("No se pudo conectar a la base de datos: " + sqle);
        }
        return conn;
    }
}
