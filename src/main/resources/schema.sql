DROP TABLE IF EXISTS Empleados;
DROP TABLE IF EXISTS Horarios;
DROP TABLE IF EXISTS Instalaciones;
DROP TABLE IF EXISTS Asignacion_Empleados;
DROP TABLE IF EXISTS Asignacion_Instalacion;
DROP TABLE IF EXISTS Asignacion_reserva_instalacion;
DROP TABLE IF EXISTS Equipos;
DROP TABLE IF EXISTS Es_Jugador;
DROP TABLE IF EXISTS Facturas;
DROP TABLE IF EXISTS Entradas;
DROP TABLE IF EXISTS Merchandising;
DROP TABLE IF EXISTS VentasMerchandising;
DROP TABLE IF EXISTS Entrevistas;
DROP TABLE IF EXISTS Campañas;
DROP TABLE IF EXISTS Precampañas;
DROP TABLE IF EXISTS Acciones;
DROP TABLE IF EXISTS Accionistas;
DROP TABLE IF EXISTS Usuarios;
DROP TABLE IF EXISTS Asignacion_entrenamiento;
DROP TABLE IF EXISTS Noticias;
DROP TABLE IF EXISTS Partidos;
DROP TABLE IF EXISTS Abonos;
DROP TABLE IF EXISTS Asignacion_Jardineros;
DROP TABLE IF EXISTS Credenciales;
DROP TABLE IF EXISTS Jugador_En_Venta;
DROP TABLE IF EXISTS lesion;
DROP TABLE IF EXISTS lesion_evolucion;
DROP TABLE IF EXISTS jugador_estadisticas_partido;
DROP TABLE IF EXISTS jugador_evento;



CREATE TABLE Credenciales (
	id INTEGER PRIMARY KEY,
    usuario TEXT UNIQUE,
    contrasena TEXT NOT NULL,
    rol TEXT NOT NULL,
    FOREIGN KEY (id) REFERENCES usuarios(id)
);

CREATE TABLE Partidos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre_equipo_visitante TEXT NOT NULL,
    id_equipo_local INTEGER NOT NULL,
    id_horario INTEGER NOT NULL,
    es_importante INTEGER DEFAULT 0,
    resultado text,
    FOREIGN KEY (id_equipo_local) REFERENCES Equipos(id_equipo),
    FOREIGN KEY (id_horario) REFERENCES Horarios(id)
);

CREATE TABLE jugador_estadisticas_partido (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	jugador_id integer not null,
	partido_id integer not null,
	minutos integer,
	FOREIGN KEY (jugador_id) REFERENCES Empleados(id),
	FOREIGN KEY (partido_id) REFERENCES Partidos(id)
);

CREATE TABLE jugador_evento (
	id INTEGER,
	evento text,
	minuto INTEGER,
	PRIMARY KEY (id, evento, minuto),
	FOREIGN KEY (id) REFERENCES jugador_estadisticas_partido(id)	
);

CREATE TABLE Empleados (
    id INTEGER PRIMARY KEY,
    posicion TEXT,
    salario REAL NOT NULL,
    es_deportivo INTEGER DEFAULT 0,
    FOREIGN KEY (id) REFERENCES usuarios(id)
);

CREATE TABLE Accionistas (
    id INTEGER PRIMARY KEY,
    estado INTEGER DEFAULT 0,
    FOREIGN KEY (id) REFERENCES usuarios(id)
);

CREATE TABLE Usuarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    dni TEXT unique,
    nombre TEXT,
    apellido TEXT,
    telefono TEXT,
    direccion TEXT,
    fecha_nacimiento DATE
);


CREATE TABLE Horarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    h_inicio TEXT NOT NULL,
    h_fin TEXT NOT NULL,
    fecha TEXT,
    dia TEXT
);

CREATE TABLE Instalaciones (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre_instalacion TEXT NOT NULL
);

CREATE TABLE Asignacion_Empleados (
    empleado_id INTEGER,
    horario_id INTEGER,
    tipo_reserva TEXT,
    tipo_horario TEXT,
    PRIMARY KEY (empleado_id, horario_id),
    FOREIGN KEY (empleado_id) REFERENCES Empleados(id),
    FOREIGN KEY (horario_id) REFERENCES Horarios(id),
    CHECK (tipo_reserva IN ('TRABAJO', 'ENTREVISTA')),
    CHECK (tipo_horario IN ('DIARIO', 'SEMANAL'))
);

CREATE TABLE Asignacion_Instalacion (
    instalacion_id INTEGER,
    horario_id INTEGER,
    equipo_id INTEGER,
    PRIMARY KEY (instalacion_id, horario_id, equipo_id),
    FOREIGN KEY (instalacion_id) REFERENCES Instalaciones(id),
    FOREIGN KEY (horario_id) REFERENCES Horarios(id),
    FOREIGN KEY (equipo_id) REFERENCES Equipos(id)
);

CREATE TABLE Asignacion_reserva_instalacion (
    instalacion_id INTEGER,
    horario_id INTEGER,
    nombre_usuario TEXT,
    tarjeta INTEGER NOT NULL,
    PRIMARY KEY (instalacion_id, horario_id, nombre_usuario),
    FOREIGN KEY (instalacion_id) REFERENCES Instalaciones(id),
    FOREIGN KEY (horario_id) REFERENCES Horarios(id)
);

CREATE TABLE Asignacion_entrenamiento (
    horario_id INTEGER,
    equipo_id INTEGER,
    instalacion_id INTEGER,
    PRIMARY KEY (equipo_id, horario_id,instalacion_id),
    FOREIGN KEY (horario_id) REFERENCES Horarios(id),
    FOREIGN KEY (equipo_id) REFERENCES Equipos(id),
    FOREIGN KEY (instalacion_id) REFERENCES Instalaciones(id)
);

CREATE TABLE Equipos (
    id_equipo INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    es_profesional INTEGER NOT NULL,        
    es_primer_equipo INTEGER,              
    categoria TEXT,                  
    id_primer_entrenador INTEGER NOT NULL,      
    id_segundo_entrenador INTEGER NOT NULL,     
    FOREIGN KEY (id_primer_entrenador) REFERENCES Usuarios(id),
    FOREIGN KEY (id_segundo_entrenador) REFERENCES Usuarios(id),
    CHECK ((es_profesional = 1 AND categoria IS NULL) OR (es_profesional = 0 AND categoria IS NOT NULL)),
    CHECK (es_profesional = 0 OR es_primer_equipo IS NOT NULL)
);

CREATE TABLE Es_Jugador (
    id_jugador INTEGER,
    id_equipo INTEGER,
    PRIMARY KEY (id_jugador, id_equipo),
    FOREIGN KEY (id_jugador) REFERENCES Usuarios(id),
    FOREIGN KEY (id_equipo) REFERENCES Equipos(id_equipo)
);

CREATE TABLE Facturas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    importe REAL NOT NULL,
    fecha_venta TEXT NOT NULL,
    concepto TEXT,
    CHECK (concepto IN ('MERCHANDISING', 'ENTRADA', 'INSTALACION', 'ACCIONES', 'TRASPASO', 'FICHAJE','ABONO','SUPLEMENTO'))
);

CREATE TABLE Entradas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    tribuna TEXT NOT NULL,
    seccion TEXT NOT NULL,
    fila INTEGER NOT NULL,
    asientos INTEGER NOT NULL,
    asientoInicial INTEGER,
    asientoFinal INTEGER,
    precio INTEGER,
    id_partido INTEGER NOT NULL,

    FOREIGN KEY (id_partido) REFERENCES Partidos(id),
    UNIQUE (id,tribuna, seccion, fila, asientos)
);

CREATE TABLE Merchandising (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT,
    tipo TEXT,
    precio REAL,
    CHECK (tipo IN ('CAMISETAS', 'PANTALONES', 'MEDIAS', 'MOCHILAS', 'BUFANDAS'))
);

CREATE TABLE VentasMerchandising (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    factura_id INTEGER NOT NULL,          
    merch_id INTEGER NOT NULL,            
    cantidad INTEGER NOT NULL,            
    FOREIGN KEY (factura_id) REFERENCES Facturas(id),  
    FOREIGN KEY (merch_id) REFERENCES Merchandising(id) 
);

CREATE TABLE Entrevistas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    empleado_id INTEGER NOT NULL,
    horario_id INTEGER NOT NULL,
    asignada INTEGER not null DEFAULT 0,
    medio_de_comunicacion TEXT,
    FOREIGN KEY (empleado_id, horario_id) REFERENCES Asignacion_Empleados(empleado_id, horario_id)
);

CREATE TABLE Campañas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    acciones_totales INTEGER NOT NULL,
    acciones_disponibles INTEGER NOT NULL,
    estado INTEGER DEFAULT 0 CHECK (estado IN (0, 1)),
    fase_actual INTEGER NOT NULL CHECK(fase_actual IN (1, 2, 3))
);

CREATE TABLE Acciones (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    campaña_id INTEGER,
    accionista_id INTEGER,
    estado INTEGER DEFAULT 0 CHECK (estado IN (0, 1)),
    FOREIGN KEY (campaña_id) REFERENCES campañas(id),
    FOREIGN KEY (accionista_id) REFERENCES accionistas(id)
);

CREATE TABLE Precampañas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    campaña_id INTEGER,
    accionista_id INTEGER,
    acciones_restantes INTEGER,
    FOREIGN KEY (campaña_id) REFERENCES campañas(id),
    FOREIGN KEY (accionista_id) REFERENCES accionistas(id)
);


CREATE TABLE Noticias (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	titulo TEXT NOT NULL,
	contenido TEXT NOT NULL,
	imagen TEXT
);

CREATE TABLE Abonos(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    id_usuario INTEGER NOT NULL,
    tribuna TEXT NOT NULL,
    seccion TEXT NOT NULL,
    fila INTEGER NOT NULL,
    asientoNumero INTEGER NOT NULL,
    precio REAL NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);

CREATE TABLE Asignacion_Jardineros (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
    empleado_id INTEGER,
    h_inicio TEXT,
    h_fin TEXT,
    instalacion_id INTEGER,
    FOREIGN KEY (instalacion_id) REFERENCES Instalaciones(id)
);

CREATE TABLE Jugador_En_Venta (
    dni TEXT unique,
    nombre TEXT,
    apellido TEXT,
    fecha_nacimiento DATE,
    telefono TEXT,
    salario REAL,
    precio REAL,
    Equipo TEXT  
);

create table lesion (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	jugador_id integer,
	lugar text,
	tipo text,
	tiempo integer,
	fecha date,
	FOREIGN KEY (jugador_id) REFERENCES usuarios(id)
);

create table lesion_evolucion (
	id INTEGER PRIMARY KEY AUTOINCREMENT,
	lesion_id integer,
	estado text,
	explicacion text,
	fecha date,
	tiempo int,
	FOREIGN KEY (lesion_id) REFERENCES lesion(id)
);