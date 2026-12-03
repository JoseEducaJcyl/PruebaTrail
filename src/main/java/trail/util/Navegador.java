package trail.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.UncheckedIOException;

public class Navegador {

    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    // Cambia de formulario y devuelve su controlador para poder pasarle datos
    public static <T> T irA(String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(Navegador.class.getResource("/trail/vista/" + fxml));
            Parent raiz = loader.load();
            stage.setScene(new Scene(raiz));
            stage.setTitle(titulo);
            return loader.getController();
        } catch (IOException e) {
            throw new UncheckedIOException("No se puede cargar " + fxml, e);
        }
    }

    public static void aviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
