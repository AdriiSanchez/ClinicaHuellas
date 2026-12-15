package cesur.dam.huellas.common;

import cesur.dam.huellas.HuellasApp;
import cesur.dam.huellas.controllers.AltaController;
import cesur.dam.huellas.controllers.FichaController;
import cesur.dam.huellas.controllers.MainController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(HuellasApp.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main-view.fxml":  return new MainController();
                case "alta-view.fxml":  return new AltaController();
                case "ficha-view.fxml": return new FichaController();
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Clínica Huellas - " + title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
