TIERLIEBE FASE 3 - JAVA ANT + MYSQL + JDBC + CRUD

Proyecto nuevo creado para funcionar con:
- Login funcional con MySQL.
- Registro de usuarios normales desde la interfaz.
- Roles: ADMINISTRADOR y USUARIO.
- Modulo de usuario: registra, actualiza y elimina mascotas. Tambien crea solicitudes de adopcion.
- Todo lo que el usuario realiza se guarda en la base de datos: mascotas, solicitudes e historial de acciones.
- Modulo de administrador: CRUD de especies, consulta de usuarios, mascotas, solicitudes e historial.
- Interfaz de Anfibios igual al estilo de Marinos: botones rectangulares, sin imagenes circulares.

PASOS PARA USARLO:
1. Abra MySQL Workbench.
2. File > Open SQL Script.
3. Abra: sql/base_de_datos_tierliebe_usuarios_fase3.sql
4. Ejecute todo con el rayo amarillo.
5. Abra este proyecto en NetBeans como proyecto Java Ant.
6. Agregue mysql-connector-j.jar en Libraries.
7. Si su MySQL no usa password admin, cambiela en src/main/Conexion.java.

Usuarios de prueba:
Administrador:
correo: admin@tierliebe.com
clave: admin123

Usuario normal:
correo: usuario@tierliebe.com
clave: user123

El usuario tambien puede crear cuentas nuevas en el boton Registrarse.
