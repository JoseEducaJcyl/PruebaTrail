DROP DATABASE IF EXISTS trail;
CREATE DATABASE trail CHARACTER SET utf8mb4;
USE trail;

CREATE TABLE organizador (
    idorganizador INT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(100) NOT NULL,
    telefono      VARCHAR(20)
);

CREATE TABLE carrera (
    idcarrera     INT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(100) NOT NULL,
    distancia_km  INT NOT NULL,
    fecha         DATE NOT NULL,
    idorganizador INT NOT NULL,
    FOREIGN KEY (idorganizador) REFERENCES organizador(idorganizador)
);

CREATE TABLE corredor (
    idcorredor    INT AUTO_INCREMENT PRIMARY KEY,
    DNIcorredor   VARCHAR(10) NOT NULL,
    nombre        VARCHAR(100) NOT NULL,
    telefono      VARCHAR(20)
);

CREATE TABLE inscripcion (
    idinscripcion  INT AUTO_INCREMENT PRIMARY KEY,
    idcarrera      INT NOT NULL,
    idcorredor     INT NOT NULL,
    dorsal         INT NOT NULL,
    tiempo_minutos INT NULL,
    UNIQUE (idcarrera, idcorredor),
    UNIQUE (idcarrera, dorsal),
    FOREIGN KEY (idcarrera)  REFERENCES carrera(idcarrera),
    FOREIGN KEY (idcorredor) REFERENCES corredor(idcorredor)
);

CREATE TABLE patrocinador (
    idpatrocinador INT AUTO_INCREMENT PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    telefono       VARCHAR(20)
);

CREATE TABLE patrocinio (
    idpatrocinio   INT AUTO_INCREMENT PRIMARY KEY,
    idcarrera      INT NOT NULL,
    idpatrocinador INT NOT NULL,
    importe        INT NOT NULL,
    tipo           VARCHAR(30) NOT NULL,
    UNIQUE (idcarrera, idpatrocinador),
    FOREIGN KEY (idcarrera)      REFERENCES carrera(idcarrera),
    FOREIGN KEY (idpatrocinador) REFERENCES patrocinador(idpatrocinador)
);

INSERT INTO organizador (idorganizador, nombre, telefono) VALUES
(1, 'Club Montaña Sierra Norte', '600111222'),
(2, 'Trail Picos Asociación',    '600333444'),
(3, 'Deportes Valle Alto',       '600555666');

INSERT INTO carrera (idcarrera, nombre, distancia_km, fecha, idorganizador) VALUES
(1, 'Trail del Pico Lobo',       21, '2026-05-17', 1),
(2, 'Ultra Picos de Europa',     65, '2026-09-12', 2),
(3, 'Carrera del Hayedo',        12, '2026-10-25', 1),
(4, 'Kilómetro Vertical Cumbre',  5, '2027-04-11', 3),
(5, 'Trail Nocturno del Valle',  15, '2027-06-19', 3),
(6, 'Subida a la Ermita',         8, '2027-06-19', 2);

INSERT INTO corredor (idcorredor, DNIcorredor, nombre, telefono) VALUES
                                                                     (1, '12345678Z', 'Lucía Martín',   '611000001'),
                                                                     (2, '23456789D', 'Javier Ortega',  '611000002'),
                                                                     (3, '34567890V', 'Marta Gil',      '611000003'),
                                                                     (4, '45678901H', 'Daniel Romero',  '611000004'),
                                                                     (5, '56789012B', 'Sara Navarro',   '611000005'),
                                                                     (6, '67890123X', 'Hugo Serrano',   '611000006'),
                                                                     (7, '78901234R', 'Elena Vidal',    '611000007'),
                                                                     (8, '89012345W', 'Pablo Cano',     '611000008');

-- Las carreras 4 y 5 no tienen inscripciones: sirven para probar el borrado.
-- Las carreras 5 y 6 son el mismo día: el corredor 3 (inscrito en la 6) no puede apuntarse a la 5
INSERT INTO inscripcion (idcarrera, idcorredor, dorsal, tiempo_minutos) VALUES
(1, 1, 101, 128),
(1, 2, 102, 117),
(1, 3, 103, 141),
(1, 4, 104, NULL),
(2, 2, 201, 512),
(2, 5, 202, 547),
(2, 6, 203, NULL),
(3, 1, 301, 63),
(3, 7, 302, 71),
(6, 3, 601, NULL);

INSERT INTO patrocinador (idpatrocinador, nombre, telefono) VALUES
(1, 'Zapatillas Cumbre',  '910000001'),
(2, 'Aguas del Manantial','910000002'),
(3, 'Frutos Secos La Era','910000003'),
(4, 'Seguros Altura',     '910000004'),
(5, 'Óptica Horizonte',   '910000005');

INSERT INTO patrocinio (idcarrera, idpatrocinador, importe, tipo) VALUES
(1, 1, 3000, 'principal'),
(1, 2,  800, 'colaborador'),
(2, 4, 5000, 'principal'),
(2, 3,  600, 'proveedor'),
(3, 2,  500, 'colaborador'),
(4, 1, 1200, 'principal'),
(4, 3,  300, 'proveedor');
