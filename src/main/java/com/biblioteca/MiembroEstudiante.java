package com.biblioteca;

public class MiembroEstudiante extends Miembro {

    private static final int LIMITE_PRESTAMOS = 3;
    private static final double TASA_MULTA_DIARIA = 1.0;

    public MiembroEstudiante(String id, String nombre, String clave) {
        super(id, nombre, clave);
    }

    @Override
    public int limitePrestamos() {
        return LIMITE_PRESTAMOS;
    }

    @Override
    public double tasaMultaDiaria() {
        return TASA_MULTA_DIARIA;
    }
}
