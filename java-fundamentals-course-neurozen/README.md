# 🎓 Java Fundamentals Course - NeuroZen

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Status](https://img.shields.io/badge/Status-Active-success)

## 📋 Descripción del Curso

Curso completo de **Programación en Java: Fundamentos y Programación Orientada a Objetos** diseñado por el equipo **NeuroZen**. Este curso proporciona una introducción práctica y profesional a Java, uno de los lenguajes más utilizados en la industria del software.

### 🎯 Características del Curso
- ✅ **5 Sesiones** estructuradas progresivamente
- ✅ **Nivel Principiante** - No requiere experiencia previa
- ✅ **Modalidad Teórico-Práctica** con código ejecutable
- ✅ **Proyectos Reales** aplicados a la industria
- ✅ **Mejores Prácticas** profesionales desde el inicio

---

## 🗂️ Estructura del Repositorio

```
java-fundamentals-course-neurozen/
├── README.md                          # Este archivo
├── COURSE-GUIDE.md                    # Guía completa del curso con enlaces
├── starter-files/                     # Archivos base para las prácticas
│   ├── sesion01/
│   ├── sesion02/
│   ├── sesion03/
│   ├── sesion04/
│   └── sesion05/
├── completed-examples/                # Ejemplos completados de referencia
│   ├── sesion01/
│   ├── sesion02/
│   ├── sesion03/
│   ├── sesion04/
│   └── sesion05/
├── scripts/                          # Scripts útiles para el curso
│   ├── setup.sh
│   └── compile-all.sh
└── resources/                        # Recursos adicionales
    ├── cheatsheets/
    └── slides/
```

---

## 🚀 Configuración Inicial

### Prerrequisitos

Antes de comenzar, asegúrate de tener instalado:

1. **Java Development Kit (JDK) 17 o superior**
   ```bash
   # Verificar instalación
   java -version
   javac -version
   ```

2. **Git** (para clonar el repositorio)
   ```bash
   git --version
   ```

3. **Editor de código recomendado:**
   - [Visual Studio Code](https://code.visualstudio.com/) con la extensión "Extension Pack for Java"
   - [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/)
   - [Eclipse IDE](https://www.eclipse.org/downloads/)

### Instalación de Java JDK

#### Windows:
1. Descarga el JDK desde [Oracle](https://www.oracle.com/java/technologies/downloads/) o [Adoptium](https://adoptium.net/)
2. Ejecuta el instalador
3. Configura la variable de entorno `JAVA_HOME`

#### macOS:
```bash
brew install openjdk@17
```

#### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

### Clonar el Repositorio

```bash
# Clonar el repositorio
git clone https://github.com/tu-usuario/java-fundamentals-course-neurozen.git

# Navegar al directorio
cd java-fundamentals-course-neurozen

# Dar permisos de ejecución a los scripts (Linux/macOS)
chmod +x scripts/*.sh
```

---

## 📚 Contenido del Curso

### **Sesión 1: Fundamentos de Java y Estructuras de Control**
- Introducción a Java
- Variables y tipos de datos
- Operadores
- Estructuras condicionales (if-else)
- Bucles (for, while, do-while)

### **Sesión 2: Métodos e Introducción a la POO**
- Creación de métodos
- Parámetros y valores de retorno
- Introducción a Clases y Objetos
- Constructores
- Palabra clave `this`

### **Sesión 3: Encapsulación y Estructuras de Datos**
- Modificadores de acceso (private, public)
- Getters y Setters
- Validación de datos
- Encapsulación correcta

### **Sesión 4: Proyecto Integrador - Aplicación POO**
- ArrayList y colecciones
- Manipulación avanzada de cadenas
- Streams y programación funcional
- Proyecto: Sistema de Playlist Musical

### **Sesión 5: Mejores Prácticas y Errores Comunes**
- Convenciones de nomenclatura
- Código limpio
- Errores comunes y cómo evitarlos
- Buenas prácticas profesionales

---

## 💻 Cómo Usar Este Repositorio

### 1. Para Estudiantes

#### Opción A: Desarrollo Local
```bash
# Navegar a la sesión correspondiente
cd starter-files/sesion01

# Compilar el código
javac *.java

# Ejecutar el programa
java NombreDelArchivo
```

#### Opción B: Editores en Línea
Para cada sesión, puedes usar editores en línea (ver enlaces en `COURSE-GUIDE.md`):
- [Replit](https://replit.com/)
- [OnlineGDB](https://www.onlinegdb.com/online_java_compiler)
- [JDoodle](https://www.jdoodle.com/online-java-compiler)

### 2. Para Instructores

```bash
# Compilar todos los ejemplos
./scripts/compile-all.sh

# Ver ejemplos completados
cd completed-examples/sesion01
```

---

## 🛠️ Scripts Disponibles

### `setup.sh`
Configura el entorno de desarrollo automáticamente.
```bash
./scripts/setup.sh
```

### `compile-all.sh`
Compila todos los archivos Java del repositorio.
```bash
./scripts/compile-all.sh
```

---

## 🎥 Enlaces a Videos del Curso

### Videos Disponibles:
- **Sesión 1**: [Fundamentos de Java y Estructuras de Control](https://youtu.be/agZxyjDHBOk) ✅

Todos los videos están disponibles en YouTube. Consulta la [Guía Completa del Curso](COURSE-GUIDE.md) para acceder a los enlaces directos de cada sesión.

---

## 👥 Equipo NeuroZen

Este curso fue desarrollado por el equipo **NeuroZen** como parte del curso de Ingeniería de Software.

### Integrantes:
- [Nombre del integrante 1] - Desarrollador
- [Nombre del integrante 2] - Desarrollador
- [Nombre del integrante 3] - Desarrollador
- [Nombre del integrante 4] - Desarrollador

### Metodología de Trabajo:
- Reuniones semanales de planificación
- Desarrollo colaborativo usando Git/GitHub
- Revisión de código por pares
- Documentación continua

---

## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

---

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

---

## 📞 Contacto

**Equipo NeuroZen**
- 📧 Email: neurozen@example.com
- 🌐 Website: [En construcción]

---

## ⭐ Agradecimientos

Agradecemos a:
- Universidad Peruana de Ciencias Aplicadas (UPC)
- Profesores del curso de Ingeniería de Software
- Comunidad de desarrolladores Java

---

**¡Éxito en tu aprendizaje de Java! 🚀**

---

*Última actualización: Noviembre 2025*
