#!/bin/bash

# Script de configuración del entorno para el curso Java - NeuroZen
# Este script verifica los prerequisitos y configura el entorno de desarrollo

echo "=========================================="
echo "  Java Fundamentals Course - NeuroZen"
echo "  Script de Configuración"
echo "=========================================="
echo ""

# Verificar Java
echo "Verificando instalación de Java..."
if command -v java &> /dev/null; then
    java -version
    echo "✓ Java está instalado"
else
    echo "✗ Java NO está instalado"
    echo "Por favor, instala Java JDK 17 o superior desde:"
    echo "  - https://www.oracle.com/java/technologies/downloads/"
    echo "  - https://adoptium.net/"
    exit 1
fi

echo ""

# Verificar compilador Java
echo "Verificando compilador de Java (javac)..."
if command -v javac &> /dev/null; then
    javac -version
    echo "✓ javac está instalado"
else
    echo "✗ javac NO está instalado"
    echo "Por favor, instala el JDK completo"
    exit 1
fi

echo ""

# Verificar Git
echo "Verificando instalación de Git..."
if command -v git &> /dev/null; then
    git --version
    echo "✓ Git está instalado"
else
    echo "⚠ Git NO está instalado (opcional pero recomendado)"
fi

echo ""

# Crear directorios necesarios si no existen
echo "Verificando estructura de directorios..."
mkdir -p starter-files completed-examples scripts resources/cheatsheets resources/slides

echo "✓ Directorios verificados"
echo ""

# Resumen
echo "=========================================="
echo "  Configuración Completada"
echo "=========================================="
echo ""
echo "Próximos pasos:"
echo "1. Navega a starter-files/sesion01/"
echo "2. Abre los archivos .java en tu editor favorito"
echo "3. Compila con: javac NombreArchivo.java"
echo "4. Ejecuta con: java NombreArchivo"
echo ""
echo "Para compilar todos los ejemplos, ejecuta:"
echo "  ./scripts/compile-all.sh"
echo ""
echo "¡Éxito en tu aprendizaje de Java! 🚀"
