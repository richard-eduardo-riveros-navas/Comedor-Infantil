package co.edu.udec.poo.richard.riveros.repository;

import co.edu.udec.poo.richard.riveros.domain.model.Registro;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioMemoria<T extends Registro> implements Repositorio<T> {
    private final Map<String, T> datos = new LinkedHashMap<>();

    public void guardar(T elemento) {
        if (datos.containsKey(elemento.getId())) {
            throw new IllegalArgumentException("Ya existe el registro " + elemento.getId() + ".");
        }
        datos.put(elemento.getId(), elemento);
    }

    public T buscar(String id) {
        T elemento = datos.get(id);
        if (elemento == null) {
            throw new IllegalArgumentException("No existe el registro " + id + ".");
        }
        return elemento;
    }

    public List<T> listar() {
        return new ArrayList<>(datos.values());
    }
}
