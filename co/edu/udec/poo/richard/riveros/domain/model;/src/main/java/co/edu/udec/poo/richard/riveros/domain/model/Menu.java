package co.edu.udec.poo.richard.riveros.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Menu implements Registro {
    private final String numero;
    private final List<Plato> platos = new ArrayList<>();

    public Menu(String numero, Plato primerPlato) {
        this.numero = numero;
        this.platos.add(primerPlato);
    }

    public void agregarPlato(Plato plato) {
        platos.add(plato);
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public String getId() {
        return numero;
    }

    public String resumen() {
        String texto = "Menu " + numero;
        for (Plato p : platos) {
            texto = texto + "\n      - " + p.resumen();
        }
        return texto;
    }
}
