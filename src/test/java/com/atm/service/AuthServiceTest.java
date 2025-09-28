package com.atm.service;

import com.atm.dao.UsuarioDAO;
import com.atm.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthServiceTest {

    private UsuarioDAO usuarioDAO;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        usuarioDAO = mock(UsuarioDAO.class);
        authService = new AuthService(usuarioDAO);
    }

    @Test
    void loginUsuarioCorrecto() throws Exception {
        Usuario mockUsuario = new Usuario();
        mockUsuario.setId(1);
        mockUsuario.setNombreUsuario("testUser");
        mockUsuario.setContraseña("1234");
        mockUsuario.setTipo("Usuario");

        when(usuarioDAO.findByCredentials("testUser", "1234")).thenReturn(mockUsuario);

        Usuario result = authService.login("testUser", "1234");

        assertNotNull(result);
        assertEquals("testUser", result.getNombreUsuario());
        assertEquals("Usuario", result.getTipo());
    }

    @Test
    void loginUsuarioIncorrecto() {
        try {
            when(usuarioDAO.findByCredentials("wrongUser", "wrongPass")).thenReturn(null);

            Exception exception = assertThrows(Exception.class, () -> {
                authService.login("wrongUser", "wrongPass");
            });

            assertEquals("Usuario o contraseña incorrectos", exception.getMessage());
        } catch (Exception e) {
            fail("No debería lanzar excepción aquí");
        }
    }
}
