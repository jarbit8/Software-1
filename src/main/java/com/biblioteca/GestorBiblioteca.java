package com.biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

// =====================================================================
// GOD CLASS: esta clase hace de TODO (registro, prestamos, devoluciones,
// multas, autenticacion, generacion de ids). Viola el SRP.
// Contiene multiples code smells, bugs y vulnerabilidades a proposito.
// =====================================================================
public class GestorBiblioteca {

    public List<Miembro> miembros = new ArrayList<>();
    public List<Material> materiales = new ArrayList<>();
    public Map<String, List<String>> prestamos = new HashMap<>(); // idMiembro -> lista de idMaterial

    // Credenciales hardcodeadas (vulnerabilidad).
    public String adminUser = "admin";
    public String adminPass = "admin123";

    // Random NO seguro para generar identificadores (vulnerabilidad).
    public Random rnd = new Random();

    public void registrarMiembro(Miembro m) {
        miembros.add(m);
        prestamos.put(m.id, new ArrayList<>());
    }

    public void registrarMaterial(Material x) {
        materiales.add(x);
    }

    public String generarId() {
        // Id predecible basado en Random no seguro.
        return "ID" + rnd.nextInt(99999);
    }

    // Metodo largo, con switch sobre String (tipo), numeros magicos,
    // condicionales anidados y logica duplicada. Hace demasiadas cosas.
    public boolean prestar(String idMiembro, String idMaterial) {
        Miembro m = null;
        for (int i = 0; i < miembros.size(); i++) {
            if (miembros.get(i).id.equals(idMiembro)) {
                m = miembros.get(i);
            }
        }
        Material x = null;
        for (int i = 0; i < materiales.size(); i++) {
            if (materiales.get(i).id.equals(idMaterial)) {
                x = materiales.get(i);
            }
        }

        // Sin validaciones de null adecuadas (bug / confiabilidad).
        if (x.prestado == true) {
            System.out.println("El material ya esta prestado");
            return false;
        }

        // Limite de prestamos segun el tipo (switch sobre String + numeros magicos).
        int limite = 0;
        if (m.tipo.equals("ESTUDIANTE")) {
            limite = 3;
        } else if (m.tipo.equals("DOCENTE")) {
            limite = 5;
        } else if (m.tipo.equals("REGULAR")) {
            limite = 2;
        } else {
            limite = 1;
        }

        List<String> lista = prestamos.get(idMiembro);
        if (lista.size() >= limite) {
            System.out.println("El miembro alcanzo su limite de prestamos");
            return false;
        }

        // Dias de prestamo segun el tipo de material (otro switch sobre String).
        int dias = 0;
        if (x.tipo.equals("LIBRO")) {
            dias = 14;
        } else if (x.tipo.equals("REVISTA")) {
            dias = 7;
        } else if (x.tipo.equals("DVD")) {
            dias = 3;
        } else {
            dias = 1;
        }

        x.prestado = true;
        lista.add(idMaterial);
        System.out.println("Prestado " + x.titulo + " por " + dias + " dias");
        return true;
    }

    // Metodo con logica de multa DUPLICADA respecto a calcularMulta().
    public double devolver(String idMiembro, String idMaterial, int diasRetraso) {
        Miembro m = null;
        for (int i = 0; i < miembros.size(); i++) {
            if (miembros.get(i).id.equals(idMiembro)) {
                m = miembros.get(i);
            }
        }
        Material x = null;
        for (int i = 0; i < materiales.size(); i++) {
            if (materiales.get(i).id.equals(idMaterial)) {
                x = materiales.get(i);
            }
        }

        x.prestado = false;
        prestamos.get(idMiembro).remove(idMaterial);

        // Calculo de multa duplicado (numeros magicos y switch sobre String).
        double multa = 0;
        if (diasRetraso > 0) {
            if (m.tipo.equals("ESTUDIANTE")) {
                multa = diasRetraso * 1.0;
            } else if (m.tipo.equals("DOCENTE")) {
                multa = diasRetraso * 0.5;
            } else if (m.tipo.equals("REGULAR")) {
                multa = diasRetraso * 2.0;
            }
        }
        return multa;
    }

    // Logica de multa DUPLICADA (igual que dentro de devolver()).
    public double calcularMulta(String tipoMiembro, int diasRetraso) {
        double multa = 0;
        if (diasRetraso > 0) {
            if (tipoMiembro.equals("ESTUDIANTE")) {
                multa = diasRetraso * 1.0;
            } else if (tipoMiembro.equals("DOCENTE")) {
                multa = diasRetraso * 0.5;
            } else if (tipoMiembro.equals("REGULAR")) {
                multa = diasRetraso * 2.0;
            }
        }
        return multa;
    }

    // Autenticacion con credenciales hardcodeadas y comparacion en texto plano.
    public boolean autenticarAdmin(String usuario, String clave) {
        if (usuario == adminUser && clave == adminPass) {
            return true;
        }
        // Bug sutil: usa == para comparar Strings.
        if (usuario.equals(adminUser) && clave.equals(adminPass)) {
            return true;
        }
        return false;
    }
}
