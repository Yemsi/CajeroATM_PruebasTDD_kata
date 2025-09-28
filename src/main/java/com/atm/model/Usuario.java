package com.atm.model;

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String contraseña;
    private String tipo;

    // Constructor vacío (necesario para poder hacer "new Usuario()")
    public Usuario() {
    }

    // Constructor con parámetros (opcional, por si quieres inicializar más rápido)
    public Usuario(int id, String nombreUsuario, String contraseña, String tipo) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.tipo = tipo;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
