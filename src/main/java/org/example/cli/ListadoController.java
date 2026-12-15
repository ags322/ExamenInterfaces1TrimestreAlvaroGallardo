package org.example.cli;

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
    @FXML private TableColumn<Vehiculo, Void> colEliminar;
    @FXML private Label lblTiposTotales;
    @FXML private Label lblTotalFacturado;
    @FXML private TableColumn<Vehiculo, Void> colDetalle;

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
        configurarColumnaEliminar();
        actualizarResumen();
        TallerData.getVehiculos().addListener((javafx.collections.ListChangeListener<Vehiculo>) c -> actualizarResumen());
        configurarColumnaDetalle();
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

    private void configurarColumnaEliminar() {
        colEliminar.setCellFactory(param -> new TableCell<>() {
            private final Button btnEliminar = new Button("✖");
            {
                btnEliminar.getStyleClass().add("btn-destacado");
                btnEliminar.setStyle("-fx-padding: 4 10;");
                btnEliminar.setOnAction(e -> confirmarYEliminar(getTableView().getItems().get(getIndex())));
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnEliminar);
            }
        });
    }

    private void confirmarYEliminar(Vehiculo v) {
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmación");
        confirmacion.setHeaderText("¿Seguro?");
        confirmacion.setContentText("¿Deseas eliminar el vehículo " + v.getMatricula() + "?");

        ButtonType btnSi = new ButtonType("✔ Sí");
        ButtonType btnNo = new ButtonType("✖ No", ButtonBar.ButtonData.CANCEL_CLOSE);
        confirmacion.getButtonTypes().setAll(btnSi, btnNo);

        java.util.Optional<ButtonType> res = confirmacion.showAndWait();
        if (res.isPresent() && res.get() == btnSi) {
            TallerData.getVehiculos().remove(v);
        }
    }

    private void actualizarResumen() {
        long coches = TallerData.getVehiculos().stream().filter(v -> v.getTipo().equalsIgnoreCase("Coche")).count();
        long motos = TallerData.getVehiculos().stream().filter(v -> v.getTipo().equalsIgnoreCase("Moto")).count();
        long furgos = TallerData.getVehiculos().stream().filter(v -> v.getTipo().equalsIgnoreCase("Furgoneta")).count();

        lblTiposTotales.setText("Tipos totales de coches: Coche (" + coches + "), Moto (" + motos + "), Furgoneta (" + furgos + ")");
        lblTotalFacturado.setText(String.format("Total Facturado: %.2f €", TallerData.getTotalFacturadoTaller()));
    }

    private void configurarColumnaDetalle() {
        colDetalle.setCellFactory(param -> new TableCell<>() {
            private final Button btnVerDetalle = new Button("👁");
            {
                btnVerDetalle.getStyleClass().add("btn-primario");
                btnVerDetalle.setStyle("-fx-padding: 4 10;");
                btnVerDetalle.setOnAction(e -> abrirFicha(getTableView().getItems().get(getIndex())));
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnVerDetalle);
            }
        });
    }

    private void abrirFicha(Vehiculo v) {
        TallerData.setVehiculoSeleccionado(v);
        try {
            Main.cambiarVista("/ficha.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
