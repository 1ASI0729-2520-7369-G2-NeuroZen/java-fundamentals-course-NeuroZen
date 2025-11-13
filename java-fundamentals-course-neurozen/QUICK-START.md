# 🚀 Guía de Inicio Rápido - Curso Java NeuroZen

## 📦 Lo que has recibido

Has recibido el repositorio completo **java-fundamentals-course-neurozen** con todos los archivos necesarios para tu proyecto de curso de Java.

---

## 📂 Contenido del Repositorio

```
java-fundamentals-course-neurozen/
├── README.md                    # Documentación principal del repositorio
├── COURSE-GUIDE.md             # Guía completa del curso con enlaces
├── TEAM-SUMMARY.md             # Resumen de elaboración del equipo
├── LICENSE                     # Licencia MIT
├── .gitignore                  # Archivos ignorados por Git
│
├── starter-files/              # Archivos iniciales para prácticas
│   └── sesion01/              # (Expandir para más sesiones)
│       ├── README.md
│       ├── HolaMundo.java
│       ├── Variables.java
│       ├── Condicionales.java
│       └── Bucles.java
│
├── completed-examples/         # Soluciones completas
│   └── sesion01/
│       ├── HolaMundo.java
│       ├── Variables.java
│       ├── Condicionales.java
│       └── Bucles.java
│
├── scripts/                   # Scripts de automatización
│   ├── setup.sh              # Configuración del entorno
│   └── compile-all.sh        # Compilar todos los archivos
│
└── resources/                # Recursos adicionales
    ├── cheatsheets/         # Hojas de referencia
    │   └── java-basics.md
    └── slides/              # (Para agregar presentaciones)
```

---

## 🎯 Pasos para Subir a GitHub

### 1. Crear el Repositorio en GitHub

1. Ve a https://github.com/new
2. Nombre del repositorio: `java-fundamentals-course-neurozen`
3. Descripción: "Curso completo de Java - Fundamentos y POO | Equipo NeuroZen"
4. Marca como **Público**
5. **NO** inicialices con README (ya lo tienes)
6. Haz clic en "Create repository"

### 2. Subir el Código (desde tu terminal)

```bash
# Navegar a la carpeta del proyecto
cd java-fundamentals-course-neurozen

# Inicializar Git (si no está inicializado)
git init

# Agregar todos los archivos
git add .

# Hacer el primer commit
git commit -m "Initial commit: Curso Java NeuroZen completo"

# Conectar con tu repositorio de GitHub
git remote add origin https://github.com/TU-USUARIO/java-fundamentals-course-neurozen.git

# Subir el código
git push -u origin main
```

---

## ✏️ Tareas Pendientes (Personalización)

### Antes de subir a GitHub, actualiza:

#### 1. README.md
- [ ] Línea 103-106: Agregar nombres de los integrantes del equipo
- [ ] Línea 114: Actualizar email del equipo
- [ ] Línea 9: Ajustar el link del badge si es necesario

#### 2. COURSE-GUIDE.md
- [ ] Insertar enlaces reales de videos de YouTube cuando los grabes
- [ ] Actualizar enlaces de Replit cuando los crees
- [ ] Sección "Integrantes" (línea ~260): Agregar nombres reales

#### 3. TEAM-SUMMARY.md
- [ ] Tabla de integrantes (línea 16): Completar con nombres reales y roles
- [ ] Sección de contacto (línea 265): Agregar emails y perfiles reales

#### 4. Grabar Videos (opcional pero recomendado)
- [ ] Grabar sesión 1
- [ ] Grabar sesión 2
- [ ] Grabar sesión 3
- [ ] Grabar sesión 4
- [ ] Grabar sesión 5
- [ ] Subir a YouTube
- [ ] Actualizar enlaces en COURSE-GUIDE.md

---

## 🎥 Cómo Crear los Videos (Sugerencias)

### Herramientas Recomendadas:
- **OBS Studio** (gratuito) - Para grabar pantalla
- **Loom** - Para grabaciones rápidas
- **Zoom** - Si graban en equipo

### Estructura de Video Sugerida:
1. **Intro** (30 seg): Presentación del tema
2. **Teoría** (5-8 min): Explicar conceptos
3. **Demo en Vivo** (10-15 min): Escribir código en vivo
4. **Ejercicios** (3-5 min): Explicar ejercicios para practicar
5. **Cierre** (1 min): Resumen y próxima sesión

---

## 🌐 Configurar Editores Online (Replit)

### Opción 1: Replit (Recomendado)

1. Ve a https://replit.com
2. Crea una cuenta (gratuita)
3. Por cada sesión:
   - Click en "Create Repl"
   - Selecciona "Java"
   - Nombra como: "neurozen-sesion01-variables"
   - Copia el código del archivo starter
   - Haz el repl público
   - Copia el link y actualízalo en COURSE-GUIDE.md

### Opción 2: OnlineGDB

1. Ve a https://www.onlinegdb.com/online_java_compiler
2. Pega tu código
3. Usa el link directo en tu documentación

---

## 📋 Checklist Final

### Antes de Entregar:

- [ ] Todos los archivos .java compilan sin errores
- [ ] README.md está completo y personalizado
- [ ] COURSE-GUIDE.md tiene toda la información
- [ ] TEAM-SUMMARY.md refleja el trabajo del equipo
- [ ] Los nombres de todos los integrantes están actualizados
- [ ] El repositorio está subido a GitHub
- [ ] El repositorio es público
- [ ] Has probado que los scripts funcionan
- [ ] Has compilado los ejemplos al menos una vez

### Opcional pero Impresionante:

- [ ] Videos grabados y subidos
- [ ] Enlaces a Replit funcionando
- [ ] GitHub Pages activado con documentación
- [ ] Issues y Projects configurados en GitHub
- [ ] Wiki del repositorio con información adicional

---

## 🎓 Cómo Usar el Material del Curso

### Para Presentar:

1. Muestra el README.md - da una visión general profesional
2. Navega por la estructura de carpetas
3. Demuestra un ejemplo ejecutándolo en vivo
4. Muestra los scripts de automatización
5. Explica el COURSE-GUIDE.md como tu "sílabo"

### Para Estudiantes:

1. Clonen el repositorio
2. Ejecuten `./scripts/setup.sh` para verificar su entorno
3. Comiencen con `starter-files/sesion01/`
4. Usen `completed-examples/` solo como referencia

---

## 🆘 Solución de Problemas Comunes

### "Permission denied" al ejecutar scripts

```bash
chmod +x scripts/*.sh
```

### Error al compilar Java

```bash
# Verificar que Java está instalado
java -version
javac -version

# Si no está instalado, descargar de:
# https://www.oracle.com/java/technologies/downloads/
```

### Git no reconoce cambios

```bash
# Ver estado
git status

# Si hay problemas, forzar add
git add -A
```

---

## 💡 Consejos para la Presentación

1. **Demuestra el valor**: Compila un ejemplo en vivo
2. **Muestra la organización**: La estructura del repo es profesional
3. **Destaca la documentación**: Es completa y clara
4. **Menciona el trabajo en equipo**: Usa TEAM-SUMMARY.md
5. **Sé honesto**: Si no terminaste videos, explica el plan

---

## 📞 Contacto y Soporte

Si tienes dudas sobre cómo usar este material:

1. Revisa los archivos README de cada carpeta
2. Consulta el COURSE-GUIDE.md para detalles del curso
3. Lee el TEAM-SUMMARY.md para entender la metodología

---

## 🌟 ¡Última Recomendación!

Este repositorio es **tu portafolio**. Asegúrate de que:
- Esté completo y sin errores
- La documentación sea clara
- Los nombres estén actualizados
- El repositorio sea público para que lo puedan ver

**¡Mucha suerte con tu proyecto! 🚀**

---

Creado por **Equipo NeuroZen** | Noviembre 2025
