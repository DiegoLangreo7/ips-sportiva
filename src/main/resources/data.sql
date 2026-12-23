-- Insertar en la tabla Usuarios
INSERT INTO Usuarios (dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES 
('34567890C', 'Diego', 'Jitmuangon', '600345678', 'La Felguera City', '2004-11-12'),
('45678901D', 'Nicolas', 'Sälcedo', '600456789', 'La Felguera City', '1992-07-23'),
('56789012E', 'Oscar', 'Cerebro', '600567890', 'Villapendi 112', '1988-11-14'),
('67890123F', 'Davit', 'Covian', '600678901', 'Sal de Berbes 202', '1979-05-30'),
('78901234G', 'Yeray', 'Rodriguez', '600789012', 'Pijo Canalla 404', '1995-09-12'),
('89012345H', 'Miguel', 'Gutierrez', '600890123', 'Ronda Norte 505', '1983-04-18'),
('90123456I', 'Pablo', 'Suarez-Otero', '600901234', 'Paseo del Parque 606', '1991-03-03'),
('01234567J', 'Aitor', 'Boom', '600012345', 'Calle Models 707', '1987-12-21'),
('23456789A', 'Guti', 'Hernandez', '600234567', 'Calle del Sol 123', '1984-03-15'),
('34567890B', 'Raul', 'Gonzalez', '600345678', 'Avenida de la Luna 234', '1990-06-22'),
('45678901C', 'Pedro', 'Ruiz', '600456789', 'Calle Primavera 345', '1982-11-05'),
('56789012D', 'Juan', 'Otero', '600567890', 'Calle de la Paz 456', '1994-01-12'),
('67890123E', 'Gaspar', 'Campos', '600678901', 'Calle del Viento 567', '1986-10-29'),
('78901234F', 'Jonathan', 'Dubasin', '600789012', 'Ronda del Mar 678', '1989-08-17'),
('89012345G', 'Victor', 'Campuzano', '600890123', 'Calle de los Olivos 789', '1992-02-02'),
('90123456H', 'Lander', 'Olaetxea', '600901234', 'Plaza de la Luz 890', '1981-04-25'),
('01234567I', 'Nacho', 'Mendez', '600012345', 'Avenida del Río 901', '1990-09-03'),
('23456789B', 'Guille', 'Rosas', '600234568', 'Calle de las Flores 123', '1991-07-13'),
('34567890D', 'Rober', 'Pier', '600345679', 'Avenida de la Ciencia 456', '1985-02-20'),
('45678901E', 'Cote', 'Valdes', '600456780', 'Camino Real 789', '1990-10-11'),
('56789012F', 'Ruben', 'Yañez', '600567891', 'Calle de la Sierra 321', '1987-05-15'),
('67890123G', 'Laura', 'Pérez', '600678902', 'Avenida del Bosque 654', '1995-06-30'),
('78901234H', 'Fernando', 'Garcia', '600789013', 'Paseo del Prado 987', '1983-01-22'),
('89012345I', 'Patricia', 'Sánchez', '600890124', 'Calle del Carmen 111', '1992-03-19'),
('90123456J', 'Javier', 'Jiménez', '600901235', 'Calle de la Luna 222', '1988-08-29'),
('01234567K', 'Monica', 'Vega', '600012346', 'Avenida del Sol 333', '1991-12-01'),
('12345000K', 'Elena', 'Morales', '600123400', 'Calle Estrella 808', '1993-08-08'),
('71781888S', 'Yeray', 'Rodriguez', '610884132', 'Turón', '2002-08-29');

-- Insertar en la tabla Usuarios para el sporting atletico
INSERT INTO Usuarios (id, dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES 
(701, '12345678Z', 'Carlos', 'Fernandez', '600123456', 'Madrid Centro', '2000-05-14'),
(702, '23456789Z', 'Luis', 'Martinez', '600234567', 'Barcelona Norte', '2001-06-23'),
(703, '34513890Z', 'Paco', 'Paquez', '600345678', 'La Felguera City', '2004-11-12'),
(704, '45678901Z', 'Javier', 'Lopez', '600456789', 'Valencia Este', '1999-12-30'),
(705, '56789012Z', 'Andres', 'Garcia', '600567890', 'Sevilla Sur', '2003-07-18'),
(706, '67890123Z', 'Pablo', 'Torres', '600678901', 'Bilbao Oeste', '1998-03-25'),
(707, '78901234Z', 'Alberto', 'Ruiz', '600789012', 'Zaragoza Centro', '2002-09-10'),
(708, '89012345Z', 'Sergio', 'Ramirez', '600890123', 'Malaga Costa', '1997-11-04'),
(709, '90123456Z', 'Daniel', 'Herrera', '600901234', 'Granada Sierra', '2005-01-15'),
(710, '01234567Z', 'Juan', 'Moreno', '600012345', 'Oviedo Centro', '2000-10-22'),
(711, '10987654Z', 'Adrian', 'Sanchez', '600987654', 'Santander Playa', '2001-02-28');


-- Insertar en la tabla Credenciales, usando los IDs generados para Usuarios 
INSERT INTO Credenciales (id, usuario, contrasena, rol) VALUES
(1, 'admin', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Administrador'),
(2, 'gerente', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Gerente'),
(3, 'director_deportivo', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Director deportivo'),
(4, 'medico', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Medico'),
(5, 'accionista', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Accionista'),
(6, 'entrenador', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Entrenador'),
(7, 'director_comunicaciones', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Director de comunicaciones'),
(8, 'gestor_instalaciones', '6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b', 'Gestor de instalaciones');

-- Insertar en la tabla Empleados, usando los IDs generados en Usuarios
INSERT INTO Empleados (id, posicion, salario, es_deportivo) VALUES 
(9, 'Entrenador', 2500.00, 1),
(10, 'Entrenador', 2500.00, 1),
(11, 'Gerente', 2000.00, 0),
(12, 'Jugador', 2000.00, 1),
(13, 'Jugador', 2000.00, 1),
(14, 'Jugador', 2000.00, 1),
(15, 'Jugador', 2000.00, 1),
(16, 'Jugador', 2000.00, 1),
(17, 'Jugador', 2000.00, 1),
(18, 'Jugador', 2000.00, 1),
(19, 'Jugador', 2000.00, 1),
(20, 'Jugador', 2000.00, 1),
(21, 'Jugador', 2000.00, 1),
(28, 'Jugador', 2000.00, 1),
(27, 'Entrenador', 2500.00, 1),
(22, 'Entrenador', 2500.00, 1),
(701,'Jugador', 2000.00, 1),
(702, 'Jugador', 2000.00, 1),
(703,'Jugador', 2000.00, 1),
(704,'Jugador', 2000.00, 1),
(705, 'Jugador', 2000.00, 1),
(706, 'Jugador', 2000.00, 1),
(707, 'Jugador', 2000.00, 1),
(708, 'Jugador', 2000.00, 1),
(709,'Jugador', 2000.00, 1),
(710,'Jugador', 2000.00, 1),
(711, 'Jugador', 2000.00, 1);

INSERT INTO Es_Jugador(id_jugador, id_equipo) VALUES
(11, 1),
(12, 1),
(13, 1),
(14, 1),
(15, 1),
(16, 1),
(17, 1),
(18, 1),
(19, 1),
(20, 1),
(21, 1),
(28,1),
(701, 2),
(702, 2),
(703, 2),
(704, 2),
(705, 2),
(706, 2),
(707, 2),
(708, 2),
(709, 2),
(710, 2),
(711, 2);


INSERT INTO lesion(jugador_id, lugar, tipo, tiempo, fecha) VALUES
(28, 'Sporting vs Barcelona', 'Esguince', 4,  '2024-01-01');

INSERT INTO lesion_evolucion(lesion_id, estado, explicacion, tiempo, fecha) VALUES
(1, 'Recuperación', 'Los ligamentos se han recuperadoa buen ritmo', 2,  '2024-01-10');

-- Insertar en la tabla Accionistas (asumiendo que el usuario con id = 2 es accionista)
INSERT INTO Accionistas (id, estado) VALUES 
(5, 0);

-- Insertar en la tabla Horarios
INSERT INTO Horarios (h_inicio, h_fin, fecha) VALUES 
('08:00', '10:00', '2024-12-1'),
('10:00', '12:00', '2024-12-1'),
('12:00', '14:00', '2024-12-1'),
('14:00', '16:00', '2024-12-1'),
('16:00', '18:00', '2024-12-1'),
('18:00', '20:00', '2024-12-1'),
('21:00', '23:00', '2024-01-01'),
('21:00', '23:00', '2024-01-02');

-- Insertar en la tabla Instalaciones
INSERT INTO Instalaciones (nombre_instalacion) VALUES 
('Enrique Castro Quini'),
('Ganzabal'),
('Campo filial'),
( 'Campo de entrenamiento 1'),
( 'Campo de entrenamiento 2'),
( 'Campo del barrio literalmente');

-- Insertar en la tabla Equipos (usando los IDs de los empleados entrenadores)
INSERT INTO Equipos (nombre, es_profesional, es_primer_equipo, id_primer_entrenador, id_segundo_entrenador) VALUES 
('Real Sporting Gijon', 1, 1, 9, 10),
('Sporting Atletico', 1, 1, 9, 10),
('Real Madrid', 1, 1, 9, 10),
('Atlético de Madrid', 1, 1, 9, 10),
('Sevilla FC', 1, 1, 9, 10),
('Valencia CF', 1, 1, 9, 10),
('Real Betis', 1, 1, 9, 10),
('Villarreal CF', 1, 1, 9, 10),
('Athletic Bilbao', 1, 1, 9, 10),
('Real Sociedad', 1, 1, 9, 10),
('Celta Vigo', 1, 1, 9, 10),
('Granada CF', 1, 1, 9, 10),
('Osasuna', 1, 1, 9, 10),
('Espanyol', 1, 1, 9, 10),
('Getafe', 1, 1, 9, 10),
('Rayo Vallecano', 1, 1, 9, 10);

-- Insertar en la tabla Asignacion_Empleados
INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES 
(23, 1, 'TRABAJO', 'DIARIO'),
(24, 2, 'ENTREVISTA', 'SEMANAL');

-- Insertar en la tabla Partidos (asumiendo el equipo local con id 1 y horario con id 1)
INSERT INTO Partidos (nombre_equipo_visitante, id_equipo_local, id_horario, es_importante) VALUES 
('Equipo Visitante', 1, 1, 1),
('Barcelona',1, 7, 1),
('Madrid',1, 8, 1);



INSERT INTO jugador_estadisticas_partido (jugador_id, partido_id, minutos) 
VALUES 
(14, 1, 85); -- Dubasin

-- Insertar eventos para "Dubasin"
INSERT INTO jugador_evento (id, evento, minuto) 
VALUES 
(1, 'Gol', 12),
(1, 'Asistencia', 50),
(1, 'Amarilla', 70),
(1, 'Roja', 83);

-- Insertar en la tabla Facturas
INSERT INTO Facturas (importe, fecha_venta, concepto) VALUES 
(150.00, '2024-02-15', 'MERCHANDISING'),
(200.00, '2024-03-10', 'ENTRADA'),
(35.00, '2024-10-03', 'ENTRADA'),
(200.00, '2024-10-04', 'INSTALACION'),
(60.00, '2024-10-05', 'ENTRADA'),
(150.00, '2024-10-06', 'INSTALACION'),
(45.00, '2024-10-07', 'ENTRADA');

-- Insertar en la tabla Facturas
INSERT INTO Facturas (importe, fecha_venta, concepto) VALUES 
(100.00, '2024-01-01', 'ENTRADA'),
(150.00, '2024-01-01', 'INSTALACION'),
(120.00, '2024-01-02', 'ENTRADA'),
(200.00, '2024-01-03', 'MERCHANDISING'),
(50.00, '2024-01-04', 'ENTRADA'),
(180.00, '2024-01-05', 'INSTALACION'),
(130.00, '2024-01-06', 'ENTRADA'),
(9000.00, '2024-01-06', 'FICHAJE'),
(200.00, '2024-01-07', 'MERCHANDISING'),
(250.00, '2024-01-08', 'SUPLEMENTO'),
(100.00, '2024-01-09', 'ENTRADA'),
(150.00, '2024-01-10', 'INSTALACION'),
(75.00, '2024-01-11', 'ENTRADA'),
(1800.00, '2024-01-12', 'TRASPASO'),
(120.00, '2024-01-13', 'ENTRADA'),
(160.00, '2024-01-14', 'ACCIONES'),
(200.00, '2024-01-15', 'ENTRADA'),
(90.00, '2024-01-16', 'SUPLEMENTO'),
(80.00, '2024-01-17', 'INSTALACION'),
(150.00, '2024-01-18', 'ENTRADA'),
(1700.00, '2024-01-19', 'FICHAJE'),
(140.00, '2024-01-20', 'MERCHANDISING'),
(60.00, '2024-01-21', 'INSTALACION'),
(210.00, '2024-01-22', 'ENTRADA'),
(100.00, '2024-01-23', 'SUPLEMENTO'),
(150.00, '2024-01-24', 'ENTRADA'),
(200.00, '2024-01-25', 'ACCIONES'),
(120.00, '2024-01-26', 'ENTRADA'),
(90.00, '2024-01-27', 'INSTALACION'),
(130.00, '2024-01-28', 'ENTRADA'),
(1600.00, '2024-01-29', 'TRASPASO'),
(180.00, '2024-01-30', 'INSTALACION');

-- Insertar en la tabla Entradas (asumiendo el partido con id 1)
INSERT INTO Entradas (tribuna, seccion, fila, asientos, asientoInicial, asientoFinal, precio, id_partido) VALUES 
('A', 'Norte', 10, 5, 1, 5, 30, 1);

-- Insertar en la tabla Merchandising
INSERT INTO Merchandising (nombre, tipo, precio) VALUES
('Camiseta Verde', 'CAMISETAS', 19.99),
('Camiseta Negra', 'CAMISETAS', 17.50),
('Camiseta Azul', 'CAMISETAS', 18.75),
('Camiseta Amarilla', 'CAMISETAS', 20.00),
('Camiseta Gris', 'CAMISETAS', 16.80),
('Pantalon Deportivo', 'PANTALONES', 40.00),
('Pantalon Cargo', 'PANTALONES', 45.99),
('Pantalon de Vestir', 'PANTALONES', 55.50),
('Pantalon Corto', 'PANTALONES', 25.75),
('Pantalon Chino', 'PANTALONES', 48.99),
('Medias de Algodon', 'MEDIAS', 6.50),
('Medias Negras', 'MEDIAS', 8.00),
('Medias Deportivas', 'MEDIAS', 10.20),
('Medias de Rayas', 'MEDIAS', 7.75),
('Medias Termicas', 'MEDIAS', 9.50),
('Mochila Escolar', 'MOCHILAS', 35.00),
('Mochila de Cuero', 'MOCHILAS', 70.00),
('Mochila Urbana', 'MOCHILAS', 45.99),
('Mochila de Viaje', 'MOCHILAS', 55.75),
('Mochila Plegable', 'MOCHILAS', 30.50),
('Bufanda de Algodón', 'BUFANDAS', 18.00),
('Bufanda a Cuadros', 'BUFANDAS', 25.99),
('Bufanda de Lana', 'BUFANDAS', 27.50),
('Bufanda Negra', 'BUFANDAS', 20.75),
('Bufanda Estampada', 'BUFANDAS', 22.00),
('Camiseta Manga Larga', 'CAMISETAS', 21.50),
('Camiseta sin Mangas', 'CAMISETAS', 15.75),
('Pantalon Slim Fit', 'PANTALONES', 52.50),
('Pantalon de Mezclilla', 'PANTALONES', 47.99),
('Bufanda de Terciopelo', 'BUFANDAS', 30.00);

-- Insertar en la tabla VentasMerchandising
INSERT INTO VentasMerchandising (factura_id, merch_id, cantidad) VALUES 
(1, 1, 2),
(1, 2, 1);

insert into acciones (accionista_id) values (5),(5),(5);

insert into campañas (acciones_totales, acciones_disponibles, estado, fase_actual) values
	(9, 9, 1, 3);
insert into precampañas (campaña_id, accionista_id, acciones_restantes) values (1, 5, 3);
insert into acciones (campaña_id) values (1),(1),(1),(1),(1),(1),(1),(1),(1);



INSERT INTO Noticias (titulo, contenido, imagen) VALUES
('Nuevas medidas en educación', 'El gobierno ha propuesto una serie de reformas educativas que prometen mejorar el sistema de enseñanza a nivel nacional.', 'src/main/resources/img/imagen1.jpg'),
('Exposición de arte moderno', 'La galería de arte local albergará una exposición de arte moderno hasta el próximo mes.', 'src/main/resources/img/imagen2.jpg'),
('Avances en tecnología médica', 'Una nueva técnica permite mejorar la precisión de los diagnósticos a través de la inteligencia artificial.', 'src/main/resources/img/imagen3.jpg'),
('Clima extremo en el norte', 'Las condiciones meteorológicas en el norte del país han empeorado, provocando fuertes lluvias y vientos.', NULL),
('Festival de música anual', 'El festival de música anual ha comenzado y cuenta con artistas de todo el mundo en una celebración de la diversidad cultural.', 'src/main/resources/img/imagen3.jpg'),
('Nueva serie en plataforma de streaming', 'La plataforma ha lanzado una nueva serie que se ha vuelto popular en pocos días.', NULL),
('Conferencia sobre cambio climático', 'Expertos en cambio climático se reúnen para debatir sobre los efectos y soluciones a la crisis ambiental.', NULL),
('Torneo de ajedrez mundial', 'El campeonato mundial de ajedrez está en su fase final y los mejores jugadores se disputan el título.', 'src/main/resources/img/imagen1.jpg'),
('Novedades en el mundo del automovilismo', 'Las últimas novedades en automóviles eléctricos están revolucionando el mercado.', 'src/main/resources/img/imagen2.jpg'),
('Investigación sobre energías renovables', 'Se ha publicado un estudio detallado sobre la eficiencia de las energías renovables en el sector industrial.', NULL),
('Competición internacional de videojuegos', 'Gamers de todo el mundo se han reunido para la competición más esperada del año.', 'src/main/resources/img/imagen3.jpg'),
('Subida en el precio del petróleo', 'El precio del petróleo ha experimentado un aumento significativo debido a factores internacionales.', NULL),
('Campaña de reforestación', 'Una organización ha lanzado una campaña para plantar árboles en zonas afectadas por la deforestación.', 'src/main/resources/img/imagen3.jpg'),
('Descubrimientos en arqueología', 'Un equipo de arqueólogos ha hecho hallazgos que podrían cambiar la historia conocida de la región.', NULL),
('Incremento en el turismo local', 'Las cifras de turismo local han aumentado en el último año, fortaleciendo la economía de la región.', NULL),
('Nuevo programa de reciclaje', 'El municipio ha implementado un nuevo programa para incentivar el reciclaje en las comunidades.', NULL),
('Jornada de donación de sangre', 'Hospitales y centros de salud organizan una jornada para incentivar la donación de sangre y salvar vidas.', NULL),
('Desarrollo de una vacuna innovadora', 'Científicos anuncian avances en una nueva vacuna que podría mejorar la inmunización contra diversas enfermedades.', 'src/main/resources/img/imagen2.jpg'),
('Aumento de empleos en tecnología', 'La industria tecnológica experimenta un crecimiento que ha generado más empleos y nuevas oportunidades laborales.', NULL),
('Festival de cine internacional', 'El festival reúne a cineastas de todo el mundo y presenta estrenos exclusivos.', NULL);


-- Ejemplos para Tareas de Jardineros

-- Insertamos jardineros (tanto en la tabla Usuarios como en Empleados)
INSERT INTO Usuarios (id, dni, nombre, apellido, telefono, direccion, fecha_nacimiento) VALUES 
(900, '1A', 'Paco', 'Fran', '984989452', 'Plaza Mayor 303', '1895-05-30'),
(901, '2A', 'Carmen', 'Polo', '984989452', 'Plaza Mayor 303', '1900-05-30');

INSERT INTO Empleados (id, posicion, salario, es_deportivo) VALUES 
(900, 'Jardinería', 3500.00, 0),
(901, 'Jardinería', 3000.00, 0);

-- Insertamos sus horarios de trabajo
INSERT INTO Horarios (id, h_inicio, h_fin, fecha) VALUES 
(1000, '08:00', '10:00', 'Lunes'),
(1001, '10:00', '18:00', '2024-11-30'),
(1002, '15:00', '16:00', '2024-11-10');

INSERT INTO Asignacion_Empleados (empleado_id, horario_id, tipo_reserva, tipo_horario) VALUES 
(900, 1000, 'TRABAJO', 'SEMANAL'),
(901, 1001, 'TRABAJO', 'DIARIO'),
(901, 1002, 'TRABAJO', 'SEMANAL');

--Insertamos un entrenamiento en una instalación para un equipo en un horario asignado a un jardinero
-- Entrenamiento del Sporting en 'Campo de entrenamiento 2' de 15:00 - 16:00
INSERT INTO Asignacion_entrenamiento (horario_id, equipo_id, instalacion_id) VALUES
(1002, 1, 5);

--Jugadores disponibles para su compra online 
INSERT INTO Jugador_En_Venta (dni, nombre, apellido, fecha_nacimiento, telefono, salario, precio, Equipo) VALUES
('1234567890JV', 'Carlos', 'Ramírez', '1995-04-12', '612345678', 1500000.0, 5000000.0, 'Real Madrid'),
('2345678901JV', 'Juan', 'González', '1993-08-19', '623456789', 1200000.0, 4500000.0, 'Barcelona'),
('3456789012JV', 'Pedro', 'Pérez', '1996-02-25', '634567890', 1800000.0, 7000000.0, 'Atlético Madrid'),
('4567890123JV', 'Luis', 'López', '1994-11-07', '645678901', 1600000.0, 5500000.0, 'Sevilla FC'),
('5678901234JV', 'José', 'Martínez', '1997-01-15', '656789012', 1400000.0, 4000000.0, 'Valencia CF'),
('6789012345JV', 'Marta', 'Fernández', '1994-03-30', '667890123', 1100000.0, 3500000.0, 'Real Betis'),
('7890123456JV', 'Alberto', 'García', '1998-07-22', '678901234', 1250000.0, 3000000.0, 'Villarreal CF'),
('8901234567JV', 'Sofía', 'Rodríguez', '1995-12-04', '689012345', 1000000.0, 4200000.0, 'Athletic Bilbao'),
('9012345678JV', 'Antonio', 'Hernández', '1992-05-17', '690123456', 2000000.0, 7500000.0, 'Real Sociedad'),
('0123456789JV', 'Isabel', 'Álvarez', '1996-10-03', '701234567', 1300000.0, 4500000.0, 'Celta Vigo'),
('1239874560JV', 'Ricardo', 'Castro', '1994-12-12', '712345678', 1700000.0, 6000000.0, 'Espanyol'),
('2349875671JV', 'Fernando', 'Vázquez', '1993-09-09', '723456789', 1450000.0, 4600000.0, 'Getafe CF'),
('3459876782JV', 'Patricia', 'Gómez', '1997-06-21', '734567890', 1050000.0, 3800000.0, 'Granada CF'),
('4569877893JV', 'Miguel', 'Torres', '1992-11-02', '745678901', 1900000.0, 8000000.0, 'Real Valladolid'),
('5679878904JV', 'Cristina', 'Morales', '1998-05-30', '756789012', 1100000.0, 3500000.0, 'Mazorca');

