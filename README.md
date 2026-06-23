# 🛒 Tarea #4 - Informe de Inspección de Código Fuente

**Etapa 1: Construcción**

## 📲 Descripción

Este proyecto consiste en la **inspección y corrección** de una aplicación de **Punto de Venta (POS)** construida con **JavaFX** y respaldada por una base de datos **PostgreSQL**. La aplicación adjunta incluye fallas intencionales (sintácticas y lógicas) que deben identificarse, documentarse y corregirse para devolver el sistema a pleno funcionamiento.

El trabajo incluye además la entrega de **casos de prueba unitaria** que validan las reglas de negocio y el acceso a datos del producto.

Es la **Tarea 4** de la materia de **Administración de Proyectos de Software**, impartida por el profesor **Orison Soto**.

✨ Funcionalidades del POS:

- ✅ **Login y registro** – Autenticación de usuarios y alta de cuentas nuevas.
- ✅ **Gestión de productos** – Consulta del catálogo con categorías y marcas desde PostgreSQL.
- ✅ **Validaciones de entrada** – Reglas para campos vacíos, longitud, correo, contraseñas, solo letras y solo números.
- ✅ **Navegación por pantallas** – Framework de vistas FXML (`Login`, `Registro`, `Contenido`, `Producto`).
- ✅ **Conexión JDBC** – Acceso a la base `ventas` mediante el driver PostgreSQL.

## 📦 Entregables

| Entregable | Descripción |
|------------|-------------|
| **Proyecto en funcionamiento** | Aplicación JavaFX corregida y ejecutable con PostgreSQL local. |
| **Plantilla V&V** | Completar únicamente los puntos que correspondan (ver carpeta `verif/` en el repositorio padre). |
| **Informe de inspección** | Documento con errores identificados (sintácticos/lógicos) y la solución aplicada a cada uno. |
| **Casos de prueba unitaria** | Suite JUnit 5 en `test/screensframework/` (`ValidacionesTest`, `DBConnectionTest`). |

## 🗂️ Estructura del proyecto

| Ruta | Descripción |
|------|-------------|
| `src/screensframework/ScreensFramework.java` | Punto de entrada JavaFX; carga la pantalla de login. |
| `src/screensframework/ScreensController.java` | Controlador de navegación entre pantallas FXML. |
| `src/screensframework/LoginController.java` | Lógica de autenticación. |
| `src/screensframework/RegistroController.java` | Lógica de registro de usuarios. |
| `src/screensframework/ContenidoController.java` | Pantalla principal tras el login. |
| `src/screensframework/ProductoController.java` | Consulta y gestión del catálogo de productos. |
| `src/screensframework/Validaciones.java` | Reglas de validación de formularios (correo, vacíos, longitud, etc.). |
| `src/screensframework/ControlesBasicos.java` | Utilidades compartidas de la interfaz. |
| `src/screensframework/DBConnect/DBConnection.java` | Conexión JDBC a PostgreSQL (`ventas`). |
| `src/screensframework/*.fxml` | Definición de vistas (`Login`, `Registro`, `Contenido`, `Producto`). |
| `src/img_css/estilo1.css` | Hoja de estilos de la aplicación. |
| `librerias/` | Dependencias externas (driver PostgreSQL, commons-codec). |
| `test/screensframework/ValidacionesTest.java` | Pruebas unitarias de validaciones (JUnit 5). |
| `test/screensframework/DBConnectionTest.java` | Pruebas de integración con la base `ventas`. |
| `run.ps1` / `run.bat` | Scripts para compilar y ejecutar la aplicación en Windows. |
| `nbproject/` / `build.xml` | Configuración del proyecto NetBeans / Ant. |

## 👤 Autor

- **Nombre:** Christian Gil
- **Matrícula:** 2012-1036

## 🚀 Instrucciones de uso

### Requisitos previos

- **JDK 8** (JavaFX incluido en el JDK; el proyecto apunta a `jdk1.8.0_202`).
- **PostgreSQL** en ejecución con la base de datos **`ventas`** restaurada desde el script de backup adjunto por el profesor.
- Credenciales y puerto configurados en `DBConnection.java` (por defecto: usuario `postgres`, base `ventas`).

### 1. Restaurar la base de datos

Restaura el backup de PostgreSQL en tu ambiente local y verifica que existan las tablas `usuarios`, `producto`, `categoria` y `marca`.

Ajusta, si es necesario, la URL, usuario y contraseña en:

```
src/screensframework/DBConnect/DBConnection.java
```

### 2. Ejecutar la aplicación

**Opción A – Script (recomendado en Windows):**

```powershell
.\run.bat
```

o directamente:

```powershell
.\run.ps1
```

**Opción B – NetBeans:**

Abre el proyecto y ejecuta la clase principal `screensframework.ScreensFramework`.

**Opción C – VS Code:**

Usa la tarea `compile-javafx` y luego ejecuta `screensframework.ScreensFramework` con el classpath de `build/classes` y las JAR en `librerias/`.

### 3. Ejecutar pruebas unitarias

Desde NetBeans: clic derecho en la carpeta **Test Packages** → **Test All**.

Con JUnit 5 desde línea de comandos (requiere JUnit en el classpath):

```powershell
# Compilar fuentes y tests, luego ejecutar la suite
javac -encoding UTF-8 -cp "librerias\postgresql-42.7.7.jar;librerias\commons-codec-1.7.jar;build\classes" -d build\test\classes test\screensframework\*.java
```

> Las pruebas de `DBConnectionTest` se **omiten automáticamente** si PostgreSQL o la base `ventas` no están disponibles.

## 🛠️ Tecnologías utilizadas

- **Java 8** – Lenguaje y plataforma de ejecución.
- **JavaFX** – Interfaz gráfica de usuario (FXML + controladores).
- **PostgreSQL** – Motor de base de datos relacional.
- **JDBC (postgresql-42.7.7.jar)** – Conexión a la base `ventas`.
- **JUnit 5** – Framework de pruebas unitarias e integración.
- **NetBeans / Ant** – Entorno y sistema de build del proyecto.

## 🔍 Alcance de la inspección

Durante la inspección individual del código fuente se buscan y corrigen, entre otros:

- Errores **sintácticos** (compilación, referencias incorrectas, FXML mal formado).
- Errores **lógicos** (validaciones incorrectas, consultas SQL erróneas, flujos de pantalla rotos).
- Inconsistencias entre capas (controladores, validaciones y acceso a datos).

Cada hallazgo debe quedar registrado en el **informe de inspección** con: descripción del error, archivo afectado, causa y solución aplicada.

## 🙏 Créditos

Esta tarea fue desarrollada como parte de la materia de **Administración de Proyectos de Software**, impartida por el profesor **Orison Soto**.

La aplicación base de Punto de Venta fue provista como material de la asignatura para fines de inspección y verificación (V&V).

## 📄 Licencia

Este proyecto se distribuye bajo la licencia MIT, lo que significa que puedes utilizarlo, modificarlo y distribuirlo libremente.
