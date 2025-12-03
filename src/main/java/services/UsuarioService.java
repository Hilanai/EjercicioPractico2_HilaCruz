package services;

import plataforma.academica.domain.Usuario;

public interface UsuarioService {
    Usuario registrarUsuario(Usuario usuario);
    Usuario buscarPorEmail(String email);
}
