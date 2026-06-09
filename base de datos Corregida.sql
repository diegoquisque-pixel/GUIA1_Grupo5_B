CREATE DATABASE IF NOT EXISTS tierliebe_db;
USE tierliebe_db;

-- Tabla de roles del sistema
CREATE TABLE ROL (
    id_Rol INT AUTO_INCREMENT PRIMARY KEY,
    Nombre_Rol VARCHAR(50) NOT NULL
);

-- Tabla de usuarios registrados
CREATE TABLE USUARIO (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    id_Rol INT NOT NULL,          -- Relación: Un usuario tiene asignado un rol (FK a ROL)
    Nombre VARCHAR(100) NOT NULL,
    Correo VARCHAR(150) NOT NULL UNIQUE,
    Contrasena VARCHAR(100) NOT NULL,
    Fecha_Registro DATE NOT NULL,
    FOREIGN KEY (id_Rol) REFERENCES ROL(id_Rol)
);

-- Tabla de especies animales
CREATE TABLE ESPECIE (
    id_especie INT AUTO_INCREMENT PRIMARY KEY,
    nombre_comun VARCHAR(100) NOT NULL,
    es_exotico BOOLEAN DEFAULT FALSE,
    esperanza_vida_min INT,
    esperanza_vida_max INT,
    espacio_habitat VARCHAR(150),
    imagen_habitat VARCHAR(255)
);

-- Tabla de razas de mascotas
CREATE TABLE RAZA (
    id_Raza INT AUTO_INCREMENT PRIMARY KEY,
    id_Especie INT NOT NULL,      -- Relación: Una raza pertenece a una especie específica (FK a ESPECIE)
    nombre_Raza VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_Especie) REFERENCES ESPECIE(id_especie)
);

-- Información legal asociada a especies
CREATE TABLE INFORMACION_LEGAL (
    id_legal INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Normativa legal vinculada a una especie (FK a ESPECIE)
    titulo VARCHAR(150),
    descripcion TEXT,
    permisos_necesarios TEXT,
    restricciones TEXT,
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie)
);

-- Registro individual de mascotas
CREATE TABLE MASCOTAS (
    id_Mascotas INT AUTO_INCREMENT PRIMARY KEY,
    id_Usuario INT NOT NULL,      -- Relación: Mascota registrada por un usuario (FK a USUARIO)
    id_Raza INT NOT NULL,         -- Relación: Mascota que pertenece a una raza (FK a RAZA)
    nombre VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE,
    sexo VARCHAR(20),
    peso DECIMAL(5,2),
    Fecha_Registro DATE,
    FOREIGN KEY (id_Usuario) REFERENCES USUARIO(id_usuario),
    FOREIGN KEY (id_Raza) REFERENCES RAZA(id_Raza)
);

-- Catálogo de vacunas disponibles
CREATE TABLE VACUNAS (
    id_Vacuna INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Vacuna diseñada para una especie (FK a ESPECIE)
    id_Mascota INT,               -- Relación: Vinculación directa con mascota según diagrama (FK a MASCOTAS)
    Mascota_aplicada VARCHAR(100),
    nombre_vacuna VARCHAR(100),
    edad_aplicacion_meses INT,
    frecuencia_meses INT,
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie),
    FOREIGN KEY (id_Mascota) REFERENCES MASCOTAS(id_Mascotas)
);

-- Catálogo de enfermedades por especie
CREATE TABLE ENFERMEDADES (
    id_enfermedades INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Enfermedad asociada a una especie (FK a ESPECIE)
    nombre_enfermedad VARCHAR(100),
    sintomas TEXT,
    prevencion TEXT,
    tratamiento_basico TEXT,
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie)
);

-- Recomendaciones de alimentación
CREATE TABLE ALIMENTACION (
    id_alimentacion INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Plan alimenticio recomendado por especie (FK a ESPECIE)
    alimento_recomendado TEXT,
    frecuencia_horas INT,
    observaciones TEXT,
    Alimento_Prohibido VARCHAR(50),
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie)
);

-- Alimentos prohibidos por especie
CREATE TABLE ALIMENTOS_PROHIBIDOS (
    id_alimentos_prohibidos INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Alimento tóxico o prohibido para una especie (FK a ESPECIE)
    nombre_alimento_P VARCHAR(100),
    peligro VARCHAR(50),
    descripcion VARCHAR(100),
    sintomas_consumo TEXT,
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie)
);

-- Cuidados generales por especie
CREATE TABLE CUIDADOS (
    id_cuidados INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Guía de cuidados asociada a una especie (FK a ESPECIE)
    titulo VARCHAR(150),
    descripcion TEXT,
    edad_recomendada VARCHAR(50),
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie)
);

-- Historial de vacunación aplicado a mascotas
CREATE TABLE MASCOTA_VACUNA (
    id_Mascota_Vacuna INT AUTO_INCREMENT PRIMARY KEY,
    id_mascota INT NOT NULL,      -- Relación: Registro de vacuna aplicado a una mascota (FK a MASCOTAS)
    id_vacuna INT NOT NULL,       -- Relación: Tipo de vacuna aplicada del catálogo (FK a VACUNAS)
    fecha_aplicacion DATE,
    proximo_refuerzo DATE,
    FOREIGN KEY (id_mascota) REFERENCES MASCOTAS(id_Mascotas),
    FOREIGN KEY (id_vacuna) REFERENCES VACUNAS(id_Vacuna)
);

-- Recordatorios de salud para mascotas
CREATE TABLE RECORDATORIOS (
    id_Recordatorio INT AUTO_INCREMENT PRIMARY KEY,
    id_especie INT NOT NULL,      -- Relación: Recordatorio base vinculado a especie (FK a ESPECIE)
    id_Mascota INT NOT NULL,      -- Relación: Recordatorio específico para una mascota (FK a MASCOTAS)
    id_vacuna INT,                -- Relación: Recordatorio asociado a una vacuna (FK a VACUNAS)
    Edad_Aplicacion INT,
    Frecuencia INT,
    descripcion VARCHAR(100),
    FOREIGN KEY (id_especie) REFERENCES ESPECIE(id_especie),
    FOREIGN KEY (id_Mascota) REFERENCES MASCOTAS(id_Mascotas),
    FOREIGN KEY (id_vacuna) REFERENCES VACUNAS(id_Vacuna)
);

-- Diagnósticos de enfermedades en mascotas
CREATE TABLE MASCOTA_ENFERMEDAD (
    id_Mascota_Enfermedad INT AUTO_INCREMENT PRIMARY KEY,
    id_mascota INT NOT NULL,      -- Relación: Mascota que presenta la enfermedad (FK a MASCOTAS)
    id_enfermedad INT NOT NULL,   -- Relación: Tipo de enfermedad diagnosticada (FK a ENFERMEDADES)
    fecha_diagnostico DATE,
    estado VARCHAR(50),
    FOREIGN KEY (id_mascota) REFERENCES MASCOTAS(id_Mascotas),
    FOREIGN KEY (id_enfermedad) REFERENCES ENFERMEDADES(id_enfermedades)
);

-- Publicaciones de adopción
CREATE TABLE ADOPCION (
    id_adopcion INT AUTO_INCREMENT PRIMARY KEY,
    id_mascota INT NOT NULL,      -- Relación: Mascota que está en proceso de adopción (FK a MASCOTAS)
    id_usuario INT NOT NULL,      -- Relación: Usuario que publica el anuncio de adopción (FK a USUARIO)
    titulo VARCHAR(150),
    descripcion TEXT,
    requisito TEXT,
    fecha_publicacion DATE,
    FOREIGN KEY (id_mascota) REFERENCES MASCOTAS(id_Mascotas),
    FOREIGN KEY (id_usuario) REFERENCES USUARIO(id_usuario)
);

-- Consejos asociados a procesos de adopción
CREATE TABLE CONSEJOS_ADOPCION (
    id_consejo INT AUTO_INCREMENT PRIMARY KEY,
    id_adopcion INT NOT NULL,     -- Relación: Consejo vinculado a una publicación de adopción (FK a ADOPCION)
    titulo VARCHAR(150),
    contenido TEXT,
    enlace_refugio VARCHAR(255),
    FOREIGN KEY (id_adopcion) REFERENCES ADOPCION(id_adopcion)
);