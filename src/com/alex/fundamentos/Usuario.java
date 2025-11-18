package com.alex.fundamentos;

public class Usuario {
    private String nombre;
    private int edad;

    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y setters:
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
}
