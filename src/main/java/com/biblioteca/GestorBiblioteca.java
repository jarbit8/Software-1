package com.biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

// =====================================================================
// Refactor en progreso. El switch sobre String fue reemplazado por
// polimorfismo (issues #2, #3, #5). Aun quedan por resolver: duplicacion
// de multa (#6), acoplamiento/DIP (#12), seguridad (#7, #8, #9, #10) y la
// extraccion del servicio de prestamo con validaciones (#1, #4, #11).
// =====================================================================
public class GestorBiblioteca {

    public List<Miembro> miembros = new ArrayList<>();
    public List<Material> materiales = new ArrayList<>();
    public Map<String, List<String>> prestamos = new HashMap<>(); // idMiembro -> lista de idMaterial

    // Credenciales hardcodeadas (issue #7 pendiente).
    public String adminUser = "admin";
    public String adminPass = "admin123";

    // Random NO seguro para generar identificadores (issue #9 pendiente).
    public Random rnd = new Random();

    public void registrarMiembro(Miembro m) {
        miembros.add(m);
        prestamos.put(m.getId(), new ArrayList<>());
    }

    public void registrarMaterial(Material x) {
        materiales.add(x);
    }

    public String generarId() {
        return "ID" + rnd.nextInt(99999);
    }

    public boolean prestar(String idMiembro, String idMaterial) {
        Miembro m = buscarMiembro(idMiembro);
        Material x = buscarMaterial(idMaterial);

        if (x.estaPrestado()) {
            return false;
        }
        List<String> lista = prestamos.get(idMiembro);
        if (lista.size() >= m.limitePrestamos()) {
            return false;
        }
        x.marcarPrestado();
        lista.add(idMaterial);
        return true;
    }

    public double devolver(String idMiembro, String idMaterial, int diasRetraso) {
        Miembro m = buscarMiembro(idMiembro);
        Material x = buscarMaterial(idMaterial);

        x.marcarDisponible();
        prestamos.get(idMiembro).remove(idMaterial);

        // Calculo de multa duplicado (issue #6 pendiente).
        double multa = 0;
        if (diasRetraso > 0) {
            multa = diasRetraso * m.tasaMultaDiaria();
        }
        return multa;
    }

    public double calcularMulta(Miembro m, int diasRetraso) {
        double multa = 0;
        if (diasRetraso > 0) {
            multa = diasRetraso * m.tasaMultaDiaria();
        }
        return multa;
    }

    public boolean autenticarAdmin(String usuario, String clave) {
        if (usuario == adminUser && clave == adminPass) {
            return true;
        }
        if (usuario.equals(adminUser) && clave.equals(adminPass)) {
            return true;
        }
        return false;
    }

    private Miembro buscarMiembro(String idMiembro) {
        for (Miembro m : miembros) {
            if (m.getId().equals(idMiembro)) {
                return m;
            }
        }
        return null;
    }

    private Material buscarMaterial(String idMaterial) {
        for (Material x : materiales) {
            if (x.getId().equals(idMaterial)) {
                return x;
            }
        }
        return null;
    }
}
