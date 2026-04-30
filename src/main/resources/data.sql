-- ============================================================
-- DATOS DE PRUEBA: Base de datos cine
-- Aplicación Filmografía v1.0.0
-- ============================================================

-- ----------------------
-- Películas de prueba
-- ----------------------

-- Steven Spielberg
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Steven Spielberg', 'La lista de Schindler', '1993-12-15 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Steven Spielberg', 'Salvar al soldado Ryan', '1998-07-24 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Steven Spielberg', 'Jurassic Park', '1993-06-11 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Steven Spielberg', 'E.T. el extraterrestre', '1982-06-11 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Steven Spielberg', 'Indiana Jones: En busca del arca perdida', '1981-06-12 00:00:00');

-- Christopher Nolan
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Christopher Nolan', 'Interstellar', '2014-11-07 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Christopher Nolan', 'El caballero oscuro', '2008-07-18 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Christopher Nolan', 'Origen', '2010-07-16 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Christopher Nolan', 'Dunkerque', '2017-07-21 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Christopher Nolan', 'Oppenheimer', '2023-07-21 00:00:00');

-- Quentin Tarantino
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Quentin Tarantino', 'Pulp Fiction', '1994-10-14 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Quentin Tarantino', 'Kill Bill: Volumen 1', '2003-10-10 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Quentin Tarantino', 'Django desencadenado', '2012-12-25 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Quentin Tarantino', 'Malditos bastardos', '2009-08-21 00:00:00');

-- Pedro Almodóvar
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Pedro Almodóvar', 'Todo sobre mi madre', '1999-04-16 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Pedro Almodóvar', 'Volver', '2006-03-17 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Pedro Almodóvar', 'Dolor y gloria', '2019-03-22 00:00:00');

-- Alejandro González Iñárritu
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Alejandro González Iñárritu', 'Birdman', '2014-10-17 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Alejandro González Iñárritu', 'El renacido', '2015-12-25 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Alejandro González Iñárritu', 'Amores perros', '2000-06-16 00:00:00');

-- Martin Scorsese
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Martin Scorsese', 'Goodfellas', '1990-09-19 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Martin Scorsese', 'El lobo de Wall Street', '2013-12-25 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Martin Scorsese', 'Taxi Driver', '1976-02-08 00:00:00');
INSERT INTO pelicula (director, titulo, fecha) VALUES ('Martin Scorsese', 'Los asesinos de la luna', '2023-10-20 00:00:00');

-- ----------------------
-- Usuarios administradores
-- ----------------------
-- Credenciales: admin / admin123
INSERT INTO usuario (login, clave) VALUES ('admin', 'admin123');
-- Credenciales: root / root123
INSERT INTO usuario (login, clave) VALUES ('root', 'root123');
-- Credenciales: usuario / usuario
INSERT INTO usuario (login, clave) VALUES ('usuario', 'usuario');
