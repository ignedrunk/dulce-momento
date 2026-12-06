-- Esquema de la base de datos del Sistema Dulce Momento (MySQL 8).
-- No contiene recetas ni cantidades de ingredientes (RS-07).
CREATE DATABASE IF NOT EXISTS dulce_momento CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE dulce_momento;

CREATE TABLE IF NOT EXISTS usuario (
  id      BIGINT AUTO_INCREMENT PRIMARY KEY,
  usuario VARCHAR(40)  NOT NULL UNIQUE,
  nombre  VARCHAR(80)  NOT NULL,
  rol     ENUM('ADMIN','CAPTURISTA') NOT NULL,
  hash    VARCHAR(200) NOT NULL,
  activo  TINYINT(1)   NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS sabor (
  id     BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(60) NOT NULL UNIQUE,
  tipo   ENUM('CREMOSO','FRUTAL','CHILE_CHAMOY') NOT NULL,
  precio DECIMAL(8,2) NOT NULL DEFAULT 20.00,
  activo TINYINT(1)   NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS venta_dia (
  fecha      DATE   NOT NULL,
  sabor_id   BIGINT NOT NULL,
  piezas     INT    NOT NULL CHECK (piezas >= 0),
  usuario_id BIGINT NOT NULL,
  PRIMARY KEY (fecha, sabor_id),
  FOREIGN KEY (sabor_id)   REFERENCES sabor(id),
  FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);
