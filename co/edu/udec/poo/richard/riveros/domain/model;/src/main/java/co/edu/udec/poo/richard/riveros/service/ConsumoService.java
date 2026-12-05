package co.edu.udec.poo.richard.riveros.service;

import co.edu.udec.poo.richard.riveros.domain.model.ConsumoComida;
import co.edu.udec.poo.richard.riveros.domain.model.Menu;
import co.edu.udec.poo.richard.riveros.domain.model.Nino;
import co.edu.udec.poo.richard.riveros.repository.Repositorio;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConsumoService {
    private final Repositorio<Nino> ninos;
    private final Repositorio<Menu> menus;
    private final Repositorio<ConsumoComida> consumos;

    public ConsumoService(Repositorio<Nino> ninos, Repositorio<Menu> menus, Repositorio<ConsumoComida> consumos) {
        this.ninos = ninos;
        this.menus = menus;
        this.consumos = consumos;
    }

    public void registrar(String matricula, String numeroMenu, LocalDate fecha) {
        consumos.guardar(new ConsumoComida(ninos.buscar(matricula), menus.buscar(numeroMenu), fecha));
    }

    public List<ConsumoComida> listarDeNino(String matricula) {
        ninos.buscar(matricula);
        List<ConsumoComida> resultado = new ArrayList<>();
        for (ConsumoComida c : consumos.listar()) {
            if (c.getMatriculaNino().equals(matricula)) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
