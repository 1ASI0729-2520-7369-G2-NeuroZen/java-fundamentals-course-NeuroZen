/**
 * Sesión 1 - Ejercicio 5: Bucles (SOLUCIÓN)
 * 
 * Objetivo: Dominar for, while y do-while para repetir código.
 */

public class Bucles {
    
    public static void main(String[] args) {
        
        System.out.println("=== BUCLE FOR ===");
        
        // Ejercicio 1: Imprimir números del 1 al 10
        System.out.println("Números del 1 al 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // Salto de línea
        
        
        System.out.println("\n=== TABLA DE MULTIPLICAR ===");
        
        // Ejercicio 2: Tabla de multiplicar del 5
        int numero = 5;
        System.out.println("Tabla del " + numero + ":");
        
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
        
        
        System.out.println("\n=== BUCLE WHILE ===");
        
        // Ejercicio 3: Cuenta regresiva desde 10
        System.out.println("Cuenta regresiva:");
        int contador = 10;
        
        while (contador >= 1) {
            System.out.print(contador + " ");
            contador--;
        }
        System.out.println("¡Despegue! 🚀");
        
        
        System.out.println("\n=== BUCLE DO-WHILE ===");
        
        // Ejercicio 4: Suma de números del 1 al 5
        int suma = 0;
        int num = 1;
        
        do {
            suma += num;
            num++;
        } while (num <= 5);
        
        System.out.println("La suma de 1 a 5 es: " + suma);
        
        
        System.out.println("\n=== EJERCICIOS ADICIONALES ===");
        
        // Ejercicio 5: Números pares del 2 al 20
        System.out.println("Números pares del 2 al 20:");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        
        // Ejercicio 6: Factorial de un número
        int n = 5;
        int factorial = 1;
        
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        
        System.out.println("\nFactorial de " + n + " = " + factorial);
        
        
        // Ejercicio 7: Patrón de asteriscos
        System.out.println("\nPatrón de asteriscos:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
        // Ejemplos adicionales
        System.out.println("\n=== EJEMPLOS ADICIONALES ===");
        
        // Números impares del 1 al 20
        System.out.println("Números impares del 1 al 20:");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        
        
        // Suma de números pares del 1 al 100
        int sumaPares = 0;
        for (int i = 2; i <= 100; i += 2) {
            sumaPares += i;
        }
        System.out.println("\nSuma de números pares del 1 al 100: " + sumaPares);
        
        
        // Tabla pitagórica (del 1 al 5)
        System.out.println("\nTabla pitagórica (1-5):");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println();
        }
        
        
        // Pirámide de asteriscos
        System.out.println("\nPirámide de asteriscos:");
        for (int i = 1; i <= 5; i++) {
            // Espacios
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            // Asteriscos
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
        // Números primos del 2 al 50
        System.out.println("\nNúmeros primos del 2 al 50:");
        for (int i = 2; i <= 50; i++) {
            boolean esPrimo = true;
            
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            
            if (esPrimo) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        
        
        // Uso de break y continue
        System.out.println("\n=== USO DE BREAK Y CONTINUE ===");
        
        // break: detiene el bucle completamente
        System.out.println("Ejemplo con break (detener en 5):");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // continue: salta a la siguiente iteración
        System.out.println("Ejemplo con continue (saltar números pares):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
