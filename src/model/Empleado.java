package model;

public abstract class Empleado {

    private final String nombre;
    private final String apellido;
    private final String cedula;
    private final int hijos;

    protected Empleado(String nombre, String apellido, String cedula, int hijos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.hijos = hijos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public int getHijos() {
        return hijos;
    }

    public abstract double calcularSueldo();

    public abstract String getTipo();

    public abstract String getDetalle();
}