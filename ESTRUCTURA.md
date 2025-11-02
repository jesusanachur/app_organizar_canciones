# 📁 Estructura del Proyecto

```
appOrganizacion de canciones/
│
├── 📄 pom.xml                          # Configuración de Maven y dependencias
├── 📄 README.md                        # Documentación del proyecto
├── 📄 INSTRUCCIONES.md                 # Guía de instalación y uso
├── 📄 ESTRUCTURA.md                    # Este archivo
├── 📄 .gitignore                       # Archivos ignorados por Git
│
├── 📂 src/
│   └── 📂 main/
│       ├── 📂 java/
│       │   ├── 📄 module-info.java     # Configuración del módulo Java
│       │   └── 📂 com/
│       │       └── 📂 musicapp/
│       │           ├── 📄 Main.java    # Clase principal de la aplicación
│       │           │
│       │           ├── 📂 model/       # Modelos de datos
│       │           │   ├── 📄 Cancion.java
│       │           │   ├── 📄 Artista.java
│       │           │   └── 📄 Album.java
│       │           │
│       │           ├── 📂 dao/         # Capa de acceso a datos
│       │           │   ├── 📄 CancionDAO.java
│       │           │   └── 📄 ArtistaDAO.java
│       │           │
│       │           ├── 📂 controller/  # Controladores JavaFX
│       │           │   ├── 📄 MainController.java
│       │           │   └── 📄 CancionDialogController.java
│       │           │
│       │           └── 📂 util/        # Utilidades
│       │               └── 📄 DatabaseManager.java
│       │
│       └── 📂 resources/
│           ├── 📂 fxml/                # Archivos de interfaz
│           │   ├── 📄 MainView.fxml
│           │   └── 📄 CancionDialog.fxml
│           │
│           ├── 📂 css/                 # Estilos
│           │   └── 📄 styles.css
│           │
│           └── 📂 images/              # Imágenes (vacío por ahora)
│
└── 📂 target/                          # Archivos compilados (generado por Maven)
```

## 📋 Descripción de Componentes

### 🎯 Capa de Modelo (`model/`)
- **Cancion.java**: Representa una canción con todos sus atributos
- **Artista.java**: Representa un artista musical
- **Album.java**: Representa un álbum (preparado para futuras funcionalidades)

### 💾 Capa de Acceso a Datos (`dao/`)
- **CancionDAO.java**: Operaciones CRUD para canciones
- **ArtistaDAO.java**: Operaciones CRUD para artistas
- Implementan el patrón DAO (Data Access Object)

### 🎮 Capa de Controladores (`controller/`)
- **MainController.java**: Controla la ventana principal y la tabla de canciones
- **CancionDialogController.java**: Controla el diálogo de agregar/editar canciones

### 🛠️ Utilidades (`util/`)
- **DatabaseManager.java**: Gestiona la conexión y creación de la base de datos SQLite

### 🎨 Recursos (`resources/`)
- **fxml/**: Archivos XML que definen la estructura de la interfaz gráfica
- **css/**: Hojas de estilo para personalizar la apariencia
- **images/**: Carpeta para imágenes (logos, iconos, etc.)

## 🗄️ Base de Datos

La aplicación crea automáticamente un archivo `musicapp.db` con las siguientes tablas:

### Tabla: `artistas`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | INTEGER | Clave primaria |
| nombre | TEXT | Nombre del artista (único) |
| pais | TEXT | País de origen |
| biografia | TEXT | Biografía |
| fecha_creacion | TIMESTAMP | Fecha de creación |

### Tabla: `albumes`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | INTEGER | Clave primaria |
| titulo | TEXT | Título del álbum |
| artista_id | INTEGER | FK a artistas |
| anio | INTEGER | Año de lanzamiento |
| genero | TEXT | Género musical |
| portada_url | TEXT | URL de la portada |
| fecha_creacion | TIMESTAMP | Fecha de creación |

### Tabla: `canciones`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | INTEGER | Clave primaria |
| titulo | TEXT | Título de la canción |
| artista_id | INTEGER | FK a artistas |
| album_id | INTEGER | FK a albumes |
| duracion | INTEGER | Duración en segundos |
| genero | TEXT | Género musical |
| anio | INTEGER | Año de lanzamiento |
| ruta_archivo | TEXT | Ruta del archivo de audio |
| calificacion | INTEGER | Calificación (0-5) |
| reproducciones | INTEGER | Contador de reproducciones |
| fecha_agregada | TIMESTAMP | Fecha de agregado |

## 🔄 Flujo de la Aplicación

1. **Inicio**: `Main.java` → Inicializa la BD → Carga `MainView.fxml`
2. **Vista Principal**: `MainController.java` → Carga canciones → Muestra tabla
3. **Agregar Canción**: Click botón → Abre `CancionDialog.fxml` → `CancionDialogController.java`
4. **Guardar**: Validación → `CancionDAO.insertar()` → Actualiza tabla
5. **Búsqueda**: Texto → `CancionDAO.buscar()` → Filtra resultados
6. **Editar**: Doble click → Carga datos → Muestra diálogo → Actualiza
7. **Eliminar**: Selección → Confirmación → `CancionDAO.eliminar()` → Actualiza

## 🎨 Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación
- **JavaFX 21**: Framework para interfaz gráfica
- **SQLite 3.44**: Base de datos embebida
- **Maven**: Gestión de dependencias y construcción
- **FXML**: Definición declarativa de interfaces
- **CSS**: Estilos personalizados

## 📊 Patrones de Diseño

- **MVC (Model-View-Controller)**: Separación de responsabilidades
- **DAO (Data Access Object)**: Abstracción de acceso a datos
- **Singleton**: DatabaseManager mantiene una única conexión
- **Observer**: JavaFX Observable para actualización de UI

## ✨ Características Destacadas

- ✅ Interfaz moderna y responsive
- ✅ Validación de formularios
- ✅ Búsqueda en tiempo real
- ✅ Confirmaciones para acciones destructivas
- ✅ Mensajes de estado informativos
- ✅ Diseño intuitivo y fácil de usar
- ✅ Base de datos relacional bien estructurada
- ✅ Código limpio y bien documentado
