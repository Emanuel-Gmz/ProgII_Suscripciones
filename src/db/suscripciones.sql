CREATE DATABASE suscripciones;
USE suscripciones;


CREATE TABLE suscripciones (
    codigo_suscripcion INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    dias_vigencia INT NOT NULL,
    tipo_suscripcion ENUM('ESTANDAR', 'PREMIUM', 'FAMILIAR') NOT NULL,
    pin_acceso_parental INT DEFAULT NULL
);


INSERT INTO suscripciones (id_usuario, dias_vigencia, tipo_suscripcion) 
VALUES (1, 30, 'ESTANDAR');

INSERT INTO suscripciones (id_usuario, dias_vigencia, tipo_suscripcion) 
VALUES (2, 365, 'PREMIUM');

INSERT INTO suscripciones (id_usuario, dias_vigencia, tipo_suscripcion, pin_acceso_parental) 
VALUES (101, 180, 'FAMILIAR', 1234);