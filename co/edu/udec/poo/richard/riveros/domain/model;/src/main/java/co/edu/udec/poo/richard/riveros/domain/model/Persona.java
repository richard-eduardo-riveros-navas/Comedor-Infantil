package co.edu.udec.poo.richard.riveros.domain.model;

public abstract class Persona implements Registro {
    private final String dni;
    private final String nombre;
    private final String direccion;

    protected Persona(String dni, String nombre, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getId() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    protected String datos() {
        return nombre + " (" + dni + "), " + direccion;
    }
}
