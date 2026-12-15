package cesur.dam.huellas.controllers;

import cesur.dam.huellas.common.AppContext;
import cesur.dam.huellas.common.SceneNavigator;
import cesur.dam.huellas.models.Mascota;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> cmbEspecie;
    @FXML
    private DatePicker dpNacimiento;
    @FXML
    private TextField txtDueno;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbEspecie.getItems().addAll(Mascota.ESPECIES);
        dpNacimiento.setEditable(false);

        txtTelefono.setTextFormatter(new TextFormatter<String>(change ->
                change.getControlNewText().matches("\\d{0,9}") ? change : null));

        lblError.managedProperty().bind(lblError.visibleProperty());
        lblError.setVisible(false);
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String especie = cmbEspecie.getValue();
        LocalDate nacimiento = dpNacimiento.getValue();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();

        marcar(txtNombre, nombre.isEmpty());
        marcar(cmbEspecie, especie == null);
        marcar(txtDueno, dueno.isEmpty());

        if (nombre.isEmpty() || especie == null || dueno.isEmpty()) {
            mostrarError("Rellena los campos obligatorios (*): nombre, especie y dueño.");
            return;
        }
        if (nacimiento != null && nacimiento.isAfter(LocalDate.now())) {
            marcar(dpNacimiento, true);
            mostrarError("La fecha de nacimiento no puede ser posterior a hoy.");
            return;
        }

        ObservableList<Mascota> mascotas = (ObservableList<Mascota>) AppContext.getInstance().get("mascotas");
        int id = 1;
        for (Mascota mascota : mascotas) {
            if (mascota.getId() >= id) {
                id = mascota.getId() + 1;
            }
        }
        mascotas.add(new Mascota(id, nombre, especie, nacimiento, dueno, telefono));

        SceneNavigator.navigateToInjection("main-view.fxml", "Mascotas");
    }

    @FXML
    public void cancelar(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main-view.fxml", "Mascotas");
    }

    private void marcar(Control control, boolean error) {
        control.getStyleClass().remove("campo-error");
        if (error) {
            control.getStyleClass().add("campo-error");
        }
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
    }
}
