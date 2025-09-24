package pkg.connection.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Henry
 */
public class ConexionBD {

    private Connection conn;

    private final String URL = "jdbc:mysql://localhost:3306/empresa?useSSL=false&serverTimezone=UTC";
    private final String USER = "root";
    private final String PASS = "Admin$1234";

    public ConexionBD() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión establecida a la base de datos 'empresa'.");

        } catch (ClassNotFoundException ex) {
            System.out.println(" No se encontró el driver JDBC: " + ex.getMessage());
            ex.printStackTrace();
        } catch (SQLException ex) {
            System.out.println("Error al conectar a la BD: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public Connection getConnection() {
        return conn;
    }

    public void cerrarConexion() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println(" Conexión cerrada correctamente.");
            }
        } catch (SQLException ex) {
            System.out.println(" Error al cerrar la conexión: " + ex.getMessage());
        }
    }
}
