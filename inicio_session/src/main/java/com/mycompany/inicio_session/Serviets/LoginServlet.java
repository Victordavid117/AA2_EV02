package com.mycompany.inicio_session.Serviets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    // Asignamos directamente el valor "root" al usuario
    private final String DB_USER = "root"; 
    private final String DB_PASSWORD = ""; 
    private final String DB_URL = "jdbc:mysql://localhost:3306/servletlogin";

    private static final Logger LOGGER = Logger.getLogger(LoginServlet.class.getName());

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Es buena práctica asegurarse de recibir correctamente los caracteres como la 'ñ' o acentos
        request.setCharacterEncoding("UTF-8");
        
        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("Contraseña"); // Ojo: verifica que en tu HTML empiece con mayúscula 'Contraseña'

        // Cargamos el driver (en versiones modernas de JDBC esto es opcional, pero no estorba)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            LOGGER.log(Level.SEVERE, "No se encontró el driver de MySQL", ex);
        }

        // Consulta usando parámetros '?' para evitar Inyección SQL
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contraseña = ?";

        // El bloque try-with-resources asegura que todo se cierre solo al terminar
        try (Connection conexion = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            
            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Inicio de sesión exitoso
                    request.getSession().setAttribute("usuario", usuario);
                    response.sendRedirect("panel.jsp");
                } else {
                    // Credenciales incorrectas
                    response.sendRedirect("index.html");
                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error en la base de datos", ex);
            // En caso de error de base de datos, redirige al index o a una página de error
            response.sendRedirect("index.html"); 
        }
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
        return "Servlet de Login Seguro";
    }
}