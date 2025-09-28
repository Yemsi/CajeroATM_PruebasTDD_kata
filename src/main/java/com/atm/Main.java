package com.atm;

import com.atm.dao.UsuarioDAO;
import com.atm.model.Usuario;
import com.atm.service.AuthService;
import java.sql.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://LAPTOP-9R1413A5:3306/atmdb"; // Ajusta con tu URL
        String user = "root";       // Ajusta tu usuario de MySQL
        String password = "Mafer0212"; // Ajusta tu contraseña de MySQL

        // try-with-resources: tanto la conexión como el scanner se cierran automáticamente
        try (Connection conn = DriverManager.getConnection(url, user, password);
            Scanner scanner = new Scanner(System.in)) {

            UsuarioDAO usuarioDAO = new UsuarioDAO(conn);
            AuthService authService = new AuthService(usuarioDAO);

            System.out.print("Usuario: ");
            String nombreUsuario = scanner.nextLine();

            System.out.print("Contraseña: ");
            String contraseña = scanner.nextLine();

            try {
                Usuario usuario = authService.login(nombreUsuario, contraseña);
                System.out.println("✅ Bienvenido " + usuario.getNombreUsuario() + " (" + usuario.getTipo() + ")");
            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
