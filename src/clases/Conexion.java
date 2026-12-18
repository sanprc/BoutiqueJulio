package clases;

import java.sql.*;
/**
 *
 * @author Sandra Milagros Vásquez Piscoya
 */
public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/dbjulio";
    private static final String USER = "root";
    private static final String PASSWORD = "Contraseña_de_mysql*";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a MySQL!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
        return con;
    }
}
