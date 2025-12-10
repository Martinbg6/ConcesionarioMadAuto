PROYECTO_CONCESIONARIO_DE_COCHES_MADAUTO_DAM


Aplicación Android con conexión local a base de datos, sistema de usuarios y CRUD básico.


1. Descripción General:

Este proyecto implementa una aplicación móvil en Android que permite gestionar usuarios, clientes y coches dentro de un concesionario. Incluye:

 * Backend local con SQLite.
 * Sistema de login y mantenimiento de sesión.
 * CRUD básico sobre entidades del sistema.
 * Pantallas navegables y un formulario completamente funcional.


2. Arquitectura General:

 * Base de Datos (Backend Local).

Se implementó un gestor de base de datos mediante (SQLiteOpenHelper), que crea y administra una tabla de usuarios.
Endpoints funcionales implementados desde el punto de vista lógico:

 * registrarUsuario(nombre, password).
 * validarUsuario(nombre, password).

Ambos permiten registrar y autenticar usuarios.


3. Gestión de Sesión:

Mediante la clase (SessionManager), se controla:

 * El estado de sesión del usuario.
 * El almacenamiento persistente del nombre del usuario.
 * El cierre de sesión y limpieza de datos.


4. Modelos de clases:

Se incluyen las clases representativas:

 * Usuario.
 * Cliente.
 * Coche.

Cada una representa una entidad de la base de datos o del sistema.


5. Frontend (Android):

El frontend está implementado en Java con Activities y navegación básica.
Incluye:

 * Pantalla de Login.
 * Formulario de registro de usuario.
 * Pantallas navegables básicas para CRUD.

El formulario de registro es funcional y almacena datos en SQLite.


6. CRUD Implementado:

Al menos un CRUD básico está funcional:

 * Usuarios
 * Crear
 * Validar (leer)
 * Clientes/Coches


7. Dificultades Encontradas:

 * Sincronización del estado de sesión entre Activities
 * Manejo de errores de SQLite (usuario duplicado, claves únicas)
 * Diseño inicial de la base de datos y sus relaciones
 * Comprender el ciclo de vida de Activities y persistencia


8. Decisiones Técnicas:

 * Elección de SQLite por ser nativo y ligero
 * Uso de clases para representar entidades del dominio
 * Implementación de (SessionManager) para aislamiento del estado del usuario
 * Uso de (ContentValues) y (Cursors) para operaciones CRUD


9. Estructura del Proyecto:

/app
 ├── java/
 │   ├── database/
 │   │    └── DatabaseHelper.java
 │   ├── model/
 │   │    ├── Usuario.java
 │   │    ├── Cliente.java
 │   │    └── Coche.java
 │   └── session/
 │        └── SessionManager.java
 └── res/
     ├── layout/
     └── values/

```
