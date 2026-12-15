package org.example.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Cita {
    private final ObjectProperty<LocalDate> fecha = new SimpleObjectProperty<>();
    private final StringProperty motivo = new SimpleStringProperty();
    private final DoubleProperty importe = new SimpleDoubleProperty();

    public Cita(LocalDate fecha, String motivo, double importe) {
        this.fecha.set(fecha);
        this.motivo.set(motivo);
        this.importe.set(importe);
    }

    public LocalDate getFecha() { return fecha.get(); }
    public ObjectProperty<LocalDate> fechaProperty() { return fecha; }

    public String getMotivo() { return motivo.get(); }
    public StringProperty motivoProperty() { return motivo; }

    public double getImporte() { return importe.get(); }
    public DoubleProperty importeProperty() { return importe; }
}
