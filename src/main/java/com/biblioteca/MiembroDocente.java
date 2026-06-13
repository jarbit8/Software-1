package com.biblioteca;

public class MiembroDocente extends Miembro {

    private static final int LIMITE_PRESTAMOS = 5;
    private static final double TASA_MULTA_DIARIA = 0.5;

    public MiembroDocente(String id, String nombre, String clave) {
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
