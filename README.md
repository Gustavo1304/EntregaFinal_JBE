----  Utilizo base de datos Mysql

--- Datos para la Creación y carga de la Base de Daros

CREATE DATABASE tienda;

USE tienda;
CREATE TABLE categoria( 
id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(50) NOT NULL UNIQUE );

CREATE TABLE terapia( 
id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, 
precio DECIMAL(10,2), 
stock INT NOT NULL DEFAULT 0, 
categoria_id INT NOT NULL, FOREIGN KEY (categoria_id) REFERENCES categoria(id) );

INSERT INTO terapia (nombre, precio, stock, categoria_id) VALUES 
('Reiki', 15000.00, 5, 1), 
('Magnified Healing', 18000.00, 5, 1), 
('Registros Akáshicos', 12000.00, 2, 2), 
('Tarot', 10000.00, 4, 2), 
('Meditación', 9000.00, 3, 3);
