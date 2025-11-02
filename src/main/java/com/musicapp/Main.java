package com.musicapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.musicapp.util.DatabaseManager;

/**
 * Clase principal de la aplicación de organización de canciones
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Inicializar la base de datos
            DatabaseManager.initialize();
            
            // Cargar la interfaz principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
            Parent root = loader.load();
            
            // Configurar la escena
            Scene scene = new Scene(root, 1000, 700);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            // Configurar el stage
            primaryStage.setTitle("🎵 Organización de Canciones");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            primaryStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        // Cerrar la conexión a la base de datos al cerrar la aplicación
        DatabaseManager.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
