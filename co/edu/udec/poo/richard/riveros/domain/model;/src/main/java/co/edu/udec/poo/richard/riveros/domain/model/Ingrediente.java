package co.edu.udec.poo.richard.riveros.domain.model;

public class Ingrediente implements Registro {
    private final String nombre;

    public Ingrediente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return nombre.toLowerCase();
    }

    public String resumen() {
        return nombre;
    }
}
