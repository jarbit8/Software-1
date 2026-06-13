package com.biblioteca.servicio;

import com.biblioteca.MiembroDocente;
import com.biblioteca.MiembroEstudiante;
import com.biblioteca.MiembroRegular;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraMultaTest {

    private final CalculadoraMulta calculadora = new CalculadoraMulta();

    @Test
    @DisplayName("Estudiante: 1.0 por dia de retraso")
    void multaEstudiante() {
        assertEquals(5.0, calculadora.calcular(new MiembroEstudiante("M1", "Ana", "x"), 5), 0.001);
    }

    @Test
    @DisplayName("Docente: 0.5 por dia de retraso")
    void multaDocente() {
        assertEquals(2.0, calculadora.calcular(new MiembroDocente("M2", "Luis", "x"), 4), 0.001);
    }

    @Test
    @DisplayName("Regular: 2.0 por dia de retraso")
    void multaRegular() {
        assertEquals(6.0, calculadora.calcular(new MiembroRegular("M3", "Eva", "x"), 3), 0.001);
    }

    @Test
    @DisplayName("Sin retraso (0 dias) no hay multa")
    void sinRetraso() {
        assertEquals(0.0, calculadora.calcular(new MiembroEstudiante("M1", "Ana", "x"), 0), 0.001);
    }

    @Test
    @DisplayName("Retraso negativo no genera multa")
    void retrasoNegativo() {
        assertEquals(0.0, calculadora.calcular(new MiembroEstudiante("M1", "Ana", "x"), -3), 0.001);
    }
}
