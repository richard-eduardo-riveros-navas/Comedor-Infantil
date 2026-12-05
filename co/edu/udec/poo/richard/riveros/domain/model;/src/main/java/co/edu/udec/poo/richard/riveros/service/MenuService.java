package co.edu.udec.poo.richard.riveros.service;

import co.edu.udec.poo.richard.riveros.domain.model.Ingrediente;
import co.edu.udec.poo.richard.riveros.domain.model.Menu;
import co.edu.udec.poo.richard.riveros.domain.model.Plato;
import co.edu.udec.poo.richard.riveros.repository.Repositorio;
import java.util.List;

public class MenuService {
    private final Repositorio<Ingrediente> ingredientes;
    private final Repositorio<Plato> platos;
    private final Repositorio<Menu> menus;

    public MenuService(Repositorio<Ingrediente> ingredientes, Repositorio<Plato> platos, Repositorio<Menu> menus) {
        this.ingredientes = ingredientes;
        this.platos = platos;
        this.menus = menus;
    }

    public void crearIngrediente(String nombre) {
        ingredientes.guardar(new Ingrediente(nombre));
    }

    public void crearPlato(String nombre, List<String> nombresIngredientes) {
        Plato plato = null;
        for (String nombreIngrediente : nombresIngredientes) {
            Ingrediente ingrediente = obtenerIngrediente(nombreIngrediente);
            if (plato == null) {
                plato = new Plato(nombre, ingrediente);
            } else {
                plato.agregarIngrediente(ingrediente);
            }
        }
        if (plato == null) {
            throw new IllegalArgumentException("El plato necesita al menos un ingrediente.");
        }
        platos.guardar(plato);
    }

    public void crearMenu(String numero, List<String> nombresPlatos) {
        Menu menu = null;
        for (String nombrePlato : nombresPlatos) {
            Plato plato = platos.buscar(nombrePlato.toLowerCase());
            if (menu == null) {
                menu = new Menu(numero, plato);
            } else {
                menu.agregarPlato(plato);
            }
        }
        if (menu == null) {
            throw new IllegalArgumentException("El menu necesita al menos un plato.");
        }
        menus.guardar(menu);
    }

    public List<Ingrediente> listarIngredientes() {
        return ingredientes.listar();
    }

    public List<Plato> listarPlatos() {
        return platos.listar();
    }

    public List<Menu> listarMenus() {
        return menus.listar();
    }

    private Ingrediente obtenerIngrediente(String nombre) {
        for (Ingrediente i : ingredientes.listar()) {
            if (i.getId().equals(nombre.toLowerCase())) {
                return i;
            }
        }
        Ingrediente nuevo = new Ingrediente(nombre);
        ingredientes.guardar(nuevo);
        return nuevo;
    }
}
