package com.biblioteca;

// Clase de datos anemica. El "tipo" se guarda como String (Primitive Obsession).
public class Material {
    public String id;
    public String titulo;
    public String tipo; // "LIBRO", "REVISTA", "DVD"
    public boolean prestado;

    public Material(String id, String titulo, String tipo) {
        this.id = id;
        this.titulo = titulo;
        this.tipo = tipo;
        this.prestado = false;
    }
}
