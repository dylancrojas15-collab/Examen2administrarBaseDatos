package myapp.servlets;

import myapp.conexion.Conexion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;

@WebServlet("/CrearTablaServlet")
public class CrearTablaServlet extends HttpServlet {

    private static final Set<String> TIPOS_PERMITIDOS = Set.of(
            "VARCHAR(50)",
            "INT",
            "DECIMAL(10,2)",
            "DATE"
    );

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombreTabla = request.getParameter("nombreTabla");
        String[] nombresCampos =
                request.getParameterValues("nombreCampo");
        String[] tiposCampos =
                request.getParameterValues("tipoCampo");

        String mensaje;

        try {
            validarNombre(nombreTabla, "nombre de la tabla");

            if (nombresCampos == null || tiposCampos == null
                    || nombresCampos.length != tiposCampos.length) {
                throw new IllegalArgumentException("Debe agregar por lo menos un campo.");
            }

            StringBuilder sql = new StringBuilder();
            sql.append("CREATE TABLE `")
               .append(nombreTabla)
               .append("` (");

            int camposAgregados = 0;

            for (int i = 0; i < nombresCampos.length; i++) {

                String nombreCampo = nombresCampos[i].trim();
                String tipoCampo = tiposCampos[i];

                
                if (nombreCampo.isEmpty()) {
                    continue;
                }

                validarNombre(nombreCampo, "nombre del campo");

                if (!TIPOS_PERMITIDOS.contains(tipoCampo)) {
                    throw new IllegalArgumentException("El tipo de dato no es permitido.");
                }

                if (camposAgregados > 0) {
                    sql.append(", ");
                }

                sql.append("`")
                   .append(nombreCampo)
                   .append("` ")
                   .append(tipoCampo);

                camposAgregados++;
            }

            if (camposAgregados == 0) {
                throw new IllegalArgumentException("Debe ingresar al menos un campo."
                );
            }

            sql.append(")");

            try (Connection con = Conexion.getConnection()) {

                if (con == null) {
                    throw new SQLException(
                            "No fue posible conectar con MySQL."
                    );
                }

                try (Statement statement = con.createStatement()) {statement.executeUpdate(sql.toString());
                }
            }

            mensaje = "La tabla '" + nombreTabla
                    + "' fue creada correctamente.";

        }
        catch (IllegalArgumentException e) {mensaje = "Error de validación: " + e.getMessage();

        } 
        catch (SQLException e) {mensaje = "Error al crear la tabla: " + e.getMessage();
        }

        request.setAttribute("mensaje", mensaje);
        request.getRequestDispatcher("/crearTabla.jsp")
               .forward(request, response);
    }

    private void validarNombre(String nombre, String elemento) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el " + elemento + "."
            );
        }

        
        if (!nombre.matches("[a-zA-Z][a-zA-Z0-9_]*")) {
            throw new IllegalArgumentException(
                    "El " + elemento + " solo puede contener letras, números y guion bajo."
            );
        }
    }
}