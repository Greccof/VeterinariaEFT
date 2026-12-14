-- Base de datos: veterinaria
-- Caso: Veterinaria (EFT DSY1102)

CREATE DATABASE IF NOT EXISTS veterinaria DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE veterinaria;

CREATE TABLE dueno (
  id_dueno INT AUTO_INCREMENT PRIMARY KEY,
  nombre   VARCHAR(100) NOT NULL,
  telefono VARCHAR(20)  NOT NULL,
  email    VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE mascota (
  id_mascota  INT AUTO_INCREMENT PRIMARY KEY,
  nombre      VARCHAR(80) NOT NULL,
  edad        INT NOT NULL CHECK (edad >= 0),
  tipo        VARCHAR(10) NOT NULL CHECK (tipo IN ('Perro','Gato')),
  tamano      VARCHAR(20) NULL,
  es_interior BOOLEAN NULL,
  id_dueno    INT NOT NULL,
  CONSTRAINT fk_mascota_dueno FOREIGN KEY (id_dueno) REFERENCES dueno(id_dueno) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE atencion (
  id_atencion INT AUTO_INCREMENT PRIMARY KEY,
  fecha       DATE NOT NULL,
  motivo      VARCHAR(200) NOT NULL,
  costo       INT NOT NULL CHECK (costo >= 0),
  id_mascota  INT NOT NULL,
  CONSTRAINT fk_atencion_mascota FOREIGN KEY (id_mascota) REFERENCES mascota(id_mascota) ON DELETE CASCADE
) ENGINE=InnoDB;

INSERT INTO dueno (nombre, telefono, email) VALUES
('Ana Pérez', '987654321', 'ana@gmail.com'),
('Luis Soto', '912345678', 'luis@gmail.com');

INSERT INTO mascota (nombre, edad, tipo, tamano, es_interior, id_dueno) VALUES
('Rocky', 4, 'Perro', 'Grande', NULL, 1),
('Michi', 2, 'Gato', NULL, TRUE, 2);

INSERT INTO atencion (fecha, motivo, costo, id_mascota) VALUES
('2026-12-10', 'Vacuna anual', 15000, 1),
('2026-12-12', 'Control general', 12000, 2);
