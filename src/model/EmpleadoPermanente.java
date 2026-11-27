package model;

public class EmpleadoPermanente extends Empleado {

    private final int antiguedad;

    public EmpleadoPermanente(String nombre, String apellido, String cedula,
                              int hijos, int antiguedad) {
        super(nombre, apellido, cedula, hijos);
        this.antiguedad = antiguedad;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    @Override
    public double calcularSueldo() {
        return 20_000.0 + (getHijos() * 1_000.0) + (antiguedad * 1_000.0);
    }

    @Override
    public String getTipo() {
        return "Permanente";
    }

    @Override
    public String getDetalle() {
        return "Antigüedad: " + antiguedad + " años";
    }
}