# Rollerspeed — Sistema de gestión para una escuela de patinaje

Aplicación web en **Java con Spring Boot** para administrar una escuela de patinaje de velocidad: aspirantes, alumnos, instructores, clases y métodos de pago, con inicio de sesión y paneles distintos según el rol del usuario.

Proyecto desarrollado como producto mínimo viable para la Tecnología en Desarrollo de Software (IU Digital de Antioquia).

## Funcionalidades

- Sitio informativo: inicio, misión, visión, valores, servicios y eventos.
- Inicio de sesión con **Spring Security** y contraseñas cifradas.
- Roles: `ADMIN`, `INSTRUCTOR`, `ALUMNO` y `ASPIRANTE`, cada uno con su panel.
- Gestión (CRUD) de aspirantes, alumnos, instructores, clases y métodos de pago.
- Carga de imágenes de los aspirantes.
- Creación automática del usuario administrador en el primer arranque.
- Documentación del API con Swagger (`/swagger-ui.html`).

## Tecnologías

- Java 17, Spring Boot (Web, Data JPA, Security, Thymeleaf)
- MySQL
- Springdoc OpenAPI (Swagger)
- Lombok, Maven

## Puesta en marcha

1. Cree la base de datos en MySQL: `CREATE DATABASE speedroller;`
2. Copie `.env.example` como `.env` y complete las credenciales de MySQL y del administrador.
3. Ejecute:

```bash
./mvnw spring-boot:run
```

La aplicación abre en `http://localhost:8080`. Las tablas se crean solas al iniciar.

| Variable | Descripción |
|---|---|
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | Conexión a MySQL |
| `ADMIN_NOMBRE`, `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `ADMIN_TELEFONO` | Administrador inicial |

## Estructura

- `controller/`: controladores web por módulo
- `service/` y `repository/`: lógica de negocio y acceso a datos (JPA)
- `model/`: entidades (Usuario, Alumno, Instructor, Aspirante, Clase, MetodoPago)
- `config/`: seguridad, inicialización del administrador y archivos
- `templates/`: vistas Thymeleaf

## Autor

Danilo Antonio Valderrama Arrieta — Tecnólogo en Desarrollo de Software (IU Digital de Antioquia).
