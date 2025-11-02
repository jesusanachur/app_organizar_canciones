package com.musicapp.dao;

import com.musicapp.model.Artista;
import com.musicapp.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para operaciones CRUD de artistas
 */
public class ArtistaDAO {

    /**
     * Inserta un nuevo artista
     */
    public boolean insertar(Artista artista) {
        String sql = "INSERT INTO artistas (nombre, pais, biografia) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, artista.getNombre());
            pstmt.setString(2, artista.getPais());
            pstmt.setString(3, artista.getBiografia());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        artista.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar artista: " + e.getMessage());
        }
        return false;
    }

    /**
     * Actualiza un artista existente
     */
    public boolean actualizar(Artista artista) {
        String sql = "UPDATE artistas SET nombre = ?, pais = ?, biografia = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, artista.getNombre());
            pstmt.setString(2, artista.getPais());
            pstmt.setString(3, artista.getBiografia());
            pstmt.setInt(4, artista.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar artista: " + e.getMessage());
        }
        return false;
    }

    /**
     * Elimina un artista por su ID
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM artistas WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar artista: " + e.getMessage());
        }
        return false;
    }

    /**
     * Obtiene un artista por su ID
     */
    public Artista obtenerPorId(int id) {
        String sql = "SELECT * FROM artistas WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearArtista(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener artista: " + e.getMessage());
        }
        return null;
    }

    /**
     * Obtiene todos los artistas
     */
    public List<Artista> obtenerTodos() {
        List<Artista> artistas = new ArrayList<>();
        String sql = "SELECT * FROM artistas ORDER BY nombre";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                artistas.add(mapearArtista(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener artistas: " + e.getMessage());
        }
        return artistas;
    }

    /**
     * Busca un artista por nombre exacto
     */
    public Artista buscarPorNombre(String nombre) {
        String sql = "SELECT * FROM artistas WHERE nombre = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapearArtista(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar artista: " + e.getMessage());
        }
        return null;
    }

    /**
     * Mapea un ResultSet a un objeto Artista
     */
    private Artista mapearArtista(ResultSet rs) throws SQLException {
        Artista artista = new Artista();
        artista.setId(rs.getInt("id"));
        artista.setNombre(rs.getString("nombre"));
        artista.setPais(rs.getString("pais"));
        artista.setBiografia(rs.getString("biografia"));
        
        Timestamp timestamp = rs.getTimestamp("fecha_creacion");
        if (timestamp != null) {
            artista.setFechaCreacion(timestamp.toLocalDateTime());
        }
        
        return artista;
    }
}
