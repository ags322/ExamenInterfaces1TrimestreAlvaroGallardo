package org.example.cli;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import org.example.data.TallerData;
import org.example.main.Main;
import org.example.model.Vehiculo;
import java.io.IOException;

public class AltaController {

    @FXML private ImageView imgLogo;
    @FXML private TextField txtMatricula;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private DatePicker dpFechaMatriculacion;
    @FXML private TextField txtPropietario;
    @FXML private TextField txtTelefono;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Turismo", "Moto", "Furgoneta");
        txtTelefono.setTextFormatter(new TextFormatter<>(change ->
                change.getControlNewText().matches("\\d*") ? change : null
        ));
    }

    @FXML
    private void guardarVehiculo() {
        String matricula = txtMatricula.getText() == null ? "" : txtMatricula.getText().trim().toUpperCase();
        String tipo = cmbTipo.getValue();
        String propietario = txtPropietario.getText() == null ? "" : txtPropietario.getText().trim();
        String telefono = txtTelefono.getText() == null ? "" : txtTelefono.getText().trim();

        if (matricula.isEmpty() || tipo == null || propietario.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Campos obligatorios");
            alert.setHeaderText(null);
            alert.setContentText("Matrícula, Tipo y Propietario son obligatorios.");
            alert.showAndWait();
            return;
        }

        TallerData.getVehiculos().add(new Vehiculo(matricula, tipo, dpFechaMatriculacion.getValue(), propietario, telefono));
        volverListado();
    }

    @FXML
    private void volverListado() {
        try {
            Main.cambiarVista("/listado.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
