-- ===================================================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS
-- Sistema de Gestión de Laboratorios Universitarios
-- ===================================================================

-- Crear la base de datos (ejecutar como superusuario)
-- CREATE DATABASE laboratorios_db;
-- \c laboratorios_db;

-- ===================================================================
-- TIPOS ENUMERADOS
-- ===================================================================

-- Tipo para estados de novedad
CREATE TYPE estado_novedad AS ENUM ('PENDIENTE', 'EN_PROCESO', 'SOLUCIONADA');

-- Tipo para roles de usuario
CREATE TYPE rol_usuario AS ENUM ('ADMIN', 'DOCENTE', 'ESTUDIANTE', 'TECNICO');

-- ===================================================================
-- TABLA: USUARIO
-- ===================================================================
CREATE TABLE usuario (
    id_usuario SERIAL PRIMARY KEY,
    cedula VARCHAR(20) UNIQUE NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol rol_usuario NOT NULL DEFAULT 'ESTUDIANTE',
    activo BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices para optimización
CREATE INDEX idx_usuario_cedula ON usuario(cedula);
CREATE INDEX idx_usuario_email ON usuario(email);
CREATE INDEX idx_usuario_rol ON usuario(rol);

-- ===================================================================
-- TABLA: LABORATORIO
-- ===================================================================
CREATE TABLE laboratorio (
    id_laboratorio SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    ubicacion VARCHAR(200) NOT NULL,
    capacidad_equipos INTEGER NOT NULL CHECK (capacidad_equipos > 0),
    descripcion TEXT,
    horario_apertura TIME NOT NULL,
    horario_cierre TIME NOT NULL,
    activo BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices
CREATE INDEX idx_laboratorio_nombre ON laboratorio(nombre);
CREATE INDEX idx_laboratorio_activo ON laboratorio(activo);

-- ===================================================================
-- TABLA: EQUIPO
-- ===================================================================
CREATE TABLE equipo (
    id_equipo SERIAL PRIMARY KEY,
    id_laboratorio INTEGER NOT NULL,
    codigo_inventario VARCHAR(50) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    estado VARCHAR(20) DEFAULT 'DISPONIBLE',
    fecha_adquisicion DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_equipo_laboratorio FOREIGN KEY (id_laboratorio) 
        REFERENCES laboratorio(id_laboratorio) ON DELETE CASCADE
);

-- Índices
CREATE INDEX idx_equipo_codigo ON equipo(codigo_inventario);
CREATE INDEX idx_equipo_laboratorio ON equipo(id_laboratorio);
CREATE INDEX idx_equipo_estado ON equipo(estado);

-- ===================================================================
-- TABLA: REGISTRO_USO
-- ===================================================================
CREATE TABLE registro_uso (
    id_registro SERIAL PRIMARY KEY,
    id_usuario INTEGER NOT NULL,
    id_laboratorio INTEGER NOT NULL,
    fecha DATE NOT NULL DEFAULT CURRENT_DATE,
    hora_entrada TIME NOT NULL,
    hora_salida TIME,
    observacion TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_registro_usuario FOREIGN KEY (id_usuario) 
        REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    CONSTRAINT fk_registro_laboratorio FOREIGN KEY (id_laboratorio) 
        REFERENCES laboratorio(id_laboratorio) ON DELETE CASCADE,
    CONSTRAINT chk_horario CHECK (hora_salida IS NULL OR hora_salida > hora_entrada)
);

-- Índices
CREATE INDEX idx_registro_usuario ON registro_uso(id_usuario);
CREATE INDEX idx_registro_laboratorio ON registro_uso(id_laboratorio);
CREATE INDEX idx_registro_fecha ON registro_uso(fecha);

-- ===================================================================
-- TABLA: NOVEDAD
-- ===================================================================
CREATE TABLE novedad (
    id_novedad SERIAL PRIMARY KEY,
    id_usuario INTEGER NOT NULL,
    id_laboratorio INTEGER NOT NULL,
    id_equipo INTEGER,
    titulo VARCHAR(200) NOT NULL,
    descripcion TEXT NOT NULL,
    estado estado_novedad DEFAULT 'PENDIENTE',
    fecha_reporte TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_solucion TIMESTAMP,
    prioridad INTEGER DEFAULT 3 CHECK (prioridad BETWEEN 1 AND 5),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_novedad_usuario FOREIGN KEY (id_usuario) 
        REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    CONSTRAINT fk_novedad_laboratorio FOREIGN KEY (id_laboratorio) 
        REFERENCES laboratorio(id_laboratorio) ON DELETE CASCADE,
    CONSTRAINT fk_novedad_equipo FOREIGN KEY (id_equipo) 
        REFERENCES equipo(id_equipo) ON DELETE SET NULL
);

-- Índices
CREATE INDEX idx_novedad_usuario ON novedad(id_usuario);
CREATE INDEX idx_novedad_laboratorio ON novedad(id_laboratorio);
CREATE INDEX idx_novedad_estado ON novedad(estado);
CREATE INDEX idx_novedad_fecha ON novedad(fecha_reporte);
CREATE INDEX idx_novedad_prioridad ON novedad(prioridad);

-- ===================================================================
-- TABLA: IMAGEN_NOVEDAD
-- ===================================================================
CREATE TABLE imagen_novedad (
    id_imagen SERIAL PRIMARY KEY,
    id_novedad INTEGER NOT NULL,
    nombre_archivo VARCHAR(255) NOT NULL,
    url_imagen VARCHAR(500) NOT NULL,
    tipo_mime VARCHAR(50),
    tamano_bytes INTEGER,
    es_principal BOOLEAN DEFAULT false,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_imagen_novedad FOREIGN KEY (id_novedad) 
        REFERENCES novedad(id_novedad) ON DELETE CASCADE
);

-- Índices
CREATE INDEX idx_imagen_novedad ON imagen_novedad(id_novedad);

-- ===================================================================
-- TABLA: AUDITORIA_REGISTRO (Opcional)
-- ===================================================================
CREATE TABLE auditoria_registro (
    id_auditoria SERIAL PRIMARY KEY,
    tabla_afectada VARCHAR(50),
    id_registro INTEGER,
    accion VARCHAR(20),
    usuario_id INTEGER,
    datos_anteriores JSONB,
    datos_nuevos JSONB,
    fecha_auditoria TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices
CREATE INDEX idx_auditoria_tabla ON auditoria_registro(tabla_afectada);
CREATE INDEX idx_auditoria_fecha ON auditoria_registro(fecha_auditoria);

-- ===================================================================
-- DATOS DE PRUEBA
-- ===================================================================

-- Usuario administrador (password: admin123)
-- Nota: Este password debe ser hasheado con BCrypt en la aplicación
INSERT INTO usuario (cedula, nombres, apellidos, email, password, rol) 
VALUES ('1234567890', 'Admin', 'Sistema', 'admin@laboratorios.edu.ec', 
        '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewY5GyYCj.xjw2uW', 'ADMIN');

-- Laboratorios de ejemplo
INSERT INTO laboratorio (nombre, ubicacion, capacidad_equipos, descripcion, horario_apertura, horario_cierre) 
VALUES 
    ('Laboratorio de Física', 'Edificio A - Piso 2', 30, 'Laboratorio equipado para prácticas de física general', '08:00', '18:00'),
    ('Laboratorio de Química', 'Edificio B - Piso 1', 25, 'Laboratorio con equipos especializados en química', '08:00', '17:00'),
    ('Laboratorio de Computación', 'Edificio C - Piso 3', 40, 'Laboratorio con computadoras de última generación', '07:00', '20:00');

-- Equipos de ejemplo
INSERT INTO equipo (id_laboratorio, codigo_inventario, nombre, marca, modelo, estado, fecha_adquisicion)
VALUES
    (1, 'FIS-001', 'Osciloscopio Digital', 'Tektronix', 'TBS1052B', 'DISPONIBLE', '2023-01-15'),
    (1, 'FIS-002', 'Multímetro Digital', 'Fluke', '87V', 'DISPONIBLE', '2023-01-15'),
    (2, 'QUI-001', 'Balanza Analítica', 'Mettler Toledo', 'XS205', 'DISPONIBLE', '2023-02-10'),
    (3, 'COMP-001', 'Computadora Desktop', 'Dell', 'OptiPlex 7090', 'DISPONIBLE', '2023-03-20');

-- ===================================================================
-- COMENTARIOS EN TABLAS
-- ===================================================================
COMMENT ON TABLE usuario IS 'Almacena información de usuarios del sistema';
COMMENT ON TABLE laboratorio IS 'Catálogo de laboratorios disponibles';
COMMENT ON TABLE equipo IS 'Inventario de equipos por laboratorio';
COMMENT ON TABLE registro_uso IS 'Registro de uso de laboratorios por usuarios';
COMMENT ON TABLE novedad IS 'Reporte de novedades e incidencias';
COMMENT ON TABLE imagen_novedad IS 'Imágenes asociadas a novedades';
