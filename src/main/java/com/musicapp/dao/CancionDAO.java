package com.musicapp.dao;

import com.musicapp.model.Cancion;
import com.musicapp.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para operaciones CRUD de canciones
 */
public class CancionDAO {

    /**
     * Inserta una nueva canción en la base de datos
     */
    public boolean insertar(Cancion cancion) {
        String sql = """
            INSERT INTO canciones (titulo, artista_id, album_id, duracion, genero, 
                                   anio, ruta_archivo, calificacion, reproducciones)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, cancion.getTitulo());
            pstmt.setInt(2, cancion.getArtistaId());
            pstmt.setInt(3, cancion.getAlbumId());
            pstmt.setInt(4, cancion.getDuracion());
            pstmt.setString(5, cancion.getGenero());
            pstmt.setInt(6, cancion.getAnio());
            pstmt.setString(7, cancion.getRutaArchivo());
            pstmt.setInt(8, cancion.getCalificacion());
            pstmt.setInt(9, cancion.getReproducciones());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        cancion.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar canción: " + e.getMessage());
        }
        return false;
    }

    /**
     * Actualiza una canción existente
     */
    public boolean actualizar(Cancion cancion) {
        String sql = """
            UPDATE canciones 
            SET titulo = ?, artista_id = ?, album_id = ?, duracion = ?, 
                genero = ?, anio = ?, ruta_archivo = ?, calificacion = ?
            WHERE id = ?
        """;
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, cancion.getTitulo());
            pstmt.setInt(2, cancion.getArtistaId());
            pstmt.setInt(3, cancion.getAlbumId());
            pstmt.setInt(4, cancion.getDuracion());
            pstmt.setString(5, cancion.getGenero());
            pstmt.setInt(6, cancion.getAnio());
            pstmt.setString(7, cancion.getRutaArchivo());
            pstmt.setInt(8, cancion.getCalificacion());
            pstmt.setInt(9, cancion.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar canción: " + e.getMessage());
        }
        return false;
    }

    /**
     * Elimina una canción por su ID
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM canciones WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar canción: " + e.getMessage());
        }
        return false;
    }

    /**
     * Obtiene una canción por su ID
     */
    public Cancion obtenerPorId(int id) {
        String sql = """
            SELECT c.*, a.nombre as artista_nombre, al.titulo as album_titulo
            FROM canciones c
            LEFT JOIN artistas a ON c.artista_id = a.id
            LEFT JOIN albumes al ON c.album_id = al.id
            WHERE c.id = ?
        """;
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearCancion(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener canción: " + e.getMessage());
        }
        return null;
    }

    /**
     * Obtiene todas las canciones
     */
    public List<Cancion> obtenerTodas() {
        List<Cancion> canciones = new ArrayList<>();
        String sql = """
            SELECT c.*, a.nombre as artista_nombre, al.titulo as album_titulo
            FROM canciones c
            LEFT JOIN artistas a ON c.artista_id = a.id
            LEFT JOIN albumes al ON c.album_id = al.id
            ORDER BY c.fecha_agregada DESC
        """;
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                canciones.add(mapearCancion(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener canciones: " + e.getMessage());
        }
        return canciones;
    }

    /**
     * Busca canciones por título, artista o álbum
     */
    public List<Cancion> buscar(String termino) {
        List<Cancion> canciones = new ArrayList<>();
        String sql = """
            SELECT c.*, a.nombre as artista_nombre, al.titulo as album_titulo
            FROM canciones c
            LEFT JOIN artistas a ON c.artista_id = a.id
            LEFT JOIN albumes al ON c.album_id = al.id
            WHERE c.titulo LIKE ? OR a.nombre LIKE ? OR al.titulo LIKE ?
            ORDER BY c.titulo
        """;
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchTerm = "%" + termino + "%";
            pstmt.setString(1, searchTerm);
            pstmt.setString(2, searchTerm);
            pstmt.setString(3, searchTerm);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                canciones.add(mapearCancion(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar canciones: " + e.getMessage());
        }
        return canciones;
    }

    /**
     * Mapea un ResultSet a un objeto Cancion
     */
    private Cancion mapearCancion(ResultSet rs) throws SQLException {
        Cancion cancion = new Cancion();
        cancion.setId(rs.getInt("id"));
        cancion.setTitulo(rs.getString("titulo"));
        cancion.setArtistaId(rs.getInt("artista_id"));
        cancion.setArtistaNombre(rs.getString("artista_nombre"));
        cancion.setAlbumId(rs.getInt("album_id"));
        cancion.setAlbumTitulo(rs.getString("album_titulo"));
        cancion.setDuracion(rs.getInt("duracion"));
        cancion.setGenero(rs.getString("genero"));
        cancion.setAnio(rs.getInt("anio"));
        cancion.setRutaArchivo(rs.getString("ruta_archivo"));
        cancion.setCalificacion(rs.getInt("calificacion"));
        cancion.setReproducciones(rs.getInt("reproducciones"));
        
        Timestamp timestamp = rs.getTimestamp("fecha_agregada");
        if (timestamp != null) {
            cancion.setFechaAgregada(timestamp.toLocalDateTime());
        }
        
        return cancion;
    }
}
