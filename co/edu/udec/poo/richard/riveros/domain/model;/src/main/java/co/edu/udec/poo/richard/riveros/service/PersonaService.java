package co.edu.udec.poo.richard.riveros.service;

import co.edu.udec.poo.richard.riveros.domain.model.Asesor;
import co.edu.udec.poo.richard.riveros.domain.model.Pagador;
import co.edu.udec.poo.richard.riveros.domain.model.PersonaAutorizada;
import co.edu.udec.poo.richard.riveros.repository.Repositorio;
import java.time.LocalDate;
import java.util.List;

public class PersonaService {
    private final Repositorio<Pagador> pagadores;
    private final Repositorio<PersonaAutorizada> autorizadas;
    private final Repositorio<Asesor> asesores;

    public PersonaService(Repositorio<Pagador> pagadores, Repositorio<PersonaAutorizada> autorizadas,
                          Repositorio<Asesor> asesores) {
        this.pagadores = pagadores;
        this.autorizadas = autorizadas;
        this.asesores = asesores;
    }

    public void registrarPagador(String dni, String nombre, String direccion, String telefono, String cuenta) {
        pagadores.guardar(new Pagador(dni, nombre, direccion, telefono, cuenta));
    }

    public void cambiarCuenta(String dni, String nuevaCuenta, LocalDate fecha) {
        pagadores.buscar(dni).cambiarCuenta(nuevaCuenta, fecha);
    }

    public void registrarAutorizada(String dni, String nombre, String direccion, String telefono, String relacion) {
        autorizadas.guardar(new PersonaAutorizada(dni, nombre, direccion, telefono, relacion));
    }

    public void registrarAsesor(String codigo, String nombre, String direccion, String titulacion) {
        asesores.guardar(new Asesor(codigo, nombre, direccion, titulacion));
    }

    public void asignarAsesor(String codigo, String empresa, String area, LocalDate inicio) {
        asesores.buscar(codigo).asignar(empresa, area, inicio);
    }

    public long diasEnArea(String codigo, String area) {
        return asesores.buscar(codigo).diasEnArea(area, LocalDate.now());
    }

    public List<Pagador> listarPagadores() {
        return pagadores.listar();
    }

    public List<PersonaAutorizada> listarAutorizadas() {
        return autorizadas.listar();
    }

    public List<Asesor> listarAsesores() {
        return asesores.listar();
    }
}
