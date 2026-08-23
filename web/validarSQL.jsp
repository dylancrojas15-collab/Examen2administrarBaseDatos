

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Validar consulta SQL</title>
<link rel="stylesheet"
      href="${pageContext.request.contextPath}/estilos.css">
    
</head>

<body>
<header class="encabezado">
    <h2>Examen 2</h2>
    <p>Administración de base de datos MySQL</p>
</header>
<div class="contenedor">

    <h1>Validación de consultas SQL</h1>

    <p>
        Ingrese una consulta de tipo
        <strong>SELECT</strong> para comprobar si está correctamente escrita.
    </p>

    <form action="${pageContext.request.contextPath}/ValidarSQLServlet"
          method="post">

        <textarea name="consulta"
                  placeholder="Escriba la consulta SQL..."
                  required><%
            if (request.getAttribute("consultaIngresada") != null) {
                out.print(request.getAttribute("consultaIngresada"));
            }
        %></textarea>

        <br>

        <button type="submit">Validar consulta</button>

        <a href="index.jsp" class="volver">
            Volver al menú
        </a>

    </form>

    <% if (request.getAttribute("mensaje") != null) {

        Boolean valida =
                (Boolean) request.getAttribute("valida");

        String clase = Boolean.TRUE.equals(valida)
                ? "correcta"
                : "error";
    %>

        <div class="<%= clase %>">
            <%= request.getAttribute("mensaje") %>
        </div>

    <% } %>

    <div class="ejemplo">
        <strong>Consulta de prueba:</strong>
        <br><br>
        <code>SELECT * FROM productos;</code>
    </div>

</div>

</body>
</html>