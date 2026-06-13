package com.biblioteca;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Pruebas del contrato de comportamiento del sistema de biblioteca (patron AAA).
// Sirven como red de seguridad para el refactoring: el comportamiento externo
// debe preservarse. Las pruebas de validacion de entradas fallaran al inicio
// (bugs #11) y pasaran tras la correccion.
class GestorBibliotecaTest {

    private GestorBiblioteca gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorBiblioteca();
    }

    // ---------------------------------------------------------------
    // Limites de prestamo por tipo de miembro
    // ---------------------------------------------------------------

    @Test
    @DisplayName("Un estudiante puede tener hasta 3 prestamos")
    void estudianteHastaTresPrestamos() {
        // Arrange
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.registrarMaterial(new Libro("L2", "Libro 2"));
        gestor.registrarMaterial(new Libro("L3", "Libro 3"));
        gestor.registrarMaterial(new Libro("L4", "Libro 4"));

        // Act + Assert
        assertTrue(gestor.prestar("M1", "L1"));
        assertTrue(gestor.prestar("M1", "L2"));
        assertTrue(gestor.prestar("M1", "L3"));
        assertFalse(gestor.prestar("M1", "L4"), "El 4to prestamo debe rechazarse");
    }

    @Test
    @DisplayName("Un docente puede tener hasta 5 prestamos")
    void docenteHastaCincoPrestamos() {
        gestor.registrarMiembro(new MiembroDocente("M2", "Luis", "abcd"));
        for (int i = 1; i <= 6; i++) {
            gestor.registrarMaterial(new Libro("L" + i, "Libro " + i));
        }

        assertTrue(gestor.prestar("M2", "L1"));
        assertTrue(gestor.prestar("M2", "L2"));
        assertTrue(gestor.prestar("M2", "L3"));
        assertTrue(gestor.prestar("M2", "L4"));
        assertTrue(gestor.prestar("M2", "L5"));
        assertFalse(gestor.prestar("M2", "L6"), "El 6to prestamo debe rechazarse");
    }

    @Test
    @DisplayName("Un miembro regular puede tener hasta 2 prestamos")
    void regularHastaDosPrestamos() {
        gestor.registrarMiembro(new MiembroRegular("M3", "Eva", "pass"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.registrarMaterial(new Libro("L2", "Libro 2"));
        gestor.registrarMaterial(new Libro("L3", "Libro 3"));

        assertTrue(gestor.prestar("M3", "L1"));
        assertTrue(gestor.prestar("M3", "L2"));
        assertFalse(gestor.prestar("M3", "L3"), "El 3er prestamo debe rechazarse");
    }

    // ---------------------------------------------------------------
    // Disponibilidad de materiales
    // ---------------------------------------------------------------

    @Test
    @DisplayName("No se puede prestar un material que ya esta prestado")
    void noSePuedePrestarMaterialYaPrestado() {
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMiembro(new MiembroDocente("M2", "Luis", "abcd"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));

        assertTrue(gestor.prestar("M1", "L1"));
        assertFalse(gestor.prestar("M2", "L1"), "No debe prestarse dos veces");
    }

    @Test
    @DisplayName("Tras devolver, el material vuelve a estar disponible")
    void devolverLiberaMaterial() {
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMiembro(new MiembroDocente("M2", "Luis", "abcd"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));

        gestor.prestar("M1", "L1");
        gestor.devolver("M1", "L1", 0);

        assertTrue(gestor.prestar("M2", "L1"), "Debe poder prestarse de nuevo");
    }

    // ---------------------------------------------------------------
    // Calculo de multas por tipo de miembro
    // ---------------------------------------------------------------

    @Test
    @DisplayName("Multa de estudiante: 1.0 por dia de retraso")
    void multaEstudiante() {
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.prestar("M1", "L1");

        assertEquals(5.0, gestor.devolver("M1", "L1", 5), 0.001);
    }

    @Test
    @DisplayName("Multa de docente: 0.5 por dia de retraso")
    void multaDocente() {
        gestor.registrarMiembro(new MiembroDocente("M2", "Luis", "abcd"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.prestar("M2", "L1");

        assertEquals(2.0, gestor.devolver("M2", "L1", 4), 0.001);
    }

    @Test
    @DisplayName("Multa de miembro regular: 2.0 por dia de retraso")
    void multaRegular() {
        gestor.registrarMiembro(new MiembroRegular("M3", "Eva", "pass"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.prestar("M3", "L1");

        assertEquals(6.0, gestor.devolver("M3", "L1", 3), 0.001);
    }

    @Test
    @DisplayName("Sin retraso no hay multa")
    void sinRetrasoNoHayMulta() {
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));
        gestor.prestar("M1", "L1");

        assertEquals(0.0, gestor.devolver("M1", "L1", 0), 0.001);
    }

    // ---------------------------------------------------------------
    // Validacion de entradas (bug #11): deben lanzar excepcion descriptiva
    // ---------------------------------------------------------------

    @Test
    @DisplayName("Prestar con miembro inexistente lanza IllegalArgumentException")
    void prestarMiembroInexistente() {
        gestor.registrarMaterial(new Libro("L1", "Libro 1"));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.prestar("NO_EXISTE", "L1"));
    }

    @Test
    @DisplayName("Prestar con material inexistente lanza IllegalArgumentException")
    void prestarMaterialInexistente() {
        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.prestar("M1", "NO_EXISTE"));
    }
}
