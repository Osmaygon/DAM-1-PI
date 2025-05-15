CREATE DATABASE IF NOT EXISTS LoginRegistro;
USE LoginRegistro;

-- Eliminar tablas previas si existen
DROP TABLE IF EXISTS favoritos;
DROP TABLE IF EXISTS notificar;
DROP TABLE IF EXISTS rellenar;
DROP TABLE IF EXISTS incidencias;
DROP TABLE IF EXISTS preguntas_seguridad;
DROP TABLE IF EXISTS USERS;
DROP TABLE IF EXISTS ayuda;

-- Crear la tabla de usuarios
CREATE TABLE USERS (
  USR VARCHAR(200) NOT NULL,
  nickname TEXT NOT NULL,
  ROL VARCHAR(100) NOT NULL,
  campus TEXT,
  PWD VARCHAR(200) NOT NULL,
  imagen_opcio BLOB,
  PRIMARY KEY (USR)
);

-- Crear la tabla de preguntas de seguridad
CREATE TABLE preguntas_seguridad (
  id_pregunta INT NOT NULL AUTO_INCREMENT,
  texto_seguridad TEXT NOT NULL,
  PRIMARY KEY (id_pregunta)
);

-- Crear la tabla de relaciones entre usuarios y respuestas de seguridad
CREATE TABLE rellenar (
  usuario_correo VARCHAR(200) NOT NULL,
  preguntas_seguridad_id_pregunta INT NOT NULL,
  respuesta TEXT NOT NULL,
  PRIMARY KEY (usuario_correo, preguntas_seguridad_id_pregunta),
  FOREIGN KEY (usuario_correo) REFERENCES USERS (USR),
  FOREIGN KEY (preguntas_seguridad_id_pregunta) REFERENCES preguntas_seguridad (id_pregunta)
);

-- Crear la tabla de incidencias
CREATE TABLE incidencias (
  id_incidencia INT NOT NULL AUTO_INCREMENT,
  nombre TEXT NOT NULL,
  estado TEXT NOT NULL,
  edificio TEXT,
  foto LONGBLOB NOT NULL,
  piso TEXT,
  descripcion TEXT NOT NULL,
  aula TEXT,
  justificacion TEXT,
  fecha DATE NOT NULL,
  campus TEXT NOT NULL,
  ranking INT NOT NULL,
  USR VARCHAR(200) NOT NULL,
  usuario_correo VARCHAR(200),
  me_gusta INT NOT NULL,
  PRIMARY KEY (id_incidencia),
  FOREIGN KEY (usuario_correo) REFERENCES USERS (USR)
);

-- Crear la tabla de favoritos
CREATE TABLE favoritos (
  incidencias_id_incidencia INT NOT NULL,
  usuario_correo VARCHAR(200) NOT NULL,
  PRIMARY KEY (incidencias_id_incidencia, usuario_correo),
  FOREIGN KEY (incidencias_id_incidencia) REFERENCES incidencias (id_incidencia),
  FOREIGN KEY (usuario_correo) REFERENCES USERS (USR)
);

-- Crear la tabla de notificaciones
CREATE TABLE notificar (
  incidencias_id_incidencia INT NOT NULL,
  usuario_correo VARCHAR(200) NOT NULL,
  PRIMARY KEY (incidencias_id_incidencia, usuario_correo),
  FOREIGN KEY (incidencias_id_incidencia) REFERENCES incidencias (id_incidencia),
  FOREIGN KEY (usuario_correo) REFERENCES USERS (USR)
);

-- Crear la tabla de ayuda
CREATE TABLE ayuda (
  pregunta TEXT NOT NULL,
  respuesta TEXT NOT NULL
);

-- Insertar datos en la tabla usuario
INSERT INTO USERS (USR, nickname, ROL, campus, PWD) VALUES
('user1@email.com', 'nick1', 'U', 'Campus Norte', 'pass123'),
('user2@email.com', 'nick2', 'A', 'Campus Sur', 'pass456'),
('user3@email.com', 'nick3', 'U', 'Campus Este', 'pass789'),
('user4@email.com', 'nick4', 'A', 'Campus Oeste', 'pass101'),
('user5@email.com', 'nick5', 'U', 'Campus Central', 'pass202'),
('gabi', 'gabi', 'U', 'Campus Central', '6b51d431df5d7f141cbececcf79edf3dd861c3b4069f0b11661a3eefacbba918');

-- Insertar datos en la tabla preguntas_seguridad
INSERT INTO preguntas_seguridad (id_pregunta, texto_seguridad) VALUES
(1, '¿Cuál es el nombre de tu primera mascota?'),
(2, '¿Cuál es el nombre de tu escuela primaria?'),
(3, '¿En qué ciudad naciste?'),
(4, '¿Cuál es tu color favorito?'),
(5, '¿Cuál es el nombre de tu mejor amigo de la infancia?');

-- Insertar datos en la tabla rellenar
INSERT INTO rellenar (usuario_correo, preguntas_seguridad_id_pregunta, respuesta) VALUES
('user1@email.com', 1, 'Firulais'),
('user2@email.com', 2, 'San José'),
('user3@email.com', 3, 'Madrid'),
('user4@email.com', 4, 'Azul'),
('user5@email.com', 5, 'Carlos');

-- Insertar datos en la tabla incidencias
INSERT INTO incidencias (id_incidencia, nombre, estado, edificio, foto, piso, descripcion, aula, justificacion, fecha, campus, ranking, USR, usuario_correo, me_gusta) VALUES
(1, 'incidencia1', 'Abierta', 'Edificio A', NULL, '1', 'Fallo eléctrico', '101', 'Pendiente de revisión', '2025-03-11', 'Campus Norte', 5, 'user1@email.com', 'user1@email.com', 10),
(2, 'incidencia2', 'Cerrada', 'Edificio B', NULL, '2', 'Fuga de agua', '202', 'Reparado', '2025-03-10', 'Campus Sur', 3, 'user2@email.com', 'user2@email.com', 8),
(3, 'incidencia3', 'En proceso', 'Edificio C', NULL, '3', 'Aire acondicionado roto', '303', 'Revisión en curso', '2025-03-09', 'Campus Este', 4, 'user3@email.com', 'user3@email.com', 12),
(4, 'incidencia4', 'Abierta', 'Edificio D', NULL, '4', 'Problema de iluminación', '404', 'Pendiente de inspección', '2025-03-08', 'Campus Oeste', 2, 'user4@email.com', 'user4@email.com', 5),
(5, 'incidencia5', 'Cerrada', 'Edificio E', NULL, '5', 'Daño estructural', '505', 'Reparado', '2025-03-07', 'Campus Central', 1, 'user5@email.com', 'user5@email.com', 7),
(6, 'incidencia5', 'Cerrada', 'Edificio E', NULL, '5', 'Daño estructural', '505', 'Reparado', '2025-03-07', 'Campus Central', 1, 'gabi', 'gabi', 7),
(7, 'incidencia5', 'Cerrada', 'Edificio E', NULL, '5', 'Daño estructural', '505', 'Reparado', '2025-03-07', 'Campus Central', 1, 'gabi', 'gabi', 7);

-- Insertar datos en la tabla favoritos
INSERT INTO favoritos (incidencias_id_incidencia, usuario_correo) VALUES
(1, 'user1@email.com'),
(2, 'user2@email.com'),
(3, 'user3@email.com'),
(4, 'user4@email.com'),
(5, 'user5@email.com');

-- Insertar datos en la tabla notificar
INSERT INTO notificar (incidencias_id_incidencia, usuario_correo) VALUES
(1, 'user1@email.com'),
(2, 'user2@email.com'),
(3, 'user3@email.com'),
(4, 'user4@email.com'),
(5, 'user5@email.com');

-- Insertar datos en la tabla Ayuda
INSERT INTO ayuda (pregunta, respuesta) VALUES
('¿Cómo puedo restablecer mi contraseña?', 'Puedes restablecer tu contraseña desde la página de inicio de sesión, haciendo clic en "¿Olvidaste tu contraseña?".'),
('¿Dónde puedo ver el estado de una incidencia?', 'Puedes ver el estado de una incidencia en la sección "Mis incidencias" dentro de tu perfil.'),
('¿Cómo contacto con el administrador?', 'Para contactar con el administrador, ve a la sección "Ayuda" y selecciona "Contacto".'),
('¿Puedo cambiar mi correo electrónico registrado?', 'No, el correo electrónico no se puede cambiar, ya que es tu identificador único.'),
('¿Cómo puedo añadir una incidencia a favoritos?', 'Abre la incidencia y haz clic en el icono de estrella para añadirla a tus favoritos.');


-- SENTENCIAS SELECT 
-- En la aplicación se debe comparar el hash de la contraseña ingresada con el almacenado
-- Se supone que ya se ha hecho el hash en Java y se pasa como parámetro

-- 1. Login: comprobar si el usuario y contraseña coinciden, devolviendo el rol
-- SELECT ROL 
-- FROM USERS 
-- WHERE USR = 'user1@email.com' AND PWD = 'pass123';

-- 2. Login: obtener el usuario si el login es correcto
-- SELECT URS
-- FROM USERS 
-- WHERE USR = 'user3@email.com' AND PWD = 'pass101';
