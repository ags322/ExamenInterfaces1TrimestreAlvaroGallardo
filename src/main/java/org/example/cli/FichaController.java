package org.example.cli;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import org.example.data.TallerData;
import org.example.main.Main;
import org.example.model.Cita;
import org.example.model.Vehiculo;
import java.io.IOException;

public class FichaController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblMatricula;
    @FXML private Label lblTipo;
    @FXML private Label lblPropietario;
    @FXML private Label lblFechaMatriculacion;
    @FXML private Label lblTelefono;

    @FXML private TableView<Cita> tablaCitas;
    @FXML private TableColumn<Cita, String> colId;
    @FXML private TableColumn<Cita, String> colFecha;
    @FXML private TableColumn<Cita, String> colMotivo;
    @FXML private TableColumn<Cita, String> colImporte;
    @FXML private DatePicker dpFechaCita;
    @FXML private TextField txtMotivoCita;
    @FXML private TextField txtImporteCita;
    @FXML private Label lblNumReparaciones;
    @FXML private Label lblCosteTotal;

    protected Vehiculo vehiculo;

    @FXML
    public void initialize() {
        vehiculo = TallerData.getVehiculoSeleccionado();
        if (vehiculo == null) return;

        lblMatricula.setText("Matrícula: " + vehiculo.getMatricula());
        lblTipo.setText("Tipo: " + vehiculo.getTipo());
        lblPropietario.setText("Propietario: " + vehiculo.getPropietario());
        lblFechaMatriculacion.setText("Fecha Matr.: " + (vehiculo.getFechaMatriculacion() != null ? vehiculo.getFechaMatriculacion() : "-"));
        lblTelefono.setText("Teléfono: " + (vehiculo.getTelefono().isEmpty() ? "-" : vehiculo.getTelefono()));

        colId.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(vehiculo.getCitas().indexOf(c.getValue()) + 1)));
        colFecha.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFecha().toString()));
        colMotivo.setCellValueFactory(c -> c.getValue().motivoProperty());
        colImporte.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.2f €", c.getValue().getImporte())));

        tablaCitas.setItems(vehiculo.getCitas());
        dpFechaCita.setValue(java.time.LocalDate.now());
        actualizarTotales();
    }

    @FXML
    private void volverListado() {
        try {
            Main.cambiarVista("/listado.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void irAAlta() {
        try {
            Main.cambiarVista("/alta.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void registrarReparacion() {
        java.time.LocalDate fecha = dpFechaCita.getValue();
        String motivo = txtMotivoCita.getText() == null ? "" : txtMotivoCita.getText().trim();
        String importeStr = txtImporteCita.getText() == null ? "" : txtImporteCita.getText().trim().replace(",", ".");

        if (fecha == null || motivo.isEmpty() || importeStr.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aviso");
            alert.setHeaderText(null);
            alert.setContentText("Rellena fecha, motivo e importe.");
            alert.showAndWait();
            txtImporteCita.clear();
            return;
        }

        try {
            double importe = Double.parseDouble(importeStr);
            if (importe < 0) throw new NumberFormatException();

            vehiculo.getCitas().add(new Cita(fecha, motivo, importe));
            txtMotivoCita.clear();
            txtImporteCita.clear();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Aviso");
            alert.setHeaderText(null);
            alert.setContentText("Introduce un importe numérico válido.");
            alert.showAndWait();
        }
    }

    private void actualizarTotales() {
        lblNumReparaciones.setText("Num reparaciones: " + vehiculo.getCitas().size());
        lblCosteTotal.setText(String.format("Coste total: %.2f €", vehiculo.getCosteTotalReparaciones()));
    }


}
