package com.biblioteca;

import com.biblioteca.repositorio.Repositorio;
import com.biblioteca.repositorio.RepositorioEnMemoria;
import com.biblioteca.seguridad.GeneradorId;
import com.biblioteca.seguridad.ServicioAutenticacion;
import com.biblioteca.servicio.CalculadoraMulta;
import com.biblioteca.servicio.ServicioPrestamo;

// =====================================================================
// Fachada del sistema de biblioteca. Mantiene una API simple y estable y
// delega cada responsabilidad en su servicio especializado:
//   - ServicioPrestamo: prestamos y devoluciones (con validaciones).
//   - ServicioAutenticacion: autenticacion segura.
//   - GeneradorId: generacion de identificadores con SecureRandom.
//   - Repositorio<T>: almacenamiento (Dependency Inversion).
// Asi se elimina la antigua God class y se respeta el SRP.
// =====================================================================
public class GestorBiblioteca {

    private final Repositorio<Miembro> repoMiembros;
    private final Repositorio<Material> repoMateriales;
    private final ServicioPrestamo servicioPrestamo;
    private final GeneradorId generadorId = new GeneradorId();
    private ServicioAutenticacion servicioAutenticacion = ServicioAutenticacion.desdeEntorno();

    public GestorBiblioteca() {
        this(new RepositorioEnMemoria<>(), new RepositorioEnMemoria<>());
    }

    // Inyeccion de dependencias: permite sustituir el almacenamiento.
    public GestorBiblioteca(Repositorio<Miembro> repoMiembros, Repositorio<Material> repoMateriales) {
        this.repoMiembros = repoMiembros;
        this.repoMateriales = repoMateriales;
        this.servicioPrestamo = new ServicioPrestamo(repoMiembros, repoMateriales, new CalculadoraMulta());
    }

    public void configurarAutenticacion(ServicioAutenticacion servicioAutenticacion) {
        this.servicioAutenticacion = servicioAutenticacion;
    }

    public void registrarMiembro(Miembro miembro) {
        repoMiembros.guardar(miembro);
    }

    public void registrarMaterial(Material material) {
        repoMateriales.guardar(material);
    }

    public String generarId() {
        return generadorId.nuevoId();
    }

    public boolean prestar(String idMiembro, String idMaterial) {
        return servicioPrestamo.prestar(idMiembro, idMaterial);
    }

    public double devolver(String idMiembro, String idMaterial, int diasRetraso) {
        return servicioPrestamo.devolver(idMiembro, idMaterial, diasRetraso);
    }

    public boolean autenticarAdmin(String usuario, String clave) {
        return servicioAutenticacion.autenticarAdmin(usuario, clave);
    }
}
