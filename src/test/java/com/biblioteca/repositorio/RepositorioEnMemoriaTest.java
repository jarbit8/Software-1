package com.biblioteca.repositorio;

import com.biblioteca.Libro;
import com.biblioteca.Material;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioEnMemoriaTest {

    private Repositorio<Material> repo;

    @BeforeEach
    void setUp() {
        repo = new RepositorioEnMemoria<>();
    }

    @Test
    @DisplayName("Guardar y recuperar una entidad por su id")
    void guardarYBuscar() {
        repo.guardar(new Libro("L1", "Clean Code"));

        Optional<Material> encontrado = repo.buscarPorId("L1");

        assertTrue(encontrado.isPresent());
        assertEquals("Clean Code", encontrado.get().getTitulo());
    }

    @Test
    @DisplayName("Buscar un id inexistente devuelve Optional vacio")
    void buscarInexistente() {
        assertTrue(repo.buscarPorId("NO_EXISTE").isEmpty());
    }

    @Test
    @DisplayName("listar() devuelve todas las entidades guardadas")
    void listarTodas() {
        repo.guardar(new Libro("L1", "Libro 1"));
        repo.guardar(new Libro("L2", "Libro 2"));

        assertEquals(2, repo.listar().size());
    }
}
