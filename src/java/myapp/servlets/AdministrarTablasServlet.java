package myapp.servlets;

import myapp.conexion.Conexion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/AdministrarTablasServlet")
public class AdministrarTablasServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        mostrarTablas(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombreTabla = request.getParameter("nombreTabla");
        String mensaje;
        boolean operacionCorrecta = false;

        try {

            if (nombreTabla == null || nombreTabla.trim().isEmpty()) {
                throw new IllegalArgumentException("Debe seleccionar una tabla.");
            }

            nombreTabla = nombreTabla.trim();

            if (!nombreTabla.matches("[a-zA-Z][a-zA-Z0-9_]*")) {
                throw new IllegalArgumentException("El nombre de la tabla no es válido."
                );
            }

            try (Connection con = Conexion.getConnection()) {

                if (con == null) {
                    throw new SQLException("No fue posible conectar con MySQL."
                    );
                }

                if (!tablaExiste(con, nombreTabla)) {
                    throw new SQLException("La tabla seleccionada no existe."
                    );
                }

                String sql = "DROP TABLE `" + nombreTabla + "`";

                try (Statement statement = con.createStatement()) {
                    statement.executeUpdate(sql);
                }
            }

            mensaje = "La tabla '" + nombreTabla + "' fue eliminada correctamente.";

            operacionCorrecta = true;

        } catch (IllegalArgumentException e) {

            mensaje = "Error de validación: " + e.getMessage();

        } catch (SQLException e) {

            mensaje = "Error al eliminar la tabla: "+ e.getMessage();
        }

        request.setAttribute("mensaje", mensaje);
        request.setAttribute("operacionCorrecta",operacionCorrecta
        );

        mostrarTablas(request, response);
    }

    private boolean tablaExiste(Connection con,
                                String nombreTabla)
            throws SQLException {

        DatabaseMetaData metadata = con.getMetaData();

        try (ResultSet resultado = metadata.getTables(
                con.getCatalog(),null,nombreTabla,new String[]{"TABLE"})) {

            return resultado.next();
        }
    }

    private void mostrarTablas(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        List<String> tablas = new ArrayList<>();

        try (Connection con = Conexion.getConnection()) {

            if (con == null) {
                throw new SQLException("No fue posible conectar con MySQL."
                );
            }

            DatabaseMetaData metadata = con.getMetaData();

            try (ResultSet resultado = metadata.getTables(
                    con.getCatalog(),null,"%",new String[]{"TABLE"})) {

                while (resultado.next()) {
                    tablas.add(resultado.getString("TABLE_NAME")
                    );
                }
            }

        } catch (SQLException e) {

            request.setAttribute(
                    "mensaje",
                    "Error al consultar las tablas: "
                    + e.getMessage()
            );

            request.setAttribute("operacionCorrecta",false);
        }

        request.setAttribute("tablas", tablas);

        request.getRequestDispatcher("/administrarTablas.jsp"
        ).forward(request, response);
    }
}