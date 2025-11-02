package com.musicapp.model;

import java.time.LocalDateTime;

/**
 * Modelo de datos para un álbum
 */
public class Album {
    
    private int id;
    private String titulo;
    private int artistaId;
    private String artistaNombre;
    private int anio;
    private String genero;
    private String portadaUrl;
    private LocalDateTime fechaCreacion;

    // Constructor vacío
    public Album() {
    }

    // Constructor con parámetros
    public Album(int id, String titulo, int artistaId, String artistaNombre, 
                 int anio, String genero, String portadaUrl, LocalDateTime fechaCreacion) {
        this.id = id;
        this.titulo = titulo;
        this.artistaId = artistaId;
        this.artistaNombre = artistaNombre;
        this.anio = anio;
        this.genero = genero;
        this.portadaUrl = portadaUrl;
        this.fechaCreacion = fechaCreacion;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getArtistaId() {
        return artistaId;
    }

    public void setArtistaId(int artistaId) {
        this.artistaId = artistaId;
    }

    public String getArtistaNombre() {
        return artistaNombre;
    }

    public void setArtistaNombre(String artistaNombre) {
        this.artistaNombre = artistaNombre;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPortadaUrl() {
        return portadaUrl;
    }

    public void setPortadaUrl(String portadaUrl) {
        this.portadaUrl = portadaUrl;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return titulo + " (" + anio + ")";
    }
}
