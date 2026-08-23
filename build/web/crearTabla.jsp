
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Crear tabla</title>

    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/estilos.css">
</head>

<body>
<header class="encabezado">
    <h2>Examen 2</h2>
    <p>Administración de base de datos MySQL</p>
</header>
<div class="contenedor">

    <h1>Creación de tablas</h1>

    <form action="${pageContext.request.contextPath}/CrearTablaServlet"
          method="post">

        <label>Nombre de la tabla:</label>

        <input type="text"
               name="nombreTabla"
               class="nombre-tabla"
               required>

        <h3>Campos de la tabla</h3>

        <% for (int i = 1; i <= 5; i++) { %>

            <div class="campo">

                <input type="text"
                       name="nombreCampo"
                       placeholder="Nombre del campo <%= i %>">

                <select name="tipoCampo">
                    <option value="VARCHAR(50)">VARCHAR(50)</option>
                    <option value="INT">INT</option>
                    <option value="DECIMAL(10,2)">DECIMAL(10,2)</option>
                    <option value="DATE">DATE</option>
                </select>

            </div>

        <% } %>

        <br>

        <button type="submit">Crear tabla</button>

        <a href="index.jsp" class="volver">
            Volver al menú
        </a>

    </form>

    <% if (request.getAttribute("mensaje") != null) { %>

        <div class="mensaje">
            <%= request.getAttribute("mensaje") %>
        </div>

    <% } %>

</div>

</body>
</html>