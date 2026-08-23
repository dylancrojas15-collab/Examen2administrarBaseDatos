
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Administrar tablas</title>

    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/estilos.css">
</head>

<body>
<header class="encabezado">
    <h2>Examen 2</h2>
    <p>Administración de base de datos MySQL</p>
</header>
<div class="contenedor">

    <h1>Administración de tablas</h1>

    <p>
        Seleccione una tabla de la base de datos para eliminarla.
    </p>

    <%
        List<String> tablas =
                (List<String>) request.getAttribute("tablas");

        if (tablas != null && !tablas.isEmpty()) {
    %>

        <form action="${pageContext.request.contextPath}/AdministrarTablasServlet"
              method="post"
              onsubmit="return confirmarEliminacion();">

            <label>
                <strong>Tablas disponibles:</strong>
            </label>

            <br>

            <select name="nombreTabla" id="nombreTabla" required>
 
                <option value="">
                    Seleccione una tabla
                </option>

                <% for (String tabla : tablas) { %>

                    <option value="<%= tabla %>">
                        <%= tabla %>
                    </option>

                <% } %>

            </select>

            <br>

            <button type="submit" class="boton-eliminar">
    Eliminar tabla
</button>

            <a href="index.jsp" class="volver">
                Volver al menú
            </a>

        </form>

    <% } else { %>

        <div class="sin-tablas">
            No existen tablas disponibles.
        </div>

        <a href="index.jsp" class="volver">
            Volver al menú
        </a>

    <% } %>

    <% if (request.getAttribute("mensaje") != null) {

        Boolean correcta = (Boolean)
                request.getAttribute("operacionCorrecta");

        String clase = Boolean.TRUE.equals(correcta)
                ? "correcta"
                : "error";
    %>

        <div class="<%= clase %>">
            <%= request.getAttribute("mensaje") %>
        </div>

    <% } %>

</div>

<script>
    function confirmarEliminacion() {

        const seleccion =
                document.getElementById("nombreTabla");

        const nombre =
                seleccion.options[seleccion.selectedIndex].text;

        return confirm(
            "¿Está seguro de eliminar la tabla '" +
            nombre +
            "'?\n\nEsta acción no se puede deshacer."
        );
    }
</script>

</body>
</html>