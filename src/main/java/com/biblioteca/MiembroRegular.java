package com.biblioteca;

public class MiembroRegular extends Miembro {

    private static final int LIMITE_PRESTAMOS = 2;
    private static final double TASA_MULTA_DIARIA = 2.0;

    public MiembroRegular(String id, String nombre, String clave) {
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
