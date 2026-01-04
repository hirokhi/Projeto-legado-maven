package br.gov.detran.repository;

import java.util.ArrayList;
import java.util.List;

import br.gov.detran.model.Usuario;

public class UsuarioRepository {

    private static final List<Usuario> USUARIOS = new ArrayList<Usuario>();

    static {
        USUARIOS.add(new Usuario("admin", "123", "ADMIN"));
        USUARIOS.add(new Usuario("user1", "123", "USER"));
        USUARIOS.add(new Usuario("user2", "123", "USER"));
        USUARIOS.add(new Usuario("user3", "123", "MANAGER"));
    }

    public static Usuario autenticar(String login, String senha) {

        for (Usuario u : USUARIOS) {
            if (u.getLogin().equals(login) &&
                u.getSenha().equals(senha)) {
                return u;
            }
        }
        return null;
    }
}
