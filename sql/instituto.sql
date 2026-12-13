CREATE DATABASE IF NOT EXISTS instituto
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE instituto;

-- Se eliminan si ya existían para evitar duplicados o Error 1062 al reejecutar
DROP TABLE IF EXISTS asignaturas;
DROP TABLE IF EXISTS estudiantes;

CREATE TABLE estudiantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(5,2) NOT NULL
);

INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio) VALUES
    ('Ana', 'Lopez', 'Software', 20, 9.20),
    ('Luis', 'Perez', 'Redes', 21, 8.50),
    ('Andres', 'Llunda', 'Medicina', 21, 10.00),
    ('Martha', 'Gonza', 'Redes', 21, 8.50),
    ('Jose', 'Jalan', 'Marketing', 25, 6.50);

CREATE TABLE asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL,
    horas INT NOT NULL
);

INSERT INTO asignaturas (codigo, nombre, creditos, horas) VALUES
    ('POO01', 'Programación Orientada a Objetos', 4, 64),
    ('SO01', 'Sistemas Operativos', 3, 48),
    ('BD01', 'Base de Datos', 4, 64),
    ('DM01', 'Desarrollo Móvil', 4, 64);

SELECT * FROM estudiantes;
SELECT * FROM asignaturas;