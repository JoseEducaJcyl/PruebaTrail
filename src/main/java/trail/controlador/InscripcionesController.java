package trail.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import trail.modelo.Carrera;
import trail.modelo.Corredor;
import trail.modelo.Inscripcion;
import trail.util.Navegador;

public class InscripcionesController {

    @FXML private Label lblCarrera;
    @FXML private ListView<Inscripcion> lstInscripciones;
    @FXML private ComboBox<Corredor> cbCorredor;
    @FXML private TextField txtDorsal;
    @FXML private TextField txtTiempo;
    @FXML private TextArea txtClasificacion;

    // Carrera seleccionada en el formulario principal
    private Carrera carrera;

    @FXML
    private void initialize() {
        // TODO: cargar el ComboBox de corredores
        // TODO: mostrar en los campos la inscripción seleccionada
    }

    // Se llama desde el formulario principal, DESPUÉS de initialize()
    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
        // TODO: mostrar el nombre de la carrera y cargar sus inscripciones
        // TODO: proponer el dorsal
    }

    // Escribe en txtDorsal el siguiente dorsal libre.
    // Llámalo al abrir el formulario, después de insertar o eliminar y al limpiar
    private void proponerDorsal() {
        // TODO
    }

    @FXML
    private void insertar() {
        // TODO
    }

    @FXML
    private void guardarTiempo() {
        // TODO
    }

    @FXML
    private void eliminar() {
        // TODO
    }

    @FXML
    private void verClasificacion() {
        // TODO
    }

    @FXML
    private void limpiar() {
        // TODO
    }

    // ---------- Navegación (ya implementada) ----------

    @FXML
    private void volver() {
        Navegador.irA("carreras.fxml", "Carreras de trail");
    }
}
