# 🎵 Aplicación de Organización de Canciones

Aplicación de escritorio desarrollada en Java con JavaFX para gestionar tu biblioteca musical.

## 🚀 Tecnologías

- **Java 17**
- **JavaFX 21** - Interfaz gráfica moderna
- **SQLite** - Base de datos local
- **Maven** - Gestión de dependencias

## 📋 Características

- ✅ Agregar, editar y eliminar canciones
- ✅ Organizar por artista, álbum y género
- ✅ Búsqueda y filtrado avanzado
- ✅ Interfaz moderna y fácil de usar
- ✅ Base de datos local (no requiere servidor)

## 🛠️ Requisitos

- Java JDK 17 o superior
- Maven 3.6 o superior

## 📦 Instalación

1. Clona o descarga el proyecto
2. Abre una terminal en la carpeta del proyecto
3. Ejecuta:
```bash
mvn clean install
```

## ▶️ Ejecución

```bash
mvn javafx:run
```

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── musicapp/
│   │           ├── Main.java
│   │           ├── model/          # Entidades (Canción, Artista, Álbum)
│   │           ├── dao/            # Acceso a datos
│   │           ├── controller/     # Controladores JavaFX
│   │           └── util/           # Utilidades (DatabaseManager)
│   └── resources/
│       ├── fxml/                   # Archivos FXML
│       ├── css/                    # Estilos
│       └── images/                 # Imágenes
└── test/
    └── java/                       # Tests unitarios
```

## 📝 Desarrollo por Sprints

- **Sprint 1**: ✅ Configuración inicial
- **Sprint 2**: Modelo de datos y BD
- **Sprint 3**: Capa de acceso a datos
- **Sprint 4**: Interfaz básica
- **Sprint 5**: Funcionalidades CRUD
- **Sprint 6**: Búsqueda y filtrado
- **Sprint 7**: Mejoras UI/UX

## 📄 Licencia

MIT License
