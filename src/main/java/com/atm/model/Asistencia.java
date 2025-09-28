package com.atm.model;

import java.time.LocalDateTime;

public class Asistencia {
    private int id;
    private int usuarioId;
    private LocalDateTime fechaHora;
    private String descripcion;

    public Asistencia() {}

    public Asistencia(int id, int usuarioId, LocalDateTime fechaHora, String descripcion) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.fechaHora = fechaHora;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Asistencia{" +
                "id=" + id +
                ", usuarioId=" + usuarioId +
                ", fechaHora=" + fechaHora +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}

