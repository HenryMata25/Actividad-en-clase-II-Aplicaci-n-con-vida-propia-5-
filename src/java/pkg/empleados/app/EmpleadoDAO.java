package pkg.empleados.app;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pkg.connection.app.ConexionBD;

@WebServlet(name = "EmpleadoDAO", urlPatterns = {"/empleados"})
public class EmpleadoDAO extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            ConexionBD conexion = new ConexionBD();

            insertarEmpleados(conexion);

            generarPaginaHTML(out, conexion);

            conexion.cerrarConexion();
        }
    }

    private void insertarEmpleados(ConexionBD conexion) {
        try {
            String sql = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";
            PreparedStatement ps = conexion.getConnection().prepareStatement(sql);

            ps.setString(1, "Jean carlos");
            ps.setString(2, "Ventas");
            ps.executeUpdate();

            ps.setString(1, "Edith Flores");
            ps.setString(2, "Area de Ingles");
            ps.executeUpdate();

            ps.setString(1, "Camila Salas");
            ps.setString(2, "Recursos Humanos");
            ps.executeUpdate();

            ps.close();
            System.out.println("Empleados insertados correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar empleados: " + e.getMessage());
        }
    }

    private void listarEmpleados(PrintWriter out, ConexionBD conexion) {
        try {
            Statement st = conexion.getConnection().createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM empleados ORDER BY id");

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String departamento = rs.getString("departamento");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + nombre + "</td>");
                out.println("<td>" + departamento + "</td>");
                out.println("</tr>");
            }

            rs.close();
            st.close();

        } catch (SQLException ex) {
            out.println("<tr><td colspan='3'>Error: " + ex.getMessage() + "</td></tr>");
        }
    }

    private void generarPaginaHTML(PrintWriter out, ConexionBD conexion) {
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Lista de Empleados</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Lista de Empleados</h1>");
        out.println("<table border='1'>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Nombre</th>");
        out.println("<th>Departamento</th>");
        out.println("</tr>");

        listarEmpleados(out, conexion);

        out.println("</table>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet que inserta y lista empleados de la empresa";
    }
}
