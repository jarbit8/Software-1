package com.biblioteca;

// Entidad de dominio. El comportamiento que antes se decidia con un switch
// sobre un String (limite de prestamos y tasa de multa) ahora se resuelve por
// polimorfismo en las subclases.
public abstract class Miembro implements Identificable {

    private final String id;
    private final String nombre;
    // TODO(seguridad): la clave aun se guarda en texto plano (issue #8).
    private final String clave;

    protected Miembro(String id, String nombre, String clave) {
        this.id = id;
        this.nombre = nombre;
        this.clave = clave;
    }

    /** Cantidad maxima de prestamos simultaneos permitidos para este tipo de miembro. */
    public abstract int limitePrestamos();

    /** Tasa de multa por dia de retraso para este tipo de miembro. */
    public abstract double tasaMultaDiaria();

    public boolean verificarClave(String claveEnTextoPlano) {
        return clave.equals(claveEnTextoPlano);
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
