package myapp.servlets;

import myapp.conexion.Conexion;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

@WebServlet("/ValidarSQLServlet")
public class ValidarSQLServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String consulta = request.getParameter("consulta");
        String mensaje;
        boolean valida = false;

        if (consulta == null || consulta.trim().isEmpty()) {

            mensaje = "Debe ingresar una consulta SQL.";

        } else {

            consulta = consulta.trim();

           
            if (!consulta.toUpperCase().startsWith("SELECT")) {

                mensaje = "Solamente se permiten consultas SELECT.";

            } else {

                try (Connection con = Conexion.getConnection()) {

                    if (con == null) {
                        throw new SQLException("No fue posible conectar con MySQL.");
                    }

                   
                    String sqlValidacion = "EXPLAIN " + consulta;

                    try (Statement statement = con.createStatement();
                         ResultSet resultado =
                                 statement.executeQuery(sqlValidacion)) {

                        mensaje = "La consulta SQL es válida.";
                        valida = true;
                    }

                } catch (SQLException e) {

                    mensaje = "La consulta SQL no es válida. Error: "+ e.getMessage();
                }
            }
        }

        request.setAttribute("mensaje", mensaje);
        request.setAttribute("valida", valida);
        request.setAttribute("consultaIngresada", consulta);

        request.getRequestDispatcher("/validarSQL.jsp")
               .forward(request, response);
    }
}