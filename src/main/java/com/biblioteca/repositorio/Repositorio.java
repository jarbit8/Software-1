package com.biblioteca.repositorio;

import com.biblioteca.Identificable;

import java.util.List;
import java.util.Optional;

// Abstraccion de almacenamiento. La logica de negocio depende de esta interfaz
// y no de una implementacion concreta (Dependency Inversion Principle).
public interface Repositorio<T extends Identificable> {

    void guardar(T entidad);

    Optional<T> buscarPorId(String id);

    List<T> listar();
}
