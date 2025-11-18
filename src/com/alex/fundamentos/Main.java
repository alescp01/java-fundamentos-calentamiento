package com.alex.fundamentos;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Calentando Java...");

        // 1. Variables y tipos:
        int edad = 24;
        double altura = 1.86;
        String nombre = "Alex";
        boolean activo = true;

        System.out.println("Nombre = " + nombre + ", edad: " + edad);

        // 2. Función sencilla:
        int resultado = sumar(5,7);
        System.out.println("5 + 7 = " + resultado);

        // 3. Lista y bucle:
        List<String> tareas = new ArrayList<>();
        tareas.add("Repasar Java");
        tareas.add("Crear API REST");
        tareas.add("Montar portfolio");

        System.out.println("Tareas de hoy:");
        for (String tarea : tareas) {
            System.out.println("- " + tarea);
        }

        // 4. Objeto:
        Usuario u = new Usuario("Maria", 21);
        System.out.println("Usuario: " + u.getNombre() + " (" + u.getEdad() + " años)");

        // 5. Excepción controlada:
        try {
            int division = dividir (10, 0);
            System.out.println("Resultado division: " + division);
        } catch (ArithmeticException e) {
            System.out.println("Error en la división " + e.getMessage());
        }
    }

    public static int sumar(int a, int b) {
        return a + b;
    }

    public static int dividir(int a, int b) {
        return a / b;
    }
}
