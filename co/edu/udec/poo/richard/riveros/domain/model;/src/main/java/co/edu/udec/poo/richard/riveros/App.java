package co.edu.udec.poo.richard.riveros;

import co.edu.udec.poo.richard.riveros.domain.model.Asesor;
import co.edu.udec.poo.richard.riveros.domain.model.ConsumoComida;
import co.edu.udec.poo.richard.riveros.domain.model.Ingrediente;
import co.edu.udec.poo.richard.riveros.domain.model.Menu;
import co.edu.udec.poo.richard.riveros.domain.model.Nino;
import co.edu.udec.poo.richard.riveros.domain.model.Pagador;
import co.edu.udec.poo.richard.riveros.domain.model.PersonaAutorizada;
import co.edu.udec.poo.richard.riveros.domain.model.Plato;
import co.edu.udec.poo.richard.riveros.repository.Repositorio;
import co.edu.udec.poo.richard.riveros.repository.RepositorioMemoria;
import co.edu.udec.poo.richard.riveros.service.ConsumoService;
import co.edu.udec.poo.richard.riveros.service.MenuService;
import co.edu.udec.poo.richard.riveros.service.NinoService;
import co.edu.udec.poo.richard.riveros.service.PersonaService;
import co.edu.udec.poo.richard.riveros.ui.Consola;
import co.edu.udec.poo.richard.riveros.ui.MenuPrincipal;

public class App {
    public static void main(String[] args) {
        Repositorio<Nino> ninos = new RepositorioMemoria<>();
        Repositorio<Pagador> pagadores = new RepositorioMemoria<>();
        Repositorio<PersonaAutorizada> autorizadas = new RepositorioMemoria<>();
        Repositorio<Asesor> asesores = new RepositorioMemoria<>();
        Repositorio<Ingrediente> ingredientes = new RepositorioMemoria<>();
        Repositorio<Plato> platos = new RepositorioMemoria<>();
        Repositorio<Menu> menus = new RepositorioMemoria<>();
        Repositorio<ConsumoComida> consumos = new RepositorioMemoria<>();

        PersonaService personaService = new PersonaService(pagadores, autorizadas, asesores);
        NinoService ninoService = new NinoService(ninos, pagadores, autorizadas, ingredientes);
        MenuService menuService = new MenuService(ingredientes, platos, menus);
        ConsumoService consumoService = new ConsumoService(ninos, menus, consumos);

        new MenuPrincipal(new Consola(), personaService, ninoService, menuService, consumoService).ejecutar();
    }
}
