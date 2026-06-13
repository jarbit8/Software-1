package com.biblioteca.seguridad;

import com.biblioteca.Miembro;
import com.biblioteca.MiembroEstudiante;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicioAutenticacionTest {

    @Test
    @DisplayName("Admin con credenciales correctas se autentica")
    void adminCorrecto() {
        ServicioAutenticacion auth = new ServicioAutenticacion(
                "admin", ClaveSegura.desdeTextoPlano("secreta"));

        assertTrue(auth.autenticarAdmin("admin", "secreta"));
    }

    @Test
    @DisplayName("Admin con clave incorrecta es rechazado")
    void adminClaveIncorrecta() {
        ServicioAutenticacion auth = new ServicioAutenticacion(
                "admin", ClaveSegura.desdeTextoPlano("secreta"));

        assertFalse(auth.autenticarAdmin("admin", "otra"));
    }

    @Test
    @DisplayName("Sin admin configurado el acceso queda deshabilitado")
    void sinAdminConfigurado() {
        ServicioAutenticacion auth = new ServicioAutenticacion(null, null);

        assertFalse(auth.autenticarAdmin("admin", "secreta"));
    }

    @Test
    @DisplayName("Miembro se autentica con su clave (almacenada hasheada)")
    void miembroCorrecto() {
        ServicioAutenticacion auth = new ServicioAutenticacion(null, null);
        Miembro miembro = new MiembroEstudiante("M1", "Ana", "1234");

        assertTrue(auth.autenticarMiembro(miembro, "1234"));
        assertFalse(auth.autenticarMiembro(miembro, "0000"));
    }

    @Test
    @DisplayName("La clave segura no coincide con un valor distinto")
    void claveSeguraNoCoincide() {
        ClaveSegura clave = ClaveSegura.desdeTextoPlano("abc");

        assertTrue(clave.coincide("abc"));
        assertFalse(clave.coincide("abcd"));
    }
}
