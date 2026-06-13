package com.biblioteca.seguridad;

import com.biblioteca.Miembro;

// Centraliza la autenticacion. Las credenciales del administrador ya no estan
// hardcodeadas en el codigo fuente: se inyectan (idealmente desde variables de
// entorno) y se comparan contra un hash seguro.
public class ServicioAutenticacion {

    private final String adminUsuario;
    private final ClaveSegura adminClave;

    public ServicioAutenticacion(String adminUsuario, ClaveSegura adminClave) {
        this.adminUsuario = adminUsuario;
        this.adminClave = adminClave;
    }

    // Lee las credenciales del administrador desde el entorno. Si no estan
    // configuradas, el acceso de administrador queda deshabilitado.
    public static ServicioAutenticacion desdeEntorno() {
        String usuario = System.getenv("BIBLIOTECA_ADMIN_USUARIO");
        String clave = System.getenv("BIBLIOTECA_ADMIN_CLAVE");
        if (usuario == null || clave == null) {
            return new ServicioAutenticacion(null, null);
        }
        return new ServicioAutenticacion(usuario, ClaveSegura.desdeTextoPlano(clave));
    }

    public boolean autenticarAdmin(String usuario, String clave) {
        if (adminUsuario == null || adminClave == null) {
            return false;
        }
        return adminUsuario.equals(usuario) && adminClave.coincide(clave);
    }

    public boolean autenticarMiembro(Miembro miembro, String clave) {
        return miembro != null && miembro.verificarClave(clave);
    }
}
