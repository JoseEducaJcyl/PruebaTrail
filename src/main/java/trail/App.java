package trail;

import javafx.application.Application;
import javafx.stage.Stage;
import trail.util.Navegador;

// Clase de arranque: se puede ejecutar desde el IDE o con mvn javafx:run
public class App {

    // El main está fuera de la clase que extiende Application para que
    // la aplicación arranque también directamente desde el IDE
    public static class Ventana extends Application {
        @Override
        public void start(Stage stage) {
            Navegador.setStage(stage);
            Navegador.irA("carreras.fxml", "Carreras de trail");
            stage.show();
        }
    }

    public static void main(String[] args) {
        Application.launch(Ventana.class, args);
    }
}
