package com.musicapp.controller;

import com.musicapp.dao.ArtistaDAO;
import com.musicapp.dao.CancionDAO;
import com.musicapp.model.Artista;
import com.musicapp.model.Cancion;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.List;
import java.util.Optional;

/**
 * Controlador principal de la aplicación
 */
public class MainController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Cancion> tablaCanciones;
    @FXML private TableColumn<Cancion, String> colTitulo;
    @FXML private TableColumn<Cancion, String> colArtista;
    @FXML private TableColumn<Cancion, String> colAlbum;
    @FXML private TableColumn<Cancion, String> colGenero;
    @FXML private TableColumn<Cancion, Integer> colAnio;
    @FXML private TableColumn<Cancion, String> colDuracion;
    @FXML private TableColumn<Cancion, Integer> colCalificacion;
    @FXML private Label lblTotalCanciones;
    @FXML private Label lblArtistaSeleccionado;
    @FXML private Label lblEstado;

    private CancionDAO cancionDAO;
    private ArtistaDAO artistaDAO;
    private ObservableList<Cancion> listaCanciones;

    /**
     * Inicializa el controlador
     */
    @FXML
    public void initialize() {
        cancionDAO = new CancionDAO();
        artistaDAO = new ArtistaDAO();
        listaCanciones = FXCollections.observableArrayList();

        configurarTabla();
        cargarCanciones();
        
        // Listener para búsqueda en tiempo real
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.isEmpty()) {
                cargarCanciones();
            }
        });
    }

    /**
     * Configura las columnas de la tabla
     */
    private void configurarTabla() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colArtista.setCellValueFactory(new PropertyValueFactory<>("artistaNombre"));
        colAlbum.setCellValueFactory(new PropertyValueFactory<>("albumTitulo"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colAnio.setCellValueFactory(new PropertyValueFactory<>("anio"));
        colDuracion.setCellValueFactory(new PropertyValueFactory<>("duracionFormateada"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        tablaCanciones.setItems(listaCanciones);
        
        // Estilo para filas
        tablaCanciones.setRowFactory(tv -> {
            TableRow<Cancion> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    editarCancion();
                }
            });
            return row;
        });
    }

    /**
     * Carga todas las canciones de la base de datos
     */
    @FXML
    public void cargarCanciones() {
        List<Cancion> canciones = cancionDAO.obtenerTodas();
        listaCanciones.clear();
        listaCanciones.addAll(canciones);
        actualizarEstadisticas();
        lblEstado.setText("✅ " + canciones.size() + " canciones cargadas");
    }

    /**
     * Busca canciones según el término ingresado
     */
    @FXML
    public void buscarCanciones() {
        String termino = txtBuscar.getText().trim();
        if (termino.isEmpty()) {
            cargarCanciones();
            return;
        }

        List<Cancion> resultados = cancionDAO.buscar(termino);
        listaCanciones.clear();
        listaCanciones.addAll(resultados);
        actualizarEstadisticas();
        lblEstado.setText("🔍 " + resultados.size() + " resultados encontrados");
    }

    /**
     * Limpia la búsqueda y recarga todas las canciones
     */
    @FXML
    public void limpiarBusqueda() {
        txtBuscar.clear();
        cargarCanciones();
    }

    /**
     * Muestra el diálogo para agregar una nueva canción
     */
    @FXML
    public void mostrarDialogoNuevaCancion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CancionDialog.fxml"));
            Parent root = loader.load();
            
            CancionDialogController controller = loader.getController();
            
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Nueva Canción");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(tablaCanciones.getScene().getWindow());
            dialogStage.setScene(new Scene(root));
            
            controller.setDialogStage(dialogStage);
            controller.setMainController(this);
            
            dialogStage.showAndWait();
            
        } catch (Exception e) {
            mostrarError("Error al abrir el diálogo", e.getMessage());
        }
    }

    /**
     * Muestra el diálogo para agregar un nuevo artista
     */
    @FXML
    public void mostrarDialogoNuevoArtista() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Nuevo Artista");
        dialog.setHeaderText("Agregar un nuevo artista");
        dialog.setContentText("Nombre del artista:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(nombre -> {
            if (!nombre.trim().isEmpty()) {
                Artista artista = new Artista();
                artista.setNombre(nombre.trim());
                
                if (artistaDAO.insertar(artista)) {
                    lblEstado.setText("✅ Artista agregado: " + nombre);
                    mostrarInformacion("Éxito", "Artista agregado correctamente");
                } else {
                    mostrarError("Error", "No se pudo agregar el artista");
                }
            }
        });
    }

    /**
     * Edita la canción seleccionada
     */
    @FXML
    public void editarCancion() {
        Cancion seleccionada = tablaCanciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAdvertencia("Selección requerida", "Por favor selecciona una canción para editar");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CancionDialog.fxml"));
            Parent root = loader.load();
            
            CancionDialogController controller = loader.getController();
            controller.setCancion(seleccionada);
            
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Editar Canción");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(tablaCanciones.getScene().getWindow());
            dialogStage.setScene(new Scene(root));
            
            controller.setDialogStage(dialogStage);
            controller.setMainController(this);
            
            dialogStage.showAndWait();
            
        } catch (Exception e) {
            mostrarError("Error al abrir el diálogo", e.getMessage());
        }
    }

    /**
     * Elimina la canción seleccionada
     */
    @FXML
    public void eliminarCancion() {
        Cancion seleccionada = tablaCanciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAdvertencia("Selección requerida", "Por favor selecciona una canción para eliminar");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar esta canción?");
        confirmacion.setContentText(seleccionada.getTitulo() + " - " + seleccionada.getArtistaNombre());

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            if (cancionDAO.eliminar(seleccionada.getId())) {
                listaCanciones.remove(seleccionada);
                actualizarEstadisticas();
                lblEstado.setText("✅ Canción eliminada");
            } else {
                mostrarError("Error", "No se pudo eliminar la canción");
            }
        }
    }

    /**
     * Actualiza las estadísticas mostradas
     */
    private void actualizarEstadisticas() {
        lblTotalCanciones.setText("Total: " + listaCanciones.size() + " canciones");
    }

    // Métodos auxiliares para mostrar diálogos
    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarAdvertencia(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInformacion(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
