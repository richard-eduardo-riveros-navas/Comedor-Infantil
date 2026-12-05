package co.edu.udec.poo.richard.riveros.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Asesor extends Persona {
    private final String titulacion;
    private final List<Asignacion> asignaciones = new ArrayList<>();

    public Asesor(String codigo, String nombre, String direccion, String titulacion) {
        super(codigo, nombre, direccion);
        this.titulacion = titulacion;
    }

    public void asignar(String empresa, String area, LocalDate inicio) {
        asignaciones.add(new Asignacion(empresa, area, inicio));
    }

    public long diasEnArea(String area, LocalDate hasta) {
        long total = 0;
        for (Asignacion a : asignaciones) {
            if (a.getArea().equalsIgnoreCase(area)) {
                total = total + a.dias(hasta);
            }
        }
        return total;
    }

    public String resumen() {
        String texto = datos() + " - " + titulacion;
        for (Asignacion a : asignaciones) {
            texto = texto + "\n      * " + a.texto();
        }
        return texto;
    }
}
