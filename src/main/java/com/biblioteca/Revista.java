package com.biblioteca;

public class Revista extends Material {

    private static final int DIAS_PRESTAMO = 7;

    public Revista(String id, String titulo) {
        super(id, titulo);
    }

    @Override
    public int diasPrestamo() {
        return DIAS_PRESTAMO;
    }
}
