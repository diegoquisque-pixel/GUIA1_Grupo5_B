-- =========================================================
-- TABLA PARA EL CRUD DE PERSONALIZAR / SEGUIMIENTO
-- Ejecuta esto después de crear la base tierliebe_db.
-- No borra tu base de datos.
-- =========================================================

USE tierliebe_db;

CREATE TABLE IF NOT EXISTS SEGUIMIENTO_PERSONALIZADO (
    id_seguimiento INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NULL,

    especie VARCHAR(100) NOT NULL,
    raza VARCHAR(100),
    edad VARCHAR(50),
    peso VARCHAR(50),
    personalidad VARCHAR(150),

    puede_comer TEXT,
    no_le_des TEXT,
    raciones VARCHAR(100),

    -- En estos campos escribe una fecha para que funcione como recordatorio.
    -- Formatos aceptados por el programa:
    -- 2026-06-21 08:30
    -- 21/06/2026 08:30
    recordatorio_comida VARCHAR(100),
    recordatorio_paseo_juego VARCHAR(100),
    recordatorio_vacunas VARCHAR(100),

    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (id_usuario) REFERENCES USUARIO(id_usuario)
);

SELECT 'Tabla SEGUIMIENTO_PERSONALIZADO lista para el CRUD' AS mensaje;
SELECT * FROM SEGUIMIENTO_PERSONALIZADO;
