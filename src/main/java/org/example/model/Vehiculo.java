package org.example.model;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class Vehiculo {
    private final StringProperty matricula = new SimpleStringProperty();
    private final StringProperty tipo = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> fechaMatriculacion = new SimpleObjectProperty<>();
    private final StringProperty propietario = new SimpleStringProperty();
    private final StringProperty telefono = new SimpleStringProperty();
    private final ObservableList<Cita> citas = FXCollections.observableArrayList();

    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion, String propietario, String telefono) {
        this.matricula.set(matricula);
        this.tipo.set(tipo);
        this.fechaMatriculacion.set(fechaMatriculacion);
        this.propietario.set(propietario);
        this.telefono.set(telefono);
    }

    public String getMatricula() { return matricula.get(); }
    public StringProperty matriculaProperty() { return matricula; }

    public String getTipo() { return tipo.get(); }
    public StringProperty tipoProperty() { return tipo; }

    public LocalDate getFechaMatriculacion() { return fechaMatriculacion.get(); }
    public ObjectProperty<LocalDate> fechaMatriculacionProperty() { return fechaMatriculacion; }

    public String getPropietario() { return propietario.get(); }
    public StringProperty propietarioProperty() { return propietario; }

    public String getTelefono() { return telefono.get(); }
    public StringProperty telefonoProperty() { return telefono; }

    public ObservableList<Cita> getCitas() { return citas; }

    public double getCosteTotalReparaciones() {
        return citas.stream().mapToDouble(Cita::getImporte).sum();
    }
}
