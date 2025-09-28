package com.atm.service;

import com.atm.dao.UsuarioDAO;
import com.atm.model.Usuario;

public class AuthService {
    private final UsuarioDAO usuarioDAO;

    public AuthService(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    public Usuario login(String nombreUsuario, String contraseña) throws Exception {
        Usuario usuario = usuarioDAO.findByCredentials(nombreUsuario, contraseña);
        if (usuario == null) {
            throw new Exception("Usuario o contraseña incorrectos");
        }
        return usuario;
    }
}

