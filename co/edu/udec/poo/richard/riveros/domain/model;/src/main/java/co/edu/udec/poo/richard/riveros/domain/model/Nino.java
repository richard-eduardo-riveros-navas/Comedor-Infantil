package co.edu.udec.poo.richard.riveros.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Nino implements Registro {
    private final String matricula;
    private final String nombre;
    private final LocalDate fechaNacimiento;
    private final LocalDate fechaIngreso;
    private LocalDate fechaBaja;
    private final Pagador pagador;
    private final List<PersonaAutorizada> autorizadas = new ArrayList<>();
    private final List<Ingrediente> prohibidos = new ArrayList<>();

    public Nino(String matricula, String nombre, LocalDate fechaNacimiento, LocalDate fechaIngreso, Pagador pagador) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaIngreso = fechaIngreso;
        this.pagador = pagador;
    }

    public void darDeBaja(LocalDate fecha) {
        if (fechaBaja != null) {
            throw new IllegalStateException("El nino ya estaba dado de baja.");
        }
        fechaBaja = fecha;
    }

    public boolean estaInscritoEn(LocalDate fecha) {
        if (fecha.isBefore(fechaIngreso)) {
            return false;
        }
        return fechaBaja == null || !fecha.isAfter(fechaBaja);
    }

    public void agregarAutorizada(PersonaAutorizada persona) {
        autorizadas.add(persona);
    }

    public boolean puedeSerRecogidoPor(String dni) {
        for (PersonaAutorizada p : autorizadas) {
            if (p.getId().equals(dni)) {
                return true;
            }
        }
        return false;
    }

    public void agregarProhibido(Ingrediente ingrediente) {
        prohibidos.add(ingrediente);
    }

    public boolean puedeComer(Menu menu) {
        for (Plato plato : menu.getPlatos()) {
            for (Ingrediente prohibido : prohibidos) {
                if (plato.contiene(prohibido)) {
                    return false;
                }
            }
        }
        return true;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return matricula;
    }

    public String resumen() {
        String estado = "ACTIVO";
        if (fechaBaja != null) {
            estado = "BAJA " + fechaBaja;
        }
        return matricula + " - " + nombre + " - Nacio " + fechaNacimiento + " - Ingreso " + fechaIngreso
                + " - " + estado + " - Pagador: " + pagador.getNombre()
                + " - Autorizadas: " + autorizadas.size() + " - Alergias: " + prohibidos.size();
    }
}
