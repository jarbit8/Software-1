package com.biblioteca;

// Clase de datos anemica. El "tipo" se guarda como String (Primitive Obsession).
// La clave se guarda en texto plano (vulnerabilidad).
public class Miembro {
    public String id;
    public String nombre;
    public String tipo; // "ESTUDIANTE", "DOCENTE", "REGULAR"
    public String clave; // texto plano !!

    public Miembro(String id, String nombre, String tipo, String clave) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.clave = clave;
    }
}
