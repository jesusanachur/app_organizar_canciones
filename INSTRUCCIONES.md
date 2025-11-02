# 📖 Instrucciones de Ejecución

## ✅ Requisitos Previos

Antes de ejecutar la aplicación, asegúrate de tener instalado:

1. **Java JDK 17 o superior**
   - Descarga: https://www.oracle.com/java/technologies/downloads/
   - Verifica la instalación: `java -version`

2. **Maven 3.6 o superior**
   - Descarga: https://maven.apache.org/download.cgi
   - Verifica la instalación: `mvn -version`

## 🚀 Pasos para Ejecutar

### Opción 1: Desde la línea de comandos

1. Abre PowerShell o CMD
2. Navega a la carpeta del proyecto:
   ```powershell
   cd "C:\Users\DELL\Desktop\appOrganizacion de canciones"
   ```

3. Compila el proyecto:
   ```powershell
   mvn clean install
   ```

4. Ejecuta la aplicación:
   ```powershell
   mvn javafx:run
   ```

### Opción 2: Desde un IDE (IntelliJ IDEA / Eclipse / NetBeans)

1. Abre el IDE
2. Importa el proyecto como "Maven Project"
3. Espera a que Maven descargue las dependencias
4. Ejecuta la clase `Main.java` (ubicada en `src/main/java/com/musicapp/Main.java`)

## 📝 Uso de la Aplicación

### Agregar una Canción
1. Haz clic en el botón **"+ Nueva Canción"**
2. Completa los campos obligatorios:
   - Título
   - Artista (si no existe, créalo con el botón "+")
   - Género
3. Opcionalmente completa: Álbum, Año, Duración, Calificación, Archivo
4. Haz clic en **"💾 Guardar"**

### Agregar un Artista
1. Haz clic en el botón **"+ Nuevo Artista"**
2. Ingresa el nombre del artista
3. Haz clic en **"OK"**

### Buscar Canciones
1. Escribe en el campo de búsqueda (busca por título, artista o álbum)
2. Haz clic en **"Buscar"** o presiona Enter
3. Para ver todas las canciones nuevamente, haz clic en **"Limpiar"**

### Editar una Canción
- **Opción 1**: Selecciona una canción y haz clic en **"✏️ Editar"**
- **Opción 2**: Haz doble clic sobre una canción en la tabla

### Eliminar una Canción
1. Selecciona una canción de la tabla
2. Haz clic en **"🗑️ Eliminar"**
3. Confirma la eliminación

### Actualizar la Lista
- Haz clic en **"🔄 Actualizar"** para recargar todas las canciones

## 🗄️ Base de Datos

La aplicación crea automáticamente un archivo `musicapp.db` en la carpeta del proyecto. Este archivo contiene toda tu biblioteca musical.

**Importante**: No elimines este archivo o perderás todos tus datos.

## 🎨 Características Implementadas

✅ **Sprint 1-7 Completados**:
- Configuración del proyecto con Maven
- Modelo de datos (Canción, Artista, Álbum)
- Base de datos SQLite con tablas relacionadas
- Capa de acceso a datos (DAO Pattern)
- Interfaz gráfica moderna con JavaFX
- CRUD completo (Crear, Leer, Actualizar, Eliminar)
- Búsqueda y filtrado de canciones
- Validaciones de formularios
- Diseño responsive y atractivo

## 🐛 Solución de Problemas

### Error: "No se encuentra Java"
- Asegúrate de tener Java 17+ instalado
- Verifica que la variable de entorno JAVA_HOME esté configurada

### Error: "No se encuentra Maven"
- Instala Maven y agrégalo al PATH del sistema
- Reinicia la terminal después de la instalación

### Error al ejecutar: "module not found"
- Ejecuta `mvn clean install` nuevamente
- Verifica que todas las dependencias se hayan descargado correctamente

### La aplicación no inicia
- Verifica que no haya otro proceso usando el puerto
- Revisa los logs en la consola para más detalles

## 📧 Soporte

Si encuentras algún problema, revisa:
1. Los logs en la consola
2. El archivo `musicapp.db` existe en la carpeta del proyecto
3. Las dependencias de Maven se descargaron correctamente

## 🎯 Próximas Mejoras Sugeridas

- Reproducción de audio
- Importación masiva de canciones
- Exportación de biblioteca a CSV/JSON
- Estadísticas y gráficos
- Listas de reproducción personalizadas
- Integración con servicios de música online
- Modo oscuro
