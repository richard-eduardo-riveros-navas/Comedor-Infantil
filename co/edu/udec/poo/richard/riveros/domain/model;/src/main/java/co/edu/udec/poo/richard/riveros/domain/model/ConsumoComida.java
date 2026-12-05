package co.edu.udec.poo.richard.riveros.domain.model;

import java.time.LocalDate;

public class ConsumoComida implements Registro {
    private final Nino nino;
    private final Menu menu;
    private final LocalDate fecha;

    public ConsumoComida(Nino nino, Menu menu, LocalDate fecha) {
        if (!nino.estaInscritoEn(fecha)) {
            throw new IllegalStateException("El nino no estaba inscrito en esa fecha.");
        }
        if (!nino.puedeComer(menu)) {
            throw new IllegalStateException("ALERGIA: el menu tiene ingredientes prohibidos para " + nino.getNombre() + ".");
        }
        this.nino = nino;
        this.menu = menu;
        this.fecha = fecha;
    }

    public String getMatriculaNino() {
        return nino.getId();
    }

    public String getId() {
        return nino.getId() + "|" + fecha;
    }

    public String resumen() {
        return fecha + " - " + nino.getNombre() + " comio el menu " + menu.getId();
    }
}
