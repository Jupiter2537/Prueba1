package com.pagina.pagina4;

import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public boolean registrarUsuario(Usuario usuario) {
        if (usuarioRepository.existeUsuario(usuario.getCorreo())) {
            return false; // correo duplicado
        }
        usuarioRepository.registrar(usuario);
        return true;
    }

    public Usuario iniciarSesion(String correo, String contraseña) {
        Usuario usuario = usuarioRepository.buscarPorCorreo(correo);
        if (usuario != null && usuario.getContraseña().equals(contraseña)) {
            return usuario;
        }
        return null;
    }
}
