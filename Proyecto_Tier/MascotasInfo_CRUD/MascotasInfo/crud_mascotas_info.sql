-- =========================================================
-- Tabla para el CRUD del proyecto MascotasInfo
-- Ejecutar en MySQL Workbench si quieres crearla manualmente.
-- El proyecto también intenta crear esta tabla automáticamente.
-- =========================================================

CREATE DATABASE IF NOT EXISTS tierliebe_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE tierliebe_db;

CREATE TABLE IF NOT EXISTS MASCOTAS_INFO (
    id_info INT AUTO_INCREMENT PRIMARY KEY,
    nombre_animal VARCHAR(100) NOT NULL UNIQUE,
    informacion TEXT,
    alimentacion TEXT,
    consejos TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

INSERT IGNORE INTO MASCOTAS_INFO (nombre_animal, informacion, alimentacion, consejos) VALUES
('Golden Retriever',
 'El Golden Retriever es una raza amistosa, inteligente y muy sociable. Necesita ejercicio, atención y cuidados constantes.',
 'Debe comer alimento balanceado para perro, agua limpia y porciones según su edad y peso. Evitar chocolate, cebolla y uvas.',
 'Cepillar su pelaje varias veces por semana, vacunarlo según calendario y sacarlo a caminar diariamente.'),
('Husky Siberiano',
 'El Husky Siberiano es activo, resistente y necesita espacio para correr. Es una raza energética y sociable.',
 'Debe comer croquetas de buena calidad, proteína adecuada y agua suficiente. Evitar chocolate, uvas, cebolla y huesos cocidos.',
 'Necesita ejercicio diario, cepillado frecuente y revisión veterinaria periódica.');

SELECT * FROM MASCOTAS_INFO;
