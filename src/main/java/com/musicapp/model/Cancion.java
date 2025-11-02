package com.musicapp.model;

import java.time.LocalDateTime;

/**
 * Modelo de datos para una canción
 */
public class Cancion {
    
    private int id;
    private String titulo;
    private int artistaId;
    private String artistaNombre;
    private int albumId;
    private String albumTitulo;
    private int duracion; // en segundos
    private String genero;
    private int anio;
    private String rutaArchivo;
    private int calificacion; // 0-5 estrellas
    private int reproducciones;
    private LocalDateTime fechaAgregada;

    // Constructor vacío
    public Cancion() {
    }

    // Constructor completo
    public Cancion(int id, String titulo, int artistaId, String artistaNombre, 
                   int albumId, String albumTitulo, int duracion, String genero, 
                   int anio, String rutaArchivo, int calificacion, 
                   int reproducciones, LocalDateTime fechaAgregada) {
        this.id = id;
        this.titulo = titulo;
        this.artistaId = artistaId;
        this.artistaNombre = artistaNombre;
        this.albumId = albumId;
        this.albumTitulo = albumTitulo;
        this.duracion = duracion;
        this.genero = genero;
        this.anio = anio;
        this.rutaArchivo = rutaArchivo;
        this.calificacion = calificacion;
        this.reproducciones = reproducciones;
        this.fechaAgregada = fechaAgregada;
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

    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public String getAlbumTitulo() {
        return albumTitulo;
    }

    public void setAlbumTitulo(String albumTitulo) {
        this.albumTitulo = albumTitulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getDuracionFormateada() {
        int minutos = duracion / 60;
        int segundos = duracion % 60;
        return String.format("%d:%02d", minutos, segundos);
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }

    public int getReproducciones() {
        return reproducciones;
    }

    public void setReproducciones(int reproducciones) {
        this.reproducciones = reproducciones;
    }

    public LocalDateTime getFechaAgregada() {
        return fechaAgregada;
    }

    public void setFechaAgregada(LocalDateTime fechaAgregada) {
        this.fechaAgregada = fechaAgregada;
    }

    @Override
    public String toString() {
        return titulo + " - " + artistaNombre;
    }
}
