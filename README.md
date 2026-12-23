```text
+--------------------------------------------------------------+
|                                                              |
|        +---------+    ___   ____   ____                      |
|       /|   IPS   |\  |_ _| |  _ \ / ___|                     |
|       \|  CLUB   |/   | |  | |_) |\___ \                     |
|        \  2024   /    | |  |  __/  ___) |                    |
|         `-------'    |___| |_|    |____/                     |
|                                                              |
|   > Innovazione Progretti Sportiva - Gestion de Club (Java)  |
|                                                              |
+--------------------------------------------------------------+
```

---

## Qué es

**Innovazione Progretti Sportiva (IPS)** es una aplicación de escritorio en Java Swing y SQLite para la gestión integral de un club deportivo, con control de acceso por roles y trazabilidad de operaciones en base de datos.

- **Sesión y roles:** autenticación con contraseñas SHA-256 para 8 perfiles (administrador, gerente, director deportivo, médico, accionista, entrenador, comunicaciones e instalaciones).
- **Gestión deportiva:** equipos, jugadores, entrenadores, horarios, reserva de instalaciones, seguimiento médico de lesiones y mercado de fichajes.
- **Partidos y entradas:** programación e importación de partidos (`CSV` / `JSON`), venta de entradas y abonos, y publicación de noticias.
- **Economía y tienda:** campañas y compra de acciones, balance financiero con gráficos (`JFreeChart`), tienda de merchandising y generación de facturas en `.docx` (`Apache POI`).

```text
ips/
|-- pom.xml
+-- src/main/
    |-- java/ips/
    |   |-- main/          # Punto de entrada (Main.java)
    |   |-- model/         # Entidades de dominio
    |   |-- repository/    # Acceso a datos (SQLite / JDBC)
    |   |-- service/       # Logica de negocio, facturas y correo
    |   |-- ui/            # Vistas Swing por modulo funcional
    |   +-- util/          # Base de datos y logger de auditoria
    +-- resources/
        |-- schema.sql     # Esquema SQLite
        |-- data.sql       # Datos iniciales y usuarios de prueba
        |-- partidos.*     # Datos de ejemplo (CSV / JSON)
        +-- facturas/      # Plantilla de factura (.docx)
```

---

## Tecnologías

![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-MigLayout-007396?style=flat-square)
![SQLite](https://img.shields.io/badge/SQLite-JDBC-003B57?style=flat-square&logo=sqlite&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![JFreeChart](https://img.shields.io/badge/JFreeChart-Graficos-2ea44f?style=flat-square)
![Apache POI](https://img.shields.io/badge/Apache%20POI-DOCX-D22128?style=flat-square)
![Log4j2](https://img.shields.io/badge/Log4j-2-555555?style=flat-square)

---

## Cómo probarlo

Requiere **JDK 11 o superior** y **Maven**. Al arrancar, la aplicación crea y puebla automáticamente la base de datos local `DemoDB.db`.

```bash
git clone <url-del-repositorio>
cd <carpeta-del-repositorio>
mvn compile exec:java -Dexec.mainClass="ips.main.Main"
```

También puedes importarlo como proyecto Maven en Eclipse o IntelliJ y ejecutar `ips.main.Main`.

**Usuarios de prueba** (contraseña `1` para todos): `admin`, `gerente`, `director_deportivo`, `medico`, `accionista`, `entrenador`, `director_comunicaciones`, `gestor_instalaciones`.

> Para habilitar el envío real de resúmenes de compra por correo en la tienda, define las variables de entorno `IPS_MAIL_USER` e `IPS_MAIL_PASSWORD` (contraseña de aplicación SMTP de Gmail).

---

## Autores

- **Diego García González** ([@DiegoLangreo7](https://github.com/DiegoLangreo7))
- **David Covián**
- **Yeray Rodríguez**
- **Miguel García**
