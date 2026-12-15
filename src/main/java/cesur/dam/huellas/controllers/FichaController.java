package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private Label lblTotal;
    @FXML
    private TableView<Visita> tblVisitas;
    @FXML
    private TableColumn<Visita, String> colFecha;
    @FXML
    private TableColumn<Visita, String> colMotivo;
    @FXML
    private TableColumn<Visita, String> colImporte;

    private Mascota mascota;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        colFecha.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getFecha().format(FORMATO)));
        colMotivo.setCellValueFactory(row -> new SimpleStringProperty(row.getValue().getMotivo()));
        colImporte.setCellValueFactory(row -> new SimpleStringProperty(String.format("%.2f €", row.getValue().getImporte())));
        tblVisitas.setPlaceholder(new Label("Esta mascota todavía no tiene visitas"));

        mostrarDatos();
    }

    private void mostrarDatos() {
        lblNombre.setText(mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblNacimiento.setText(mascota.getFechaNacimiento() == null ? "Sin indicar" : mascota.getFechaNacimiento().format(FORMATO));
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno().isEmpty() ? "Sin indicar" : mascota.getTelefonoDueno());
        lblUltimaVisita.setText(mascota.getUltimaVisita() == null ? "Sin visitas" : mascota.getUltimaVisita().format(FORMATO));

        tblVisitas.getItems().setAll(mascota.getVisitas());
        lblTotal.setText(String.format("%.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Mascotas");
    }
}
