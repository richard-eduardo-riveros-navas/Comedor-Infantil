package co.edu.udec.poo.richard.riveros.domain.model;

import java.util.ArrayList;
import java.util.List;

public class PersonaAutorizada extends Persona {
    private final List<String> telefonos = new ArrayList<>();
    private final String relacion;

    public PersonaAutorizada(String dni, String nombre, String direccion, String telefono, String relacion) {
        super(dni, nombre, direccion);
        this.telefonos.add(telefono);
        this.relacion = relacion;
    }

    public void agregarTelefono(String telefono) {
        telefonos.add(telefono);
    }

    public String resumen() {
        return datos() + " - " + relacion + " - Tel: " + telefonos;
    }
}
