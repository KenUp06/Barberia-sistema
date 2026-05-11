-- ============================================
-- SCRIPT SQL - SISTEMA DE GESTIÓN BARBERÍA
-- Base de datos: barberia_db
-- ============================================

CREATE DATABASE IF NOT EXISTS barberia_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE barberia_db;

-- ============================================
-- TABLA: usuarios
-- ============================================
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario  VARCHAR(50)  NOT NULL UNIQUE,
    contrasena      VARCHAR(255) NOT NULL,
    rol             VARCHAR(20)  NOT NULL DEFAULT 'empleado',
    nombre_completo VARCHAR(100) NOT NULL,
    estado_activo   TINYINT(1)   NOT NULL DEFAULT 1,
    CONSTRAINT chk_rol CHECK (rol IN ('admin', 'empleado'))
) ENGINE=InnoDB;

-- ============================================
-- TABLA: clientes
-- ============================================
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(100) NOT NULL,
    telefono        VARCHAR(20),
    email           VARCHAR(100),
    fecha_registro  DATE         NOT NULL DEFAULT (CURRENT_DATE),
    estado          TINYINT(1)   NOT NULL DEFAULT 1
) ENGINE=InnoDB;

-- ============================================
-- TABLA: servicios
-- ============================================
CREATE TABLE IF NOT EXISTS servicios (
    id_servicio      INT AUTO_INCREMENT PRIMARY KEY,
    nombre_servicio  VARCHAR(100)   NOT NULL,
    descripcion      VARCHAR(255),
    precio           DECIMAL(10, 2) NOT NULL,
    duracion_minutos INT            NOT NULL DEFAULT 30,
    estado_activo    TINYINT(1)     NOT NULL DEFAULT 1
) ENGINE=InnoDB;

-- ============================================
-- TABLA: citas
-- ============================================
CREATE TABLE IF NOT EXISTS citas (
    id_cita      INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente   INT          NOT NULL,
    id_servicio  INT          NOT NULL,
    fecha_cita   DATETIME     NOT NULL,
    estado_cita  VARCHAR(20)  NOT NULL DEFAULT 'pendiente',
    observaciones VARCHAR(255),
    CONSTRAINT fk_cita_cliente  FOREIGN KEY (id_cliente)  REFERENCES clientes(id_cliente),
    CONSTRAINT fk_cita_servicio FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio),
    CONSTRAINT chk_estado_cita CHECK (estado_cita IN ('pendiente', 'confirmada', 'completada', 'cancelada'))
) ENGINE=InnoDB;

-- ============================================
-- DATOS DE PRUEBA
-- ============================================

INSERT INTO usuarios (nombre_usuario, contrasena, rol, nombre_completo) VALUES
('admin',    'admin123',    'admin',    'Administrador Sistema'),
('empleado1','emp123',      'empleado', 'Carlos Barbero');

INSERT INTO clientes (nombre_completo, telefono, email) VALUES
('Juan Pérez',     '3001234567', 'juan@email.com'),
('María López',    '3109876543', 'maria@email.com'),
('Pedro Gómez',    '3205551234', 'pedro@email.com');

INSERT INTO servicios (nombre_servicio, descripcion, precio, duracion_minutos) VALUES
('Corte de Cabello', 'Corte clásico o moderno',         25000, 30),
('Barba',            'Arreglo y perfilado de barba',     15000, 20),
('Corte + Barba',    'Servicio completo cabello y barba', 35000, 50),
('Tinte',            'Coloración profesional',           60000, 90);

INSERT INTO citas (id_cliente, id_servicio, fecha_cita, estado_cita, observaciones) VALUES
(1, 1, '2026-05-10 10:00:00', 'pendiente',   'Cliente prefiere corte corto'),
(2, 3, '2026-05-10 11:00:00', 'confirmada',  NULL),
(3, 2, '2026-05-11 14:00:00', 'pendiente',   'Primera vez');
