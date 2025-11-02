package com.musicapp.model;

import java.time.LocalDateTime;

/**
 * Modelo de datos para un artista
 */
public class Artista {
    
    private int id;
    private String nombre;
    private String pais;
    private String biografia;
    private LocalDateTime fechaCreacion;

    // Constructor vacío
    public Artista() {
    }

    // Constructor con parámetros
    public Artista(int id, String nombre, String pais, String biografia, LocalDateTime fechaCreacion) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.biografia = biografia;
        this.fechaCreacion = fechaCreacion;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
