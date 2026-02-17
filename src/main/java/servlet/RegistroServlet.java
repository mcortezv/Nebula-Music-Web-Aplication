package servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Usuario;
import respositories.UsuarioDB;

import java.io.IOException;
import java.time.LocalDate;

@WebServlet(name = "RegistroServlet", urlPatterns = {"/registro"})
public class RegistroServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String nombre = request.getParameter("txt_name");
        String correo = request.getParameter("txt_correo");
        String contrasenia = request.getParameter("txt_contrasenia");
        String pseudonimo = request.getParameter("txt_pseudonimo");
        String estado = request.getParameter("rad_estado");
        String tipoCuenta = request.getParameter("sel_cuenta");
        String fechaNacimientoStr = request.getParameter("txt_fecha_nacimiento");
        String terminos = request.getParameter("chk_terminos");

        if (nombre == null || correo == null || contrasenia == null){
            response.sendRedirect("error.html");
            return;
        }

        if (UsuarioDB.existeCorreo(correo)) {
            response.sendRedirect("error.html");
            return;
        }

        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr);
        boolean aceptoTermino = terminos.equals("acepted");

        Usuario usuario = new Usuario(aceptoTermino, contrasenia, correo, estado, fechaNacimiento, nombre, pseudonimo, tipoCuenta);

        UsuarioDB.registrarUsuario(usuario);

        response.sendRedirect("iniciar-sesion.html");
    }
}
