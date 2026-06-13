package com.biblioteca.repositorio;

import com.biblioteca.Identificable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Implementacion en memoria de Repositorio. Puede sustituirse por una version
// con base de datos sin afectar a la logica de negocio.
public class RepositorioEnMemoria<T extends Identificable> implements Repositorio<T> {

    private final Map<String, T> entidades = new LinkedHashMap<>();

    @Override
    public void guardar(T entidad) {
        entidades.put(entidad.getId(), entidad);
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        return Optional.ofNullable(entidades.get(id));
    }

    @Override
    public List<T> listar() {
        return new ArrayList<>(entidades.values());
    }
}
