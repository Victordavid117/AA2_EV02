<%-- 
    Document   : Panel
    Created on : 26/05/2026, 8:25:23 p. m.
    Author     : Karen Chaparro
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        rel="stylesheet"
            href="https://cdn.jsdelivr.net/npm/@picocss/pico@2/css/pico.min.css"
            >
    </head>
    <body>
        <%
            if (session.getAttribute("usuario") == null) {
                response.sendRedirect("index.html");
                return;
            }
             %>
             <main class="container">
        <h1>Bienvenido!</h1>
            </main>
    </body>
</html>
