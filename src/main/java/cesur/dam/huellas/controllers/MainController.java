package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.models.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TableView<Mascota> tblMascotas;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;

    private ObservableList<Mascota> mascotas;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        mascotas = (ObservableList<Mascota>) AppContext.getInstance().get("mascotas");

        colNombre.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombre()));
        colEspecie.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getEspecie()));
        colDueno.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getNombreDueno()));
        tblMascotas.setPlaceholder(new Label("No hay mascotas registradas"));

        mascotas.forEach(mascota -> tblMascotas.getItems().add(mascota));
    }
}
