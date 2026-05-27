<%-- 
    Document   : new
    Created on : 27/05/2026, 1:19:12 p. m.
    Author     : Karen Chaparro
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
            if{
                background: greenyellow;
                font-size: 45px;
            }
            h1{
                background: black;
                font-size: 60px;
            }
            .g{
                background: darkgray;
                font-size: 40px;
            }
        </style>
    </head>
    <body>
    <center> 
        <h1>Crear Cuenta</h1>
        <form action="Datos" method="get">
            <label class="1">Nombre: </label>
            <input type="text" name="nom" class="g">
            <br><br>
            <label class="1">Apellidos: </label>
            <input type="text" name="ape" class="g">
            <br><br>
            <label class="1">Email: </label>
            <input type="text" name="ema" class="g">
            <br><br>
            <label class="1">Fecha:</label>
            <input class="text" name="fec" class="g">
            <br><br>
            <input type="submit" value="Crear" class="g">
           
    </center>
    </body>
</html>
