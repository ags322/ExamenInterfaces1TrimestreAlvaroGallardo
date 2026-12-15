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

    @FXML
    public void initialize() {
        colMatricula.setCellValueFactory(cell -> cell.getValue().matriculaProperty());
        colTipo.setCellValueFactory(cell -> cell.getValue().tipoProperty());
        colPropietario.setCellValueFactory(cell -> cell.getValue().propietarioProperty());

        tblListaVehiculos.setItems(TallerData.getVehiculos());
    }

    @FXML
    private void irAAlta() {
        try {
            Main.cambiarVista("/alta.fxml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
