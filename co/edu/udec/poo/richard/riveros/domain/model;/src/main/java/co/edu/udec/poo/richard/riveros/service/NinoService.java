package co.edu.udec.poo.richard.riveros.service;

import co.edu.udec.poo.richard.riveros.domain.model.Ingrediente;
import co.edu.udec.poo.richard.riveros.domain.model.Nino;
import co.edu.udec.poo.richard.riveros.domain.model.Pagador;
import co.edu.udec.poo.richard.riveros.domain.model.PersonaAutorizada;
import co.edu.udec.poo.richard.riveros.repository.Repositorio;
import java.time.LocalDate;
import java.util.List;

public class NinoService {
    private final Repositorio<Nino> ninos;
    private final Repositorio<Pagador> pagadores;
    private final Repositorio<PersonaAutorizada> autorizadas;
    private final Repositorio<Ingrediente> ingredientes;

    public NinoService(Repositorio<Nino> ninos, Repositorio<Pagador> pagadores,
                       Repositorio<PersonaAutorizada> autorizadas, Repositorio<Ingrediente> ingredientes) {
        this.ninos = ninos;
        this.pagadores = pagadores;
        this.autorizadas = autorizadas;
        this.ingredientes = ingredientes;
    }

    public void registrar(String matricula, String nombre, LocalDate nacimiento, LocalDate ingreso, String dniPagador) {
        Pagador pagador = pagadores.buscar(dniPagador);
        ninos.guardar(new Nino(matricula, nombre, nacimiento, ingreso, pagador));
    }

    public void darDeBaja(String matricula, LocalDate fecha) {
        ninos.buscar(matricula).darDeBaja(fecha);
    }

    public void autorizar(String matricula, String dni) {
        ninos.buscar(matricula).agregarAutorizada(autorizadas.buscar(dni));
    }

    public boolean puedeRecoger(String matricula, String dni) {
        return ninos.buscar(matricula).puedeSerRecogidoPor(dni);
    }

    public void registrarAlergia(String matricula, String ingrediente) {
        ninos.buscar(matricula).agregarProhibido(ingredientes.buscar(ingrediente.toLowerCase()));
    }

    public List<Nino> listar() {
        return ninos.listar();
    }
}
