package com.biblioteca;

import com.biblioteca.seguridad.ClaveSegura;

// Entidad de dominio. El comportamiento que antes se decidia con un switch
// sobre un String (limite de prestamos y tasa de multa) ahora se resuelve por
// polimorfismo en las subclases.
public abstract class Miembro implements Identificable {

    private final String id;
    private final String nombre;
    private final ClaveSegura clave;

    protected Miembro(String id, String nombre, String claveEnTextoPlano) {
        this.id = id;
        this.nombre = nombre;
        this.clave = ClaveSegura.desdeTextoPlano(claveEnTextoPlano);
    }

    /** Cantidad maxima de prestamos simultaneos permitidos para este tipo de miembro. */
    public abstract int limitePrestamos();

    /** Tasa de multa por dia de retraso para este tipo de miembro. */
    public abstract double tasaMultaDiaria();

    public boolean verificarClave(String claveEnTextoPlano) {
        return clave.coincide(claveEnTextoPlano);
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
