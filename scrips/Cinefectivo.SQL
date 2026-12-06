CREATE DATABASE IF NOT EXISTS cine_fectivo
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cine_fectivo;

-- 1. Catálogo de tipos de función (1 = Regular, 2 = Popular)
CREATE TABLE tipo_funcion (
                              id INT PRIMARY KEY,
                              nombre VARCHAR(50) NOT NULL UNIQUE
);

-- 2. Entidad relacionada: Sala (relación 1 a muchos con Funcion)
CREATE TABLE sala (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      nombre VARCHAR(100) NOT NULL,
                      capacidad INT NOT NULL,
                      pantalla ENUM('NORMAL', 'FULL') NOT NULL,
                      tipo_sala ENUM('REGULAR', 'VIP') NOT NULL,
                      CONSTRAINT chk_sala_capacidad CHECK (capacidad BETWEEN 20 AND 250)
);

-- 3. Tabla principal: Funcion (almacena FuncionRegular y FuncionPopular)
CREATE TABLE funcion (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         id_tipo INT NOT NULL,
                         titulo_pelicula VARCHAR(150) NOT NULL,
                         duracion INT NOT NULL,
                         numero_entradas_vendidas INT NOT NULL DEFAULT 0,
                         id_sala INT NOT NULL,
                         idioma ENUM('ESPANOL', 'SUBTITULADA', 'INGLES') NOT NULL,
                         estado ENUM('PROGRAMADA', 'EN_CURSO', 'FINALIZADA') NOT NULL DEFAULT 'PROGRAMADA',

    -- Columnas exclusivas de FuncionRegular (id_tipo = 1)
                         aplica_descuento BOOLEAN default false,
                         puede_reembolsarse BOOLEAN default false,
                         entradas_promocionales INT NULL,

    -- Columnas exclusivas de FuncionPopular (id_tipo = 2)
                         formato ENUM('2D', '3D') NULL,
                         tipo_pantalla ENUM('NORMAL', 'FULL') NULL,
                         dias_en_cartelera INT NULL,

                         CONSTRAINT fk_funcion_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_funcion(id),
                         CONSTRAINT fk_funcion_sala FOREIGN KEY (id_sala) REFERENCES sala(id) ON DELETE RESTRICT,
                         CONSTRAINT chk_funcion_duracion CHECK (duracion BETWEEN 60 AND 240),
                         CONSTRAINT chk_entradas_promo CHECK (entradas_promocionales IS NULL OR entradas_promocionales BETWEEN 0 AND 5),
                         CONSTRAINT chk_dias_cartelera CHECK (dias_en_cartelera IS NULL OR dias_en_cartelera BETWEEN 14 AND 60)
);

-- ==========================================
-- DATOS INICIALES DE PRUEBA
-- ==========================================

INSERT INTO tipo_funcion (id, nombre) VALUES
                                          (1, 'Función Regular'),
                                          (2, 'Función Popular');

INSERT INTO sala (nombre, capacidad, pantalla, tipo_sala) VALUES
                                                                                            ( 'Sala Familiar Norte', 120, 'NORMAL', 'REGULAR'),
                                                                                            ( 'Sala Mega Full', 200, 'FULL', 'REGULAR'),
                                                                                            ( 'Sala Efectivo VIP', 45, 'FULL', 'VIP');

-- Ejemplos de funciones precargadas
INSERT INTO funcion (
    id_tipo, titulo_pelicula, duracion, numero_entradas_vendidas, id_sala, idioma, estado,
    aplica_descuento, puede_reembolsarse, entradas_promocionales
) VALUES (
             1, 'Mi Vecino Totoro', 95, 40, '1', 'ESPANOL', 'PROGRAMADA',
             false, false, 3
         );

INSERT INTO funcion (
    id_tipo, titulo_pelicula, duracion, numero_entradas_vendidas, id_sala, idioma, estado,
    formato, tipo_pantalla, dias_en_cartelera
) VALUES (
             2, 'Duna: Parte Dos', 166, 30, '3', 'SUBTITULADA', 'PROGRAMADA',
             '3D', 'FULL', 21
         );



