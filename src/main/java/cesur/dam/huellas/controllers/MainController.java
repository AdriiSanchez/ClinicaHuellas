package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.models.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Optional;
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
    @FXML
    private Button btnFicha;
    @FXML
    private Button btnEliminar;
    @FXML
    private Label lblTotal;
    @FXML
    private Label lblEspecies;
    @FXML
    private Label lblFacturado;
    @FXML
    private Label lblVisitas;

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

        btnFicha.setDisable(true);
        btnEliminar.setDisable(true);
        tblMascotas.getSelectionModel().selectedItemProperty().addListener((observable, oldSelection, newSelection) -> {
            btnFicha.setDisable(newSelection == null);
            btnEliminar.setDisable(newSelection == null);
        });

        tblMascotas.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && tblMascotas.getSelectionModel().getSelectedItem() != null) {
                abrirFicha(null);
            }
        });

        filtrar();
        actualizarResumen();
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

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Mascota mascota = tblMascotas.getSelectionModel().getSelectedItem();
        if (mascota == null) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Eliminar mascota");
        alert.setHeaderText("¿Seguro que quieres eliminar a " + mascota.getNombre() + "?");
        alert.setContentText("Se borrarán también sus " + mascota.getVisitas().size()
                + " visitas. Esta acción no se puede deshacer.");

        Optional<ButtonType> respuesta = alert.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            mascotas.remove(mascota);
            filtrar();
            actualizarResumen();
        }
    }

    private void actualizarResumen() {
        lblTotal.setText("Total: " + mascotas.size() + " mascotas");

        String especies = "";
        for (String especie : Mascota.ESPECIES) {
            int contador = 0;
            for (Mascota mascota : mascotas) {
                if (mascota.getEspecie().equals(especie)) {
                    contador++;
                }
            }
            especies += especie + ": " + contador + "\n";
        }
        lblEspecies.setText(especies.trim());

        int numVisitas = 0;
        double facturado = 0;
        for (Mascota mascota : mascotas) {
            numVisitas += mascota.getVisitas().size();
            facturado += mascota.getTotalFacturado();
        }
        lblFacturado.setText(String.format("%.2f €", facturado));
        lblVisitas.setText("Visitas: " + numVisitas);
    }

    @FXML
    public void abrirFicha(ActionEvent actionEvent) {
        Mascota mascota = tblMascotas.getSelectionModel().getSelectedItem();
        AppContext.getInstance().put("mascota", mascota);
        SceneNavigator.navigateToInjection("ficha-view.fxml", "Ficha de " + mascota.getNombre());
    }

    @FXML
    public void nuevaMascota(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("alta-view.fxml", "Alta de mascota");
    }
}
