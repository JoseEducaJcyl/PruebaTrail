package trail.controlador;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import trail.modelo.Carrera;
import trail.modelo.Patrocinador;
import trail.modelo.Patrocinio;
import trail.util.Navegador;

public class PatrociniosController {

    @FXML private Label lblCarrera;
    @FXML private ListView<Patrocinio> lstPatrocinios;
    @FXML private ComboBox<Patrocinador> cbPatrocinador;
    @FXML private ComboBox<String> cbTipo;      // sus valores ya están en el FXML
    @FXML private TextField txtImporte;
    @FXML private Label lblTotal;

    // Carrera seleccionada en el formulario principal
    private Carrera carrera;

    @FXML
    private void initialize() {
        // TODO: cargar el ComboBox de patrocinadores
        // TODO: mostrar en los campos el patrocinio seleccionado
    }

    // Se llama desde el formulario principal, DESPUÉS de initialize()
    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
        // TODO: mostrar el nombre de la carrera, y cargar sus patrocinios
    }

    @FXML
    private void insertar() {
        // TODO
    }

    @FXML
    private void modificarImporte() {
        // TODO
    }

    @FXML
    private void calcularTotal() {
        // TODO
    }

    @FXML
    private void eliminar() {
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
