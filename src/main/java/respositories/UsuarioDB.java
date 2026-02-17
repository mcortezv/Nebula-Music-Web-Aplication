package respositories;

import models.Usuario;

import java.util.HashMap;
import java.util.Map;

public class UsuarioDB {
    private static Map<String, Usuario> usuarios = new HashMap<>();

    public static void registrarUsuario(Usuario usuario) {
        usuarios.put(usuario.getCorreo(), usuario);
    }

    public static boolean autenticar(String correo, String contrasenia) {
        if (!usuarios.containsKey(correo)) {
            return false;
        }
        return usuarios.get(correo).getContrasenia().equals(contrasenia);
    }

    public static boolean existeCorreo(String correo) {
        return usuarios.containsKey(correo);
    }
}
