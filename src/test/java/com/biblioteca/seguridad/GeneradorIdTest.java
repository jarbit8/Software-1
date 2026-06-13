package com.biblioteca.seguridad;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneradorIdTest {

    private final GeneradorId generador = new GeneradorId();

    @Test
    @DisplayName("Genera un id con el prefijo esperado y no nulo")
    void generaIdConPrefijo() {
        String id = generador.nuevoId();
        assertNotNull(id);
        assertTrue(id.startsWith("ID"));
    }

    @Test
    @DisplayName("Genera identificadores distintos (impredecibles)")
    void generaIdsDistintos() {
        assertNotEquals(generador.nuevoId(), generador.nuevoId());
    }
}
