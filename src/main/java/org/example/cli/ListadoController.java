package org.example.di;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import org.example.data.TallerData;
import org.example.main.Main;
import org.example.model.Vehiculo;
import java.io.IOException;

public class ListadoController {

    @FXML private ImageView imgLogo;
    @FXML private Label lblTitulo;
    @FXML private TableView<Vehiculo> tblListaVehiculos;
    @FXML private TableColumn<Vehiculo, String> colMatricula;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TextField txtBuscarMatricula;
    @FXML private Button btnLupa;
    @FXML private ComboBox<String> cbxFiltrar;
    private javafx.collections.transformation.FilteredList<Vehiculo> vehiculosFiltrados;

    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(cell -> cell.getValue().matriculaProperty());
        colTipo.setCellValueFactory(cell -> cell.getValue().tipoProperty());
        colPropietario.setCellValueFactory(cell -> cell.getValue().propietarioProperty());

        cbxFiltrar.getItems().addAll("Todos", "Coche", "Moto", "Furgoneta");
        cbxFiltrar.setValue("Todos");

        vehiculosFiltrados = new javafx.collections.transformation.FilteredList<>(TallerData.getVehiculos(), v -> true);
        tblListaVehiculos.setItems(vehiculosFiltrados);

        txtBuscarMatricula.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cbxFiltrar.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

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
    private void toggleBuscador() {
        boolean visible = !txtBuscarMatricula.isVisible();
        txtBuscarMatricula.setVisible(visible);
        txtBuscarMatricula.setManaged(visible);
        if (visible) {
            txtBuscarMatricula.requestFocus();
        } else {
            txtBuscarMatricula.clear();
        }
    }

    private void aplicarFiltros() {
        String texto = txtBuscarMatricula.getText() == null ? "" : txtBuscarMatricula.getText().trim().toLowerCase();
        String tipo = cbxFiltrar.getValue();

        vehiculosFiltrados.setPredicate(v -> {
            boolean coincideMatricula = v.getMatricula().toLowerCase().contains(texto);
            boolean coincideTipo = tipo == null || tipo.equals("Todos") || v.getTipo().equalsIgnoreCase(tipo);
            return coincideMatricula && coincideTipo;
        });
    }

}
