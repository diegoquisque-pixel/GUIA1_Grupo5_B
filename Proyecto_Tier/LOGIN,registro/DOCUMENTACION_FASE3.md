# Documentacion de cambios - TierLiebe Fase 3

## Objetivo realizado
Se realizo un nuevo proyecto Java Ant con Java Swing, conexion JDBC a MySQL y funcionamiento con roles. El proyecto permite que cualquier usuario registrado pueda iniciar sesion, crear su cuenta y guardar datos en la base de datos.

## Base de datos
La base de datos se llama `tierliebe_db` y se crea con el archivo:

`sql/base_de_datos_tierliebe_usuarios_fase3.sql`

Tablas principales:

- `rol`: guarda los roles ADMINISTRADOR y USUARIO.
- `usuario`: guarda todos los usuarios registrados desde la interfaz.
- `especie`: guarda las especies que administra el CRUD.
- `mascota_usuario`: guarda las mascotas registradas por cada usuario.
- `solicitud_adopcion`: guarda las solicitudes creadas por los usuarios.
- `historial_accion`: guarda acciones importantes: login, registro, ver catalogo, crear mascota, actualizar mascota, eliminar mascota y solicitudes.

## Conexion Java + MySQL
La clase `Conexion.java` usa JDBC:

```java
Class.forName("com.mysql.cj.jdbc.Driver");
DriverManager.getConnection(URL, USER, PASSWORD);
```

Configuracion actual:

```java
URL = "jdbc:mysql://localhost:3306/tierliebe_db"
USER = "root"
PASSWORD = "admin"
```

Si la computadora usa otra clave en MySQL, se cambia `PASSWORD`.

## Login y registro
La clase `Login.java` valida contra la tabla `usuario`. Al entrar correctamente guarda una accion en `historial_accion`.

La clase `RegistroUsuario.java` permite crear nuevos usuarios. Los usuarios creados desde esta ventana se guardan en MySQL con rol `USUARIO`.

## Roles
- ADMINISTRADOR: puede entrar al modulo administrativo CRUD.
- USUARIO: puede entrar al panel de usuario, registrar mascotas y crear solicitudes.

## Modulo de usuario
La clase `UsuarioDashboard.java` permite:

- Crear mascotas del usuario.
- Leer mascotas guardadas.
- Actualizar mascotas.
- Eliminar mascotas.
- Crear solicitudes de adopcion.
- Ver sus solicitudes.

Cada accion se guarda en la base de datos.

## Modulo administrador
La clase `AdminDashboard.java` permite:

- CRUD completo de especies.
- Ver usuarios registrados.
- Ver mascotas creadas por todos los usuarios.
- Ver solicitudes de adopcion.
- Aprobar, rechazar o marcar pendiente una solicitud.
- Ver historial de acciones.

## Estilo visual
Se unifico la pantalla de `Anfibios.java` con el estilo de `Marinos.java`. Ambas usan:

- Misma medida de ventana.
- Logo arriba.
- Botones rectangulares con imagen.
- Texto debajo de cada animal.
- Sin imagenes circulares.

## Funcionalidades implementadas
- Login conectado a MySQL.
- Registro de usuarios conectado a MySQL.
- Roles funcionales.
- Menu principal.
- Interfaz de admin con CRUD.
- Interfaz de usuario con CRUD de mascotas.
- Solicitudes de adopcion guardadas en MySQL.
- Historial de acciones guardado en MySQL.
- Interfaz de anfibios igual al estilo de marinos.
- Validaciones en formularios.

## Pendiente posible
- Cifrar contrasenas para seguridad real.
- Agregar mas reportes graficos.
- Agregar recuperacion de contrasena.
