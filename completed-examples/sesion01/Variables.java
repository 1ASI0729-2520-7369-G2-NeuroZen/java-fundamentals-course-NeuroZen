/**
 * Sesión 1 - Ejercicio 2: Variables y Tipos de Datos (SOLUCIÓN)
 * 
 * Objetivo: Aprender a declarar e inicializar variables de diferentes tipos.
 */

public class Variables {
    
    public static void main(String[] args) {
        
        // Declaración e inicialización de variables básicas
        int edad = 20;
        String nombre = "Ana García";
        double altura = 1.65;
        boolean esEstudiante = true;
        
        // Imprimir todas las variables con mensajes descriptivos
        System.out.println("=== MIS DATOS PERSONALES ===");
        System.out.println("Mi nombre es: " + nombre);
        System.out.println("Mi edad es: " + edad + " años");
        System.out.println("Mi altura es: " + altura + " metros");
        System.out.println("¿Soy estudiante?: " + esEstudiante);
        
        // Variables adicionales
        int anioActual = 2025;
        double promedio = 16.5;
        char inicial = 'A';
        boolean tieneExperiencia = false;
        
        System.out.println("\n=== INFORMACIÓN ACADÉMICA ===");
        System.out.println("Año actual: " + anioActual);
        System.out.println("Promedio de notas: " + promedio);
        System.out.println("Inicial del nombre: " + inicial);
        System.out.println("¿Tiene experiencia en programación?: " + tieneExperiencia);
        
        // Operaciones con variables
        int anioNacimiento = anioActual - edad;
        System.out.println("\n=== CÁLCULOS ===");
        System.out.println("Año de nacimiento: " + anioNacimiento);
        
        // Concatenación de Strings
        String mensajeCompleto = "Hola, me llamo " + nombre + " y tengo " + edad + " años.";
        System.out.println("\n" + mensajeCompleto);
        
        // Constantes (final)
        final double PI = 3.14159;
        System.out.println("\nValor de PI: " + PI);
        
        // Demostración de tipos numéricos
        byte numeroPequeno = 127;  // -128 a 127
        short numeroMediano = 30000; // -32,768 a 32,767
        long numeroGrande = 1000000000L; // Números muy grandes
        float decimal = 3.14f; // Decimales de precisión simple
        
        System.out.println("\n=== TIPOS NUMÉRICOS ===");
        System.out.println("byte: " + numeroPequeno);
        System.out.println("short: " + numeroMediano);
        System.out.println("long: " + numeroGrande);
        System.out.println("float: " + decimal);
    }
}
