# ☕ Java Basics Cheat Sheet

## 📌 Estructura Básica de un Programa Java

```java
public class MiPrograma {
    public static void main(String[] args) {
        // Tu código aquí
    }
}
```

---

## 🔤 Tipos de Datos Primitivos

| Tipo | Tamaño | Rango | Ejemplo |
|------|--------|-------|---------|
| `byte` | 8 bits | -128 a 127 | `byte b = 100;` |
| `short` | 16 bits | -32,768 a 32,767 | `short s = 10000;` |
| `int` | 32 bits | -2^31 a 2^31-1 | `int i = 100000;` |
| `long` | 64 bits | -2^63 a 2^63-1 | `long l = 100000L;` |
| `float` | 32 bits | ~6-7 dígitos decimales | `float f = 3.14f;` |
| `double` | 64 bits | ~15 dígitos decimales | `double d = 3.14;` |
| `boolean` | 1 bit | true o false | `boolean b = true;` |
| `char` | 16 bits | 0 a 65,535 (Unicode) | `char c = 'A';` |

---

## 📝 Declaración de Variables

```java
// Declaración
int edad;

// Inicialización
edad = 25;

// Declaración + Inicialización
int edad = 25;

// Múltiples variables del mismo tipo
int a = 1, b = 2, c = 3;

// Constantes (no pueden cambiar)
final double PI = 3.14159;
```

---

## ➕ Operadores

### Operadores Aritméticos
```java
int a = 10, b = 3;

int suma = a + b;        // 13
int resta = a - b;       // 7
int multiplicacion = a * b;  // 30
int division = a / b;    // 3 (división entera)
int modulo = a % b;      // 1 (resto)

// Incremento y Decremento
a++;  // a = a + 1
a--;  // a = a - 1
++a;  // Pre-incremento
--a;  // Pre-decremento
```

### Operadores de Comparación
```java
a == b   // Igual a
a != b   // Diferente de
a > b    // Mayor que
a < b    // Menor que
a >= b   // Mayor o igual que
a <= b   // Menor o igual que
```

### Operadores Lógicos
```java
&&  // AND lógico
||  // OR lógico
!   // NOT lógico

// Ejemplo
if (edad >= 18 && tieneLicencia) {
    // Puede conducir
}
```

---

## 🔀 Estructuras Condicionales

### If-Else
```java
if (condicion) {
    // código si condición es true
} else if (otraCondicion) {
    // código si otraCondición es true
} else {
    // código si ninguna condición es true
}
```

### Switch
```java
switch (variable) {
    case valor1:
        // código
        break;
    case valor2:
        // código
        break;
    default:
        // código por defecto
}
```

### Operador Ternario
```java
variable = (condicion) ? valorSiTrue : valorSiFalse;

// Ejemplo
String resultado = (edad >= 18) ? "Mayor" : "Menor";
```

---

## 🔁 Bucles

### For
```java
for (inicialización; condición; incremento) {
    // código
}

// Ejemplo
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}
```

### While
```java
while (condición) {
    // código
}

// Ejemplo
int i = 0;
while (i < 10) {
    System.out.println(i);
    i++;
}
```

### Do-While
```java
do {
    // código (se ejecuta al menos una vez)
} while (condición);

// Ejemplo
int i = 0;
do {
    System.out.println(i);
    i++;
} while (i < 10);
```

### For-Each (para arrays y colecciones)
```java
for (tipo elemento : coleccion) {
    // código
}

// Ejemplo
int[] numeros = {1, 2, 3, 4, 5};
for (int num : numeros) {
    System.out.println(num);
}
```

---

## 📊 Arrays

```java
// Declaración
int[] numeros;
String[] nombres;

// Inicialización
numeros = new int[5];  // Array de 5 enteros
nombres = new String[3];  // Array de 3 Strings

// Declaración + Inicialización
int[] numeros = {1, 2, 3, 4, 5};
String[] nombres = {"Ana", "Luis", "María"};

// Acceso a elementos
int primero = numeros[0];  // Primer elemento
numeros[0] = 10;  // Modificar elemento

// Longitud del array
int longitud = numeros.length;

// Recorrer array
for (int i = 0; i < numeros.length; i++) {
    System.out.println(numeros[i]);
}
```

---

## 📝 Strings

```java
// Declaración
String texto = "Hola Mundo";

// Métodos comunes
int longitud = texto.length();              // 10
char caracter = texto.charAt(0);            // 'H'
String mayusculas = texto.toUpperCase();    // "HOLA MUNDO"
String minusculas = texto.toLowerCase();    // "hola mundo"
boolean contiene = texto.contains("Mundo"); // true
String[] partes = texto.split(" ");         // ["Hola", "Mundo"]
String reemplazo = texto.replace("Mundo", "Java"); // "Hola Java"

// Concatenación
String nombre = "Ana";
String saludo = "Hola " + nombre;  // "Hola Ana"

// Comparación (¡IMPORTANTE!)
String a = "Hola";
String b = "Hola";
boolean iguales = a.equals(b);     // true (correcto)
boolean iguales2 = (a == b);       // NO usar para comparar Strings!
```

---

## 🖨️ Input/Output

### Output (Salida)
```java
System.out.print("Texto");     // Sin salto de línea
System.out.println("Texto");   // Con salto de línea
System.out.printf("Formato: %d", 10);  // Salida formateada
```

### Input (Entrada)
```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);

// Leer diferentes tipos
String texto = scanner.nextLine();
int numero = scanner.nextInt();
double decimal = scanner.nextDouble();
boolean booleano = scanner.nextBoolean();

// ¡Importante! Cerrar el scanner
scanner.close();
```

---

## 🏗️ Métodos

```java
// Sin retorno, sin parámetros
public static void saludar() {
    System.out.println("¡Hola!");
}

// Con retorno, con parámetros
public static int sumar(int a, int b) {
    return a + b;
}

// Llamar métodos
saludar();
int resultado = sumar(5, 3);
```

---

## 💬 Comentarios

```java
// Comentario de una línea

/*
 * Comentario
 * de múltiples
 * líneas
 */

/**
 * Comentario de documentación (Javadoc)
 * @param nombre Descripción del parámetro
 * @return Descripción del valor de retorno
 */
```

---

## 🎯 Convenciones de Nomenclatura

```java
// Clases: PascalCase
public class MiClase { }

// Variables y métodos: camelCase
int miVariable = 0;
public void miMetodo() { }

// Constantes: UPPER_CASE
final double PI = 3.14159;

// Paquetes: lowercase
package com.neurozen.proyecto;
```

---

## ⚠️ Errores Comunes

```java
// ❌ INCORRECTO: Comparar Strings con ==
if (texto == "Hola") { }

// ✅ CORRECTO: Usar equals()
if (texto.equals("Hola")) { }

// ❌ INCORRECTO: No inicializar variable
int numero;
System.out.println(numero);  // Error

// ✅ CORRECTO: Inicializar
int numero = 0;
System.out.println(numero);

// ❌ INCORRECTO: División entera inesperada
int resultado = 5 / 2;  // resultado = 2

// ✅ CORRECTO: Usar double
double resultado = 5.0 / 2.0;  // resultado = 2.5
```

---

## 🔧 Compilar y Ejecutar

```bash
# Compilar
javac MiPrograma.java

# Ejecutar
java MiPrograma
```

---

**Equipo NeuroZen** | Curso Java - Fundamentos y POO
