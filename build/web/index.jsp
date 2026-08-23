<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Examen 2 - Menú principal</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/estilos.css">
</head>

<body>

<header class="encabezado">
    <h2>Examen 2</h2>
    <p>Sistema de administración de base de datos MySQL</p>
</header>

<main class="menu-principal">

    <h1>Menú principal</h1>

    <p class="subtitulo">
        Seleccione el ejercicio que desea utilizar
    </p>

    <div class="tarjetas">

        <section class="tarjeta">

            <div class="icono">1</div>

            <h2>Crear tablas</h2>

            <p>
                Permite crear tablas nuevas indicando el nombre,
                los campos y sus respectivos tipos de datos.
            </p>

            <a class="boton"
               href="${pageContext.request.contextPath}/crearTabla.jsp">
                Ingresar
            </a>

        </section>

        <section class="tarjeta">

            <div class="icono">2</div>

            <h2>Validar SQL</h2>

            <p>
                Comprueba si una consulta SQL está correctamente
                escrita y muestra los errores encontrados.
            </p>

            <a class="boton"
               href="${pageContext.request.contextPath}/validarSQL.jsp">
                Ingresar
            </a>

        </section>

        <section class="tarjeta">

            <div class="icono">3</div>

            <h2>Administrar tablas</h2>

            <p>
                Muestra las tablas existentes y permite
                seleccionar y eliminar una tabla.
            </p>

            <a class="boton"
               href="${pageContext.request.contextPath}/AdministrarTablasServlet">
                Ingresar
            </a>

        </section>

    </div>

</main>

<footer class="pie">
    Examen 2 — Administración de bases de datos
</footer>

</body>
</html>