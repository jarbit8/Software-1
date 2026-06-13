package com.biblioteca;

// Entidad de dominio. Los dias de prestamo, que antes se decidian con un switch
// sobre un String, ahora se resuelven por polimorfismo en las subclases.
public abstract class Material implements Identificable {

    private final String id;
    private final String titulo;
    private boolean prestado;

    protected Material(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.prestado = false;
    }

    /** Cantidad de dias de prestamo permitidos para este tipo de material. */
    public abstract int diasPrestamo();

    public boolean estaPrestado() {
        return prestado;
    }

    public void marcarPrestado() {
        this.prestado = true;
    }

    public void marcarDisponible() {
        this.prestado = false;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
}
