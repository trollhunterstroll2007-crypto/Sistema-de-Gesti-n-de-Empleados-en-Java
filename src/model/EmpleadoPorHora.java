package model;

public class EmpleadoPorHora extends Empleado {

    private final double horasTrabajadas;

    public EmpleadoPorHora(String nombre, String apellido, String cedula,
                           int hijos, double horasTrabajadas) {
        super(nombre, apellido, cedula, hijos);
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return horasTrabajadas * 100.0;
    }

    @Override
    public String getTipo() {
        return "Por Hora";
    }

    @Override
    public String getDetalle() {
        return String.format("Horas: %.2f", horasTrabajadas);
    }
}