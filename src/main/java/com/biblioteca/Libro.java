package com.biblioteca;

public class Libro extends Material {

    private static final int DIAS_PRESTAMO = 14;

    public Libro(String id, String titulo) {
        super(id, titulo);
    }

    @Override
    public int diasPrestamo() {
        return DIAS_PRESTAMO;
    }
}
