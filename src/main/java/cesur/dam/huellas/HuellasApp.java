package cesur.dam.huellas;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.time.LocalDate;

public class HuellasApp extends Application {

    @Override
    public void start(Stage stage) {
        AppContext.getInstance().put("mascotas", cargarDatosEjemplo());

        stage.getIcons().add(new Image(HuellasApp.class.getResourceAsStream("img/icono.png")));
        stage.setMinWidth(900);
        stage.setMinHeight(600);

        SceneNavigator.setStage(stage);
        SceneNavigator.navigateToInjection("main-view.fxml", "Mascotas");
        stage.show();
    }

    private ObservableList<Mascota> cargarDatosEjemplo() {
        ObservableList<Mascota> mascotas = FXCollections.observableArrayList();

        Mascota luna = new Mascota(1, "Luna", "Perro", LocalDate.of(2019, 3, 12), "Marta López", "612345678");
        luna.addVisita(new Visita(1, LocalDate.of(2026, 1, 10), "Vacunación", 35.0));
        luna.addVisita(new Visita(2, LocalDate.of(2026, 6, 2), "Revisión", 25.0));
        luna.addVisita(new Visita(3, LocalDate.of(2026, 11, 20), "Limpieza dental", 60.0));

        Mascota toby = new Mascota(2, "Toby", "Perro", LocalDate.of(2021, 7, 1), "Carlos Ruiz", "655112233");
        toby.addVisita(new Visita(4, LocalDate.of(2026, 10, 5), "Cirugía", 180.0));

        Mascota rocky = new Mascota(3, "Rocky", "Perro", LocalDate.of(2016, 11, 23), "Ana Gómez", "600998877");

        Mascota misi = new Mascota(4, "Misi", "Gato", LocalDate.of(2020, 5, 15), "Laura Martín", "677445566");
        misi.addVisita(new Visita(5, LocalDate.of(2026, 9, 14), "Vacunación", 40.0));
        misi.addVisita(new Visita(6, LocalDate.of(2026, 12, 1), "Revisión", 25.0));

        Mascota nala = new Mascota(5, "Nala", "Gato", LocalDate.of(2022, 2, 2), "Javier Torres", "699223344");

        Mascota copito = new Mascota(6, "Copito", "Conejo", LocalDate.of(2023, 4, 18), "Lucía Fernández", "633556677");
        copito.addVisita(new Visita(7, LocalDate.of(2026, 11, 2), "Revisión", 20.0));

        Mascota kiwi = new Mascota(7, "Kiwi", "Ave", LocalDate.of(2024, 1, 9), "Pedro Navarro", "644778899");

        mascotas.addAll(luna, toby, rocky, misi, nala, copito, kiwi);
        return mascotas;
    }
}
