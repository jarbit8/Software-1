package com.biblioteca.seguridad;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

// Value object que representa una contrasena almacenada de forma segura:
// se guarda solo el hash (SHA-256) y un salt aleatorio, nunca el texto plano.
public final class ClaveSegura {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int LONGITUD_SALT = 16;

    private final String hash;
    private final String salt;

    private ClaveSegura(String hash, String salt) {
        this.hash = hash;
        this.salt = salt;
    }

    public static ClaveSegura desdeTextoPlano(String claveEnTextoPlano) {
        if (claveEnTextoPlano == null) {
            throw new IllegalArgumentException("La clave no puede ser nula");
        }
        String salt = generarSalt();
        return new ClaveSegura(hashear(claveEnTextoPlano, salt), salt);
    }

    public boolean coincide(String claveEnTextoPlano) {
        if (claveEnTextoPlano == null) {
            return false;
        }
        String candidato = hashear(claveEnTextoPlano, salt);
        // Comparacion en tiempo constante para evitar timing attacks.
        return MessageDigest.isEqual(
                candidato.getBytes(StandardCharsets.UTF_8),
                hash.getBytes(StandardCharsets.UTF_8));
    }

    private static String generarSalt() {
        byte[] salt = new byte[LONGITUD_SALT];
        SECURE_RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    private static String hashear(String clave, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(salt.getBytes(StandardCharsets.UTF_8));
            byte[] hash = digest.digest(clave.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo de hash no disponible", e);
        }
    }
}
