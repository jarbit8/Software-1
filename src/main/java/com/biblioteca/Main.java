package com.biblioteca;

// Demo de uso del sistema de biblioteca (version legada).
public class Main {
    public static void main(String[] args) {
        GestorBiblioteca gestor = new GestorBiblioteca();

        gestor.registrarMiembro(new Miembro("M1", "Ana", "ESTUDIANTE", "1234"));
        gestor.registrarMiembro(new Miembro("M2", "Luis", "DOCENTE", "abcd"));

        gestor.registrarMaterial(new Material("L1", "Clean Code", "LIBRO"));
        gestor.registrarMaterial(new Material("R1", "Nature", "REVISTA"));
        gestor.registrarMaterial(new Material("D1", "Refactoring Talk", "DVD"));

        gestor.prestar("M1", "L1");
        gestor.prestar("M1", "R1");

        double multa = gestor.devolver("M1", "L1", 5);
        System.out.println("Multa a pagar: " + multa);

        System.out.println("Login admin: " + gestor.autenticarAdmin("admin", "admin123"));
    }
}
