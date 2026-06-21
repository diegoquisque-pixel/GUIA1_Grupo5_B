-- =========================================================
-- BASE DE DATOS TIERLIEBE - FASE 3 FUNCIONAL
-- Login + Registro + Roles + CRUD + Datos de usuario guardados
-- Base: MySQL normal / MySQL Workbench
-- =========================================================

DROP DATABASE IF EXISTS tierliebe_db;
CREATE DATABASE tierliebe_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tierliebe_db;

CREATE TABLE rol (
    id_rol INT AUTO_INCREMENT PRIMARY KEY,
    nombre_rol VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    id_rol INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    contrasena VARCHAR(100) NOT NULL,
    telefono VARCHAR(25),
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVO',
    FOREIGN KEY (id_rol) REFERENCES rol(id_rol)
);

CREATE TABLE especie (
    id_especie INT AUTO_INCREMENT PRIMARY KEY,
    categoria VARCHAR(40) NOT NULL,
    nombre_comun VARCHAR(100) NOT NULL,
    descripcion TEXT NOT NULL,
    habitat VARCHAR(150) NOT NULL,
    alimentacion VARCHAR(150) NOT NULL,
    cuidados TEXT,
    imagen VARCHAR(255),
    estado VARCHAR(20) NOT NULL DEFAULT 'DISPONIBLE'
);

CREATE TABLE mascota_usuario (
    id_mascota INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_especie INT,
    nombre_mascota VARCHAR(100) NOT NULL,
    tipo_animal VARCHAR(60) NOT NULL,
    edad INT DEFAULT 0,
    notas TEXT,
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
    FOREIGN KEY (id_especie) REFERENCES especie(id_especie)
);

CREATE TABLE solicitud_adopcion (
    id_solicitud INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_especie INT NOT NULL,
    motivo TEXT NOT NULL,
    experiencia TEXT,
    estado VARCHAR(40) NOT NULL DEFAULT 'PENDIENTE',
    fecha_solicitud DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
    FOREIGN KEY (id_especie) REFERENCES especie(id_especie)
);

CREATE TABLE historial_accion (
    id_accion INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    accion VARCHAR(100) NOT NULL,
    descripcion TEXT,
    fecha_accion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

INSERT INTO rol (id_rol, nombre_rol) VALUES
(1, 'ADMINISTRADOR'),
(2, 'USUARIO');

INSERT INTO usuario (id_usuario, id_rol, nombre, correo, contrasena, telefono) VALUES
(1, 1, 'Administrador TierLiebe', 'admin@tierliebe.com', 'admin123', '0000-0000'),
(2, 2, 'Usuario de prueba', 'usuario@tierliebe.com', 'user123', '1111-1111');

INSERT INTO especie (categoria, nombre_comun, descripcion, habitat, alimentacion, cuidados, imagen, estado) VALUES
('MARINO', 'Tiburon', 'Animal marino fuerte y veloz. Se representa como especie informativa del modulo marino.', 'Mar abierto', 'Peces y otros animales marinos', 'Requiere espacio amplio y supervision especializada.', '/imagenes/Tiburon_Tier.png', 'DISPONIBLE'),
('MARINO', 'Ballena', 'Mamifero marino de gran tamano.', 'Oceano', 'Plancton y peces pequenos', 'Cuidar su entorno natural y evitar contaminacion.', '/imagenes/Ballena_Tier.png', 'DISPONIBLE'),
('MARINO', 'Pez', 'Animal acuatico comun en diferentes ecosistemas.', 'Agua dulce o salada', 'Alimento balanceado para peces', 'Controlar calidad del agua y temperatura.', '/imagenes/Pez_Tier.png', 'DISPONIBLE'),
('MARINO', 'Crustaceo', 'Animal acuatico con caparazon.', 'Costas y fondos marinos', 'Algas y restos organicos', 'Mantener ambiente limpio y seguro.', '/imagenes/Crustaseo_Tier.png', 'DISPONIBLE'),
('MARINO', 'Cefalopodo', 'Animal marino inteligente como pulpos y calamares.', 'Oceano', 'Peces y crustaceos', 'Requiere habitat controlado.', '/imagenes/Cefalopodo_Tier.png', 'DISPONIBLE'),
('MARINO', 'Tortuga acuatica', 'Reptil que puede vivir en zonas acuaticas.', 'Playas, rios o acuarios grandes', 'Vegetales, peces pequenos y alimento especial', 'Necesita limpieza y espacio adecuado.', '/imagenes/Tortuga_Tier.png', 'DISPONIBLE'),
('ANFIBIO', 'Salamandra', 'Anfibio que vive en lugares humedos.', 'Zonas humedas y bosques', 'Insectos pequenos', 'Mantener humedad y evitar calor extremo.', '/imagenes/salamandra.png', 'DISPONIBLE'),
('ANFIBIO', 'Ajolote', 'Anfibio acuatico conocido por su regeneracion.', 'Acuario de agua dulce', 'Lombrices y alimento especial', 'Agua limpia y temperatura fresca.', '/imagenes/ajolote.png', 'DISPONIBLE'),
('ANFIBIO', 'Sapo', 'Anfibio terrestre que ayuda a controlar insectos.', 'Jardines y zonas humedas', 'Insectos', 'Necesita refugio y acceso a humedad.', '/imagenes/sapo.png', 'DISPONIBLE'),
('ANFIBIO', 'Triton', 'Anfibio parecido a la salamandra.', 'Zonas acuaticas y terrestres', 'Insectos y larvas', 'Cuidar agua y espacios de descanso.', '/imagenes/triton.png', 'DISPONIBLE'),
('ANFIBIO', 'Olm', 'Anfibio de cuevas con poca pigmentacion.', 'Agua subterranea', 'Pequenos invertebrados', 'Requiere condiciones especiales.', '/imagenes/olm.png', 'DISPONIBLE');

INSERT INTO mascota_usuario (id_usuario, id_especie, nombre_mascota, tipo_animal, edad, notas) VALUES
(2, 8, 'Axel', 'Ajolote', 1, 'Mascota de prueba registrada por el usuario.');

INSERT INTO solicitud_adopcion (id_usuario, id_especie, motivo, experiencia, estado) VALUES
(2, 7, 'Me interesa aprender a cuidar una salamandra.', 'Tengo experiencia con acuarios pequenos.', 'PENDIENTE');

INSERT INTO historial_accion (id_usuario, accion, descripcion) VALUES
(1, 'LOGIN_INICIAL', 'Usuario administrador creado por la base de datos.'),
(2, 'LOGIN_INICIAL', 'Usuario de prueba creado por la base de datos.');

SELECT 'Base de datos tierliebe_db creada correctamente' AS mensaje;
