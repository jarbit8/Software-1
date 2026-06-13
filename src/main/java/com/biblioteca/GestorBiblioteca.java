package com.biblioteca;

import com.biblioteca.repositorio.Repositorio;
import com.biblioteca.repositorio.RepositorioEnMemoria;
import com.biblioteca.seguridad.GeneradorId;
import com.biblioteca.seguridad.ServicioAutenticacion;
import com.biblioteca.servicio.CalculadoraMulta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// =====================================================================
// Refactor en progreso. El switch sobre String fue reemplazado por
// polimorfismo (issues #2, #3, #5) y la duplicacion de multa por
// CalculadoraMulta (#6). El almacenamiento se accede via la abstraccion
// Repositorio (#12) y la seguridad via ServicioAutenticacion/GeneradorId
// (#7, #8, #9, #10). Pendiente: extraccion del servicio de prestamo con
// validaciones (#1, #4, #11).
// =====================================================================
public class GestorBiblioteca {

    private final Repositorio<Miembro> repoMiembros;
    private final Repositorio<Material> repoMateriales;
    private final Map<String, List<String>> prestamos = new HashMap<>(); // idMiembro -> lista de idMaterial

    private final CalculadoraMulta calculadoraMulta = new CalculadoraMulta();
    private final GeneradorId generadorId = new GeneradorId();
    private ServicioAutenticacion servicioAutenticacion = ServicioAutenticacion.desdeEntorno();

    public GestorBiblioteca() {
        this(new RepositorioEnMemoria<>(), new RepositorioEnMemoria<>());
    }

    // Inyeccion de dependencias: permite sustituir el almacenamiento.
    public GestorBiblioteca(Repositorio<Miembro> repoMiembros, Repositorio<Material> repoMateriales) {
        this.repoMiembros = repoMiembros;
        this.repoMateriales = repoMateriales;
    }

    public void configurarAutenticacion(ServicioAutenticacion servicioAutenticacion) {
        this.servicioAutenticacion = servicioAutenticacion;
    }

    public void registrarMiembro(Miembro m) {
        repoMiembros.guardar(m);
        prestamos.put(m.getId(), new ArrayList<>());
    }

    public void registrarMaterial(Material x) {
        repoMateriales.guardar(x);
    }

    public String generarId() {
        return generadorId.nuevoId();
    }

    public boolean prestar(String idMiembro, String idMaterial) {
        Miembro m = repoMiembros.buscarPorId(idMiembro).orElse(null);
        Material x = repoMateriales.buscarPorId(idMaterial).orElse(null);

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
        Miembro m = repoMiembros.buscarPorId(idMiembro).orElse(null);
        Material x = repoMateriales.buscarPorId(idMaterial).orElse(null);

        x.marcarDisponible();
        prestamos.get(idMiembro).remove(idMaterial);

        return calculadoraMulta.calcular(m, diasRetraso);
    }

    public boolean autenticarAdmin(String usuario, String clave) {
        return servicioAutenticacion.autenticarAdmin(usuario, clave);
    }
}
