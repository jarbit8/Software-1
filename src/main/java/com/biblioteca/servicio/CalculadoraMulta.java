package com.biblioteca.servicio;

import com.biblioteca.Miembro;

// Responsabilidad unica: calcular la multa por retraso de un miembro.
// Centraliza la logica que antes estaba duplicada en GestorBiblioteca.
public class CalculadoraMulta {

    public double calcular(Miembro miembro, int diasRetraso) {
        if (diasRetraso <= 0) {
            return 0.0;
        }
        return diasRetraso * miembro.tasaMultaDiaria();
    }
}
