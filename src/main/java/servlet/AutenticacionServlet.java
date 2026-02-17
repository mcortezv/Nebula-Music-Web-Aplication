package servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import respositories.UsuarioDB;

import java.io.IOException;

@WebServlet(name = "AutenticacionServlet", urlPatterns = {"/autenticacion"})
public class AutenticacionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String contrasenia = request.getParameter("contrasenia");

        boolean valido = UsuarioDB.autenticar(correo, contrasenia);

        if (valido) {
            response.sendRedirect("index.html");
        } else {
            response.sendRedirect("error.html");
        }

    }
}
