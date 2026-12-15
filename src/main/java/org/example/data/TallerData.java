package org.example.data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.model.Cita;
import org.example.model.Vehiculo;
import java.time.LocalDate;

public class TallerData {
    private static final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();
    private static Vehiculo vehiculoSeleccionado;

    static {
        Vehiculo v1 = new Vehiculo("1234ABC", "Coche", LocalDate.of(2019, 5, 12), "Carlos Pérez", "611223344");
        v1.getCitas().add(new Cita(LocalDate.of(2026, 1, 15), "Cambio de aceite y filtros", 120.50));
        v1.getCitas().add(new Cita(LocalDate.of(2026, 3, 10), "Revisión frenos delanteros", 210.00));

        Vehiculo v2 = new Vehiculo("5678DEF", "Moto", LocalDate.of(2021, 8, 20), "Lucía Gómez", "622334455");
        v2.getCitas().add(new Cita(LocalDate.of(2026, 2, 5), "Cambio kit de arrastre", 185.00));

        Vehiculo v3 = new Vehiculo("9012GHI", "Furgoneta", LocalDate.of(2018, 11, 3), "Repartos Sur SL", "633445566");
        vehiculos.addAll(v1, v2, v3);
    }

    public static ObservableList<Vehiculo> getVehiculos() { return vehiculos; }
    public static Vehiculo getVehiculoSeleccionado() { return vehiculoSeleccionado; }
    public static void setVehiculoSeleccionado(Vehiculo v) { vehiculoSeleccionado = v; }

    public static double getTotalFacturadoTaller() {
        return vehiculos.stream().mapToDouble(Vehiculo::getCosteTotalReparaciones).sum();
    }
}
