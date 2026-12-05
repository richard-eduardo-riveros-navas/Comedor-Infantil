package co.edu.udec.poo.richard.riveros.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Plato implements Registro {
    private final String nombre;
    private final List<Ingrediente> ingredientes = new ArrayList<>();

    public Plato(String nombre, Ingrediente primerIngrediente) {
        this.nombre = nombre;
        this.ingredientes.add(primerIngrediente);
    }

    public void agregarIngrediente(Ingrediente ingrediente) {
        if (!contiene(ingrediente)) {
            ingredientes.add(ingrediente);
        }
    }

    public boolean contiene(Ingrediente buscado) {
        for (Ingrediente i : ingredientes) {
            if (i.getId().equals(buscado.getId())) {
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return nombre.toLowerCase();
    }

    public String resumen() {
        String texto = nombre + " [";
        for (Ingrediente i : ingredientes) {
            texto = texto + i.getNombre() + " ";
        }
        return texto.trim() + "]";
    }
}
