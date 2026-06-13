package com.biblioteca;

import com.biblioteca.seguridad.ClaveSegura;
import com.biblioteca.seguridad.ServicioAutenticacion;

// Demo de uso del sistema de biblioteca.
public class Main {
    public static void main(String[] args) {
        GestorBiblioteca gestor = new GestorBiblioteca();

        // Las credenciales del admin se inyectan (no estan hardcodeadas).
        gestor.configurarAutenticacion(
                new ServicioAutenticacion("admin", ClaveSegura.desdeTextoPlano("clave-segura")));

        gestor.registrarMiembro(new MiembroEstudiante("M1", "Ana", "1234"));
        gestor.registrarMiembro(new MiembroDocente("M2", "Luis", "abcd"));

        gestor.registrarMaterial(new Libro("L1", "Clean Code"));
        gestor.registrarMaterial(new Revista("R1", "Nature"));
        gestor.registrarMaterial(new Dvd("D1", "Refactoring Talk"));

        gestor.prestar("M1", "L1");
        gestor.prestar("M1", "R1");

        double multa = gestor.devolver("M1", "L1", 5);
        System.out.println("Multa a pagar: " + multa);

        System.out.println("Login admin: " + gestor.autenticarAdmin("admin", "clave-segura"));
    }
}
