package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.models.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cmbEspecie;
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
        tblMascotas.setPlaceholder(new Label("No hay mascotas que coincidan con la búsqueda"));

        cmbEspecie.getItems().add("Todas");
        cmbEspecie.getItems().addAll(Mascota.ESPECIES);
        cmbEspecie.getSelectionModel().selectFirst();

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> filtrar());
        cmbEspecie.valueProperty().addListener((observable, oldValue, newValue) -> filtrar());

        filtrar();
    }

    private void filtrar() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        String especie = cmbEspecie.getValue();

        tblMascotas.getItems().clear();
        for (Mascota mascota : mascotas) {
            boolean coincideNombre = mascota.getNombre().toLowerCase().contains(texto);
            boolean coincideEspecie = especie.equals("Todas") || mascota.getEspecie().equals(especie);
            if (coincideNombre && coincideEspecie) {
                tblMascotas.getItems().add(mascota);
            }
        }
    }

    @FXML
    public void limpiarFiltros(ActionEvent actionEvent) {
        txtBuscar.clear();
        cmbEspecie.getSelectionModel().selectFirst();
    }
}
