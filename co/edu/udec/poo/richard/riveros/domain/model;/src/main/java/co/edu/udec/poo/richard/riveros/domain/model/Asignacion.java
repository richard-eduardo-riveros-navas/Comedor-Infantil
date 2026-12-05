package co.edu.udec.poo.richard.riveros.domain.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Asignacion {
    private final String empresa;
    private final String area;
    private final LocalDate inicio;

    Asignacion(String empresa, String area, LocalDate inicio) {
        this.empresa = empresa;
        this.area = area;
        this.inicio = inicio;
    }

    public String getArea() {
        return area;
    }

    public long dias(LocalDate hasta) {
        return ChronoUnit.DAYS.between(inicio, hasta);
    }

    public String texto() {
        return empresa + " / " + area + " desde " + inicio;
    }
}
