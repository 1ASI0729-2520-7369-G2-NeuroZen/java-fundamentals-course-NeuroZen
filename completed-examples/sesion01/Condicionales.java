/**
 * Sesión 1 - Ejercicio 4: Estructuras Condicionales (SOLUCIÓN)
 * 
 * Objetivo: Aprender a usar if, else if, else para tomar decisiones.
 */

public class Condicionales {
    
    public static void main(String[] args) {
        
        System.out.println("=== EJERCICIO 1: POSITIVO, NEGATIVO O CERO ===");
        int numero = 10;
        
        if (numero > 0) {
            System.out.println(numero + " es positivo");
        } else if (numero < 0) {
            System.out.println(numero + " es negativo");
        } else {
            System.out.println("El número es cero");
        }
        
        
        System.out.println("\n=== EJERCICIO 2: MAYOR DE EDAD ===");
        int edad = 16;
        
        if (edad >= 18) {
            System.out.println("Mayor de edad");
        } else {
            System.out.println("Menor de edad");
            System.out.println("Te faltan " + (18 - edad) + " años para ser mayor de edad");
        }
        
        
        System.out.println("\n=== EJERCICIO 3: CLASIFICAR NOTA ===");
        int nota = 85;
        
        if (nota >= 90 && nota <= 100) {
            System.out.println("Calificación: A - Excelente");
        } else if (nota >= 80 && nota < 90) {
            System.out.println("Calificación: B - Muy Bueno");
        } else if (nota >= 70 && nota < 80) {
            System.out.println("Calificación: C - Bueno");
        } else if (nota >= 60 && nota < 70) {
            System.out.println("Calificación: D - Suficiente");
        } else if (nota >= 0 && nota < 60) {
            System.out.println("Calificación: F - Reprobado");
        } else {
            System.out.println("Nota inválida");
        }
        
        
        System.out.println("\n=== EJERCICIO 4: PAR O IMPAR ===");
        int num = 7;
        
        if (num % 2 == 0) {
            System.out.println(num + " es par");
        } else {
            System.out.println(num + " es impar");
        }
        
        
        System.out.println("\n=== EJERCICIO ADICIONAL: CALCULADORA SIMPLE ===");
        int a = 10;
        int b = 5;
        String operacion = "suma";
        int resultado = 0;
        
        if (operacion.equals("suma")) {
            resultado = a + b;
            System.out.println(a + " + " + b + " = " + resultado);
        } else if (operacion.equals("resta")) {
            resultado = a - b;
            System.out.println(a + " - " + b + " = " + resultado);
        } else if (operacion.equals("multiplicacion")) {
            resultado = a * b;
            System.out.println(a + " * " + b + " = " + resultado);
        } else if (operacion.equals("division")) {
            if (b != 0) {
                resultado = a / b;
                System.out.println(a + " / " + b + " = " + resultado);
            } else {
                System.out.println("Error: No se puede dividir por cero");
            }
        } else {
            System.out.println("Operación no reconocida");
        }
        
        
        // Ejemplo adicional: Uso de switch
        System.out.println("\n=== EJEMPLO CON SWITCH ===");
        int dia = 3;
        String nombreDia;
        
        switch (dia) {
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miércoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            case 6:
                nombreDia = "Sábado";
                break;
            case 7:
                nombreDia = "Domingo";
                break;
            default:
                nombreDia = "Día inválido";
        }
        
        System.out.println("El día " + dia + " es: " + nombreDia);
        
        
        // Operador ternario (forma compacta de if-else)
        System.out.println("\n=== OPERADOR TERNARIO ===");
        int edad2 = 20;
        String mensaje = (edad2 >= 18) ? "Puede votar" : "No puede votar";
        System.out.println(mensaje);
    }
}
