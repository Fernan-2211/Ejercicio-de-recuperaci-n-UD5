-- ============================================================
-- ESQUEMA DE BASE DE DATOS: cine
-- Aplicación Filmografía v1.0.0
-- ============================================================

-- Tabla de películas
-- Almacena la información de cada película con su director
CREATE TABLE IF NOT EXISTS pelicula (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    director    VARCHAR(128) NOT NULL,
    titulo      VARCHAR(128) NOT NULL,
    fecha       DATETIME     NOT NULL
);

-- Tabla de usuarios administradores
-- Almacena las credenciales de acceso al panel de administración
CREATE TABLE IF NOT EXISTS usuario (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    login   VARCHAR(64)  NOT NULL UNIQUE,
    clave   VARCHAR(255) NOT NULL
);
