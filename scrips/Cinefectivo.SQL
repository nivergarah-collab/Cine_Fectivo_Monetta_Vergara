CREATE DATABASE IF NOT EXISTS cine_efectivo
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cine_efectivo;

-- 1. Catálogo de tipos de función (1 = Regular, 2 = Popular)
CREATE TABLE tipo_funcion (
                              id INT PRIMARY KEY,
                              nombre VARCHAR(50) NOT NULL UNIQUE
);

-- 2. Entidad relacionada: Sala (relación 1 a muchos con Funcion)
CREATE TABLE sala (
                      codigo VARCHAR(20) PRIMARY KEY,
                      nombre VARCHAR(100) NOT NULL,
                      capacidad INT NOT NULL,
                      pantalla ENUM('NORMAL', 'FULL') NOT NULL,
                      tipo_sala ENUM('NORMAL', 'VIP') NOT NULL,
                      formatos_disponibles VARCHAR(30) NOT NULL, -- Ej: 'DOS_D' o 'DOS_D,TRES_D'
                      CONSTRAINT chk_sala_capacidad CHECK (capacidad BETWEEN 20 AND 250)
);

-- 3. Tabla principal: Funcion (almacena FuncionRegular y FuncionPopular)
CREATE TABLE funcion (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         id_tipo INT NOT NULL,
                         titulo_pelicula VARCHAR(150) NOT NULL,
                         duracion INT NOT NULL,
                         numero_entradas_vendidas INT NOT NULL DEFAULT 0,
                         codigo_sala VARCHAR(20) NOT NULL,
                         idioma ENUM('ESPANOL', 'SUBTITULADA', 'INGLES') NOT NULL,
                         estado ENUM('PROGRAMADA', 'EN_CURSO', 'FINALIZADA') NOT NULL DEFAULT 'PROGRAMADA',

    -- Columnas exclusivas de FuncionRegular (id_tipo = 1)
                         aplica_descuento TINYINT(1) NULL,
                         puede_reembolsarse TINYINT(1) NULL,
                         entradas_promocionales INT NULL,

    -- Columnas exclusivas de FuncionPopular (id_tipo = 2)
                         formato ENUM('DOS_D', 'TRES_D') NULL,
                         tipo_pantalla ENUM('NORMAL', 'FULL') NULL,
                         dias_en_cartelera INT NULL,

                         CONSTRAINT fk_funcion_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_funcion(id),
                         CONSTRAINT fk_funcion_sala FOREIGN KEY (codigo_sala) REFERENCES sala(codigo) ON DELETE RESTRICT,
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

INSERT INTO sala (codigo, nombre, capacidad, pantalla, tipo_sala, formatos_disponibles) VALUES
                                                                                            ('SALA-01', 'Sala Familiar Norte', 120, 'NORMAL', 'NORMAL', 'DOS_D'),
                                                                                            ('SALA-02', 'Sala Mega Full', 200, 'FULL', 'NORMAL', 'DOS_D,TRES_D'),
                                                                                            ('SALA-03', 'Sala Efectivo VIP', 45, 'FULL', 'VIP', 'DOS_D,TRES_D');

-- Ejemplos de funciones precargadas
INSERT INTO funcion (
    id_tipo, titulo_pelicula, duracion, numero_entradas_vendidas, codigo_sala, idioma, estado,
    aplica_descuento, puede_reembolsarse, entradas_promocionales
) VALUES (
             1, 'Mi Vecino Totoro', 95, 40, 'SALA-01', 'ESPANOL', 'PROGRAMADA',
             1, 1, 3
         );

INSERT INTO funcion (
    id_tipo, titulo_pelicula, duracion, numero_entradas_vendidas, codigo_sala, idioma, estado,
    formato, tipo_pantalla, dias_en_cartelera
) VALUES (
             2, 'Duna: Parte Dos', 166, 30, 'SALA-03', 'SUBTITULADA', 'PROGRAMADA',
             'TRES_D', 'FULL', 21
         );