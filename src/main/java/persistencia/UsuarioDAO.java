package persistencia;

import dto.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private final List<Usuario> usuarios = new ArrayList<>();

    public void guardarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarUsuario(String cedula) {
        return usuarios.stream()
                .filter(u -> u.getCedula().equals(cedula))
                .findFirst()
                .orElse(null);
    }
}