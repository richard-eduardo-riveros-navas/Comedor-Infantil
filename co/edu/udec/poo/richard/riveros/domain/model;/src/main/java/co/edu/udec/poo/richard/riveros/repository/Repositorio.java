package co.edu.udec.poo.richard.riveros.repository;

import co.edu.udec.poo.richard.riveros.domain.model.Registro;
import java.util.List;

public interface Repositorio<T extends Registro> {
    void guardar(T elemento);

    T buscar(String id);

    List<T> listar();
}
