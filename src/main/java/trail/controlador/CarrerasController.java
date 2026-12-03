package trail.controlador;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.hibernate.Session;
import trail.dao.CarrerasDAO;
import trail.dao.ICarrerasDAO;
import trail.modelo.Carrera;
import trail.modelo.Organizador;
import trail.util.HibernateUtil;
import trail.util.Navegador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CarrerasController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtDistancia;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Organizador> cbOrganizador;

    @FXML private TableView<Carrera> tblCarreras;
    @FXML private TableColumn<Carrera, Integer> colId;
    @FXML private TableColumn<Carrera, String> colNombre;
    @FXML private TableColumn<Carrera, Integer> colDistancia;
    @FXML private TableColumn<Carrera, LocalDate> colFecha;
    @FXML private TableColumn<Carrera, String> colOrganizador;

    @FXML
    private void initialize() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            ICarrerasDAO carrerasDAO = new CarrerasDAO(session);
            colId.setCellValueFactory(cellDsta -> new javafx.beans.property.SimpleIntegerProperty(cellDsta.getValue().getId()).asObject());
            colNombre.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNombre()));
            colDistancia.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getDistanciaKm()).asObject());
            colFecha.setCellValueFactory(cellData->
                    new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getFecha())
            );
            colOrganizador.setCellValueFactory(cellData -> {
                Organizador organizador = cellData.getValue().getOrganizador();
                return new SimpleStringProperty(organizador.getNombre());
            });
            tblCarreras.setItems(FXCollections.observableArrayList(carrerasDAO.listarCarreras()));
        }catch (Exception e) {
            e.printStackTrace();
        }

        txtNombre.setText(tblCarreras.selectionModelProperty().toString());
        // TODO: configurar las columnas, cargar la tabla y el ComboBox
        // TODO: mostrar en los campos la carrera seleccionada
    }

    @FXML
    private void insertar() {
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
    private void abrirInscripciones() {
        Carrera carrera = carreraSeleccionada();
        if (carrera == null) return;

        InscripcionesController destino =
                Navegador.irA("inscripciones.fxml", "Inscripciones de la carrera");
        destino.setCarrera(carrera);
    }

    @FXML
    private void abrirPatrocinios() {
        Carrera carrera = carreraSeleccionada();
        if (carrera == null) return;

        PatrociniosController destino =
                Navegador.irA("patrocinios.fxml", "Patrocinios de la carrera");
        destino.setCarrera(carrera);
    }

    private Carrera carreraSeleccionada() {
        Carrera carrera = tblCarreras.getSelectionModel().getSelectedItem();
        if (carrera == null) {
            Navegador.aviso("Selecciona una carrera en la tabla.");
        }
        return carrera;
    }
}
