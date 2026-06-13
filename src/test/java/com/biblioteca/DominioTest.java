package com.biblioteca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Pruebas del comportamiento polimorfico de las entidades de dominio.
class DominioTest {

    @Test
    @DisplayName("Dias de prestamo por tipo de material")
    void diasDePrestamoPorTipo() {
        assertEquals(14, new Libro("L1", "Libro").diasPrestamo());
        assertEquals(7, new Revista("R1", "Revista").diasPrestamo());
        assertEquals(3, new Dvd("D1", "Dvd").diasPrestamo());
    }

    @Test
    @DisplayName("Limite de prestamos por tipo de miembro")
    void limitePrestamosPorTipo() {
        assertEquals(3, new MiembroEstudiante("M1", "Ana", "x").limitePrestamos());
        assertEquals(5, new MiembroDocente("M2", "Luis", "x").limitePrestamos());
        assertEquals(2, new MiembroRegular("M3", "Eva", "x").limitePrestamos());
    }

    @Test
    @DisplayName("Tasa de multa diaria por tipo de miembro")
    void tasaMultaPorTipo() {
        assertEquals(1.0, new MiembroEstudiante("M1", "Ana", "x").tasaMultaDiaria(), 0.001);
        assertEquals(0.5, new MiembroDocente("M2", "Luis", "x").tasaMultaDiaria(), 0.001);
        assertEquals(2.0, new MiembroRegular("M3", "Eva", "x").tasaMultaDiaria(), 0.001);
    }

    @Test
    @DisplayName("Un material recien creado esta disponible")
    void materialDisponiblePorDefecto() {
        Material libro = new Libro("L1", "Libro");
        assertFalse(libro.estaPrestado());
        libro.marcarPrestado();
        assertTrue(libro.estaPrestado());
        libro.marcarDisponible();
        assertFalse(libro.estaPrestado());
    }

    @Test
    @DisplayName("Expone nombre e id del miembro")
    void accesoresMiembro() {
        Miembro m = new MiembroEstudiante("M1", "Ana", "x");
        assertEquals("M1", m.getId());
        assertEquals("Ana", m.getNombre());
    }
}
