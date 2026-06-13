package com.biblioteca;

public class Dvd extends Material {

    private static final int DIAS_PRESTAMO = 3;

    public Dvd(String id, String titulo) {
        super(id, titulo);
    }

    @Override
    public int diasPrestamo() {
        return DIAS_PRESTAMO;
    }
}
