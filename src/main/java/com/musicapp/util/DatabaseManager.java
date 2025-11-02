package com.musicapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Gestor de la base de datos SQLite
 */
public class DatabaseManager {
    
    private static final String DATABASE_URL = "jdbc:sqlite:musicapp.db";
    private static Connection connection;

    /**
     * Inicializa la base de datos y crea las tablas si no existen
     */
    public static void initialize() {
        try {
            connection = DriverManager.getConnection(DATABASE_URL);
            createTables();
            System.out.println("✅ Base de datos inicializada correctamente");
        } catch (SQLException e) {
            System.err.println("❌ Error al inicializar la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Crea las tablas necesarias en la base de datos
     */
    private static void createTables() throws SQLException {
        Statement stmt = connection.createStatement();
        
        // Tabla de Artistas
        String createArtistasTable = """
            CREATE TABLE IF NOT EXISTS artistas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL UNIQUE,
                pais TEXT,
                biografia TEXT,
                fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """;
        
        // Tabla de Álbumes
        String createAlbumesTable = """
            CREATE TABLE IF NOT EXISTS albumes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                artista_id INTEGER,
                anio INTEGER,
                genero TEXT,
                portada_url TEXT,
                fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (artista_id) REFERENCES artistas(id) ON DELETE CASCADE
            )
        """;
        
        // Tabla de Canciones
        String createCancionesTable = """
            CREATE TABLE IF NOT EXISTS canciones (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                artista_id INTEGER,
                album_id INTEGER,
                duracion INTEGER,
                genero TEXT,
                anio INTEGER,
                ruta_archivo TEXT,
                calificacion INTEGER DEFAULT 0,
                reproducciones INTEGER DEFAULT 0,
                fecha_agregada TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (artista_id) REFERENCES artistas(id) ON DELETE SET NULL,
                FOREIGN KEY (album_id) REFERENCES albumes(id) ON DELETE SET NULL
            )
        """;
        
        stmt.execute(createArtistasTable);
        stmt.execute(createAlbumesTable);
        stmt.execute(createCancionesTable);
        
        stmt.close();
        System.out.println("✅ Tablas creadas correctamente");
    }

    /**
     * Obtiene la conexión a la base de datos
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DATABASE_URL);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la conexión: " + e.getMessage());
        }
        return connection;
    }

    /**
     * Cierra la conexión a la base de datos
     */
    public static void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Conexión a la base de datos cerrada");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
