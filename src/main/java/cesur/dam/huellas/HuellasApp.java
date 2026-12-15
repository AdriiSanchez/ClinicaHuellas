package cesur.dam.huellas;

import cesur.dam.huellas.common.SceneNavigator;
import javafx.application.Application;
import javafx.stage.Stage;

public class HuellasApp extends Application {

    @Override
    public void start(Stage stage) {
        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Mascotas");
        stage.show();
    }
}
