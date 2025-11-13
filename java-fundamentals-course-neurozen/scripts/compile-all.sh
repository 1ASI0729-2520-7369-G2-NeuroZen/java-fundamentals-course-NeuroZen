#!/bin/bash

# Script para compilar todos los archivos Java del repositorio
# Curso Java - NeuroZen

echo "=========================================="
echo "  Compilando archivos Java"
echo "  Curso Java - NeuroZen"
echo "=========================================="
echo ""

# Colores para output
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Contador de éxitos y errores
success_count=0
error_count=0

# Función para compilar archivos en un directorio
compile_directory() {
    local dir=$1
    echo -e "${YELLOW}Compilando archivos en: $dir${NC}"
    
    if [ -d "$dir" ]; then
        cd "$dir" || return
        
        # Buscar todos los archivos .java
        for file in *.java; do
            if [ -f "$file" ]; then
                echo -n "  Compilando $file... "
                
                if javac "$file" 2>/dev/null; then
                    echo -e "${GREEN}✓${NC}"
                    ((success_count++))
                else
                    echo -e "${RED}✗${NC}"
                    ((error_count++))
                fi
            fi
        done
        
        cd - > /dev/null || return
    else
        echo -e "${RED}Directorio no encontrado: $dir${NC}"
    fi
    echo ""
}

# Navegar al directorio raíz del proyecto
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"
cd "$PROJECT_ROOT" || exit

# Compilar ejemplos completados
echo "=== COMPILANDO EJEMPLOS COMPLETADOS ==="
echo ""

for session_dir in completed-examples/sesion*; do
    if [ -d "$session_dir" ]; then
        compile_directory "$session_dir"
    fi
done

# Compilar archivos starter (pueden tener errores intencionales)
echo "=== COMPILANDO ARCHIVOS STARTER (puede haber errores intencionales) ==="
echo ""

for session_dir in starter-files/sesion*; do
    if [ -d "$session_dir" ]; then
        compile_directory "$session_dir"
    fi
done

# Resumen
echo "=========================================="
echo "  Resumen de Compilación"
echo "=========================================="
echo -e "Compilaciones exitosas: ${GREEN}$success_count${NC}"
echo -e "Compilaciones fallidas: ${RED}$error_count${NC}"
echo ""

if [ $error_count -eq 0 ]; then
    echo -e "${GREEN}¡Todas las compilaciones exitosas! ✓${NC}"
else
    echo -e "${YELLOW}Nota: Los archivos en starter-files/ pueden tener espacios en blanco intencionales para que los estudiantes los completen.${NC}"
fi

echo ""
echo "Los archivos .class generados están en sus respectivos directorios."
