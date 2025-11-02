package com.musicapp.controller;

import com.musicapp.dao.ArtistaDAO;
import com.musicapp.dao.CancionDAO;
import com.musicapp.model.Artista;
import com.musicapp.model.Cancion;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.time.Year;
import java.util.List;
import java.util.Optional;

/**
 * Controlador del diálogo de canción
 */
public class CancionDialogController {

    @FXML private TextField txtTitulo;
    @FXML private ComboBox<Artista> cmbArtista;
    @FXML private TextField txtAlbum;
    @FXML private ComboBox<String> cmbGenero;
    @FXML private Spinner<Integer> spnAnio;
    @FXML private Spinner<Integer> spnMinutos;
    @FXML private Spinner<Integer> spnSegundos;
    @FXML private Spinner<Integer> spnCalificacion;
    @FXML private TextField txtRutaArchivo;

    private Stage dialogStage;
    private Cancion cancion;
    private boolean esNueva = true;
    private ArtistaDAO artistaDAO;
    private CancionDAO cancionDAO;
    private MainController mainController;

    /**
     * Inicializa el controlador
     */
    @FXML
    public void initialize() {
        artistaDAO = new ArtistaDAO();
        cancionDAO = new CancionDAO();

        configurarSpinners();
        cargarGeneros();
        cargarArtistas();
    }

    /**
     * Configura los spinners
     */
    private void configurarSpinners() {
        int anioActual = Year.now().getValue();
        spnAnio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, anioActual, anioActual));
        spnMinutos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        spnSegundos.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        spnCalificacion.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 5, 0));
    }

    /**
     * Carga los géneros musicales
     */
    private void cargarGeneros() {
        cmbGenero.setItems(FXCollections.observableArrayList(
            "Rock", "Pop", "Jazz", "Blues", "Clásica", "Electrónica",
            "Hip Hop", "Reggae", "Country", "Metal", "Folk", "R&B",
            "Soul", "Funk", "Disco", "Punk", "Indie", "Alternativo", "Otro"
        ));
    }

    /**
     * Carga los artistas de la base de datos
     */
    private void cargarArtistas() {
        List<Artista> artistas = artistaDAO.obtenerTodos();
        cmbArtista.setItems(FXCollections.observableArrayList(artistas));
    }

    /**
     * Establece la canción a editar
     */
    public void setCancion(Cancion cancion) {
        this.cancion = cancion;
        this.esNueva = false;

        txtTitulo.setText(cancion.getTitulo());
        
        // Buscar y seleccionar el artista
        for (Artista artista : cmbArtista.getItems()) {
            if (artista.getId() == cancion.getArtistaId()) {
                cmbArtista.setValue(artista);
                break;
            }
        }
        
        txtAlbum.setText(cancion.getAlbumTitulo());
        cmbGenero.setValue(cancion.getGenero());
        spnAnio.getValueFactory().setValue(cancion.getAnio());
        
        int minutos = cancion.getDuracion() / 60;
        int segundos = cancion.getDuracion() % 60;
        spnMinutos.getValueFactory().setValue(minutos);
        spnSegundos.getValueFactory().setValue(segundos);
        
        spnCalificacion.getValueFactory().setValue(cancion.getCalificacion());
        txtRutaArchivo.setText(cancion.getRutaArchivo());
    }

    /**
     * Guarda la canción
     */
    @FXML
    public void guardar() {
        if (!validarCampos()) {
            return;
        }

        if (esNueva) {
            cancion = new Cancion();
        }

        cancion.setTitulo(txtTitulo.getText().trim());
        
        Artista artistaSeleccionado = cmbArtista.getValue();
        if (artistaSeleccionado != null) {
            cancion.setArtistaId(artistaSeleccionado.getId());
            cancion.setArtistaNombre(artistaSeleccionado.getNombre());
        }
        
        cancion.setGenero(cmbGenero.getValue());
        cancion.setAnio(spnAnio.getValue());
        
        int duracionTotal = (spnMinutos.getValue() * 60) + spnSegundos.getValue();
        cancion.setDuracion(duracionTotal);
        
        cancion.setCalificacion(spnCalificacion.getValue());
        cancion.setRutaArchivo(txtRutaArchivo.getText().trim());

        boolean exito;
        if (esNueva) {
            exito = cancionDAO.insertar(cancion);
        } else {
            exito = cancionDAO.actualizar(cancion);
        }

        if (exito) {
            mainController.cargarCanciones();
            dialogStage.close();
        } else {
            mostrarError("Error", "No se pudo guardar la canción");
        }
    }

    /**
     * Valida los campos del formulario
     */
    private boolean validarCampos() {
        if (txtTitulo.getText().trim().isEmpty()) {
            mostrarAdvertencia("Campo requerido", "El título es obligatorio");
            return false;
        }

        if (cmbArtista.getValue() == null) {
            mostrarAdvertencia("Campo requerido", "Debes seleccionar un artista");
            return false;
        }

        if (cmbGenero.getValue() == null || cmbGenero.getValue().isEmpty()) {
            mostrarAdvertencia("Campo requerido", "Debes seleccionar un género");
            return false;
        }

        return true;
    }

    /**
     * Cancela la operación
     */
    @FXML
    public void cancelar() {
        dialogStage.close();
    }

    /**
     * Agrega un nuevo artista
     */
    @FXML
    public void agregarNuevoArtista() {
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
                    cargarArtistas();
                    cmbArtista.setValue(artista);
                } else {
                    mostrarError("Error", "No se pudo agregar el artista");
                }
            }
        });
    }

    /**
     * Selecciona un archivo de audio
     */
    @FXML
    public void seleccionarArchivo() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar archivo de audio");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Archivos de Audio", "*.mp3", "*.wav", "*.flac", "*.m4a", "*.ogg"),
            new FileChooser.ExtensionFilter("Todos los archivos", "*.*")
        );

        File archivo = fileChooser.showOpenDialog(dialogStage);
        if (archivo != null) {
            txtRutaArchivo.setText(archivo.getAbsolutePath());
        }
    }

    // Setters
    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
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
}
