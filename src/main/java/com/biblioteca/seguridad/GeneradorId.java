package com.biblioteca.seguridad;

import java.security.SecureRandom;
import java.util.HexFormat;

// Genera identificadores impredecibles usando SecureRandom en lugar del
// java.util.Random predecible que se usaba antes.
public class GeneradorId {

    private final SecureRandom secureRandom = new SecureRandom();

    public String nuevoId() {
        byte[] bytes = new byte[8];
        secureRandom.nextBytes(bytes);
        return "ID" + HexFormat.of().formatHex(bytes);
    }
}
