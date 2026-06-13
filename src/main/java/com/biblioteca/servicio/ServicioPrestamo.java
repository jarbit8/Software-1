package com.biblioteca.servicio;

import com.biblioteca.Material;
import com.biblioteca.Miembro;
import com.biblioteca.repositorio.Repositorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Responsabilidad unica: gestionar prestamos y devoluciones. Extraido de la
// God class GestorBiblioteca. Valida las entradas y delega el calculo de multa.
public class ServicioPrestamo {

    private final Repositorio<Miembro> repoMiembros;
    private final Repositorio<Material> repoMateriales;
    private final CalculadoraMulta calculadoraMulta;
    private final Map<String, List<String>> prestamosPorMiembro = new HashMap<>();

    public ServicioPrestamo(Repositorio<Miembro> repoMiembros,
                            Repositorio<Material> repoMateriales,
                            CalculadoraMulta calculadoraMulta) {
        this.repoMiembros = repoMiembros;
        this.repoMateriales = repoMateriales;
        this.calculadoraMulta = calculadoraMulta;
    }

    public boolean prestar(String idMiembro, String idMaterial) {
        Miembro miembro = buscarMiembroObligatorio(idMiembro);
        Material material = buscarMaterialObligatorio(idMaterial);

        if (material.estaPrestado() || alcanzoLimite(miembro)) {
            return false;
        }
        material.marcarPrestado();
        prestamosActivosDe(idMiembro).add(idMaterial);
        return true;
    }

    public double devolver(String idMiembro, String idMaterial, int diasRetraso) {
        Miembro miembro = buscarMiembroObligatorio(idMiembro);
        Material material = buscarMaterialObligatorio(idMaterial);

        material.marcarDisponible();
        prestamosActivosDe(idMiembro).remove(idMaterial);
        return calculadoraMulta.calcular(miembro, diasRetraso);
    }

    private boolean alcanzoLimite(Miembro miembro) {
        return prestamosActivosDe(miembro.getId()).size() >= miembro.limitePrestamos();
    }

    private List<String> prestamosActivosDe(String idMiembro) {
        return prestamosPorMiembro.computeIfAbsent(idMiembro, k -> new ArrayList<>());
    }

    private Miembro buscarMiembroObligatorio(String idMiembro) {
        return repoMiembros.buscarPorId(idMiembro)
                .orElseThrow(() -> new IllegalArgumentException("Miembro no encontrado: " + idMiembro));
    }

    private Material buscarMaterialObligatorio(String idMaterial) {
        return repoMateriales.buscarPorId(idMaterial)
                .orElseThrow(() -> new IllegalArgumentException("Material no encontrado: " + idMaterial));
    }
}
