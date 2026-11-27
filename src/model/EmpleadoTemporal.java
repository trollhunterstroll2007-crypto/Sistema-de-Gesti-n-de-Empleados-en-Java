package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EmpleadoTemporal extends Empleado {

    private final LocalDate fechaIngreso;
    private final LocalDate fechaFin;

    public EmpleadoTemporal(String nombre, String apellido, String cedula,
                            int hijos, LocalDate fechaIngreso, LocalDate fechaFin) {
        super(nombre, apellido, cedula, hijos);
        this.fechaIngreso = fechaIngreso;
        this.fechaFin = fechaFin;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    @Override
    public double calcularSueldo() {
        return 18000.0 + (getHijos() * 1000.0);
    }

    @Override
    public String getTipo() {
        return "Temporal";
    }

    @Override
    public String getDetalle() {
        // Formateo directo para mostrarlo en la tabla
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return formato.format(fechaIngreso) + " al " + formato.format(fechaFin);
    }
}