# Sistema de Gestión de Laboratorios Universitarios - Backend

## 📋 Descripción

Backend desarrollado en **Spring Boot 3.2.0** para la gestión integral de laboratorios universitarios, incluyendo:
- Registro de uso de laboratorios
- Reporte y seguimiento de novedades/incidencias
- Administración de equipos e inventario
- Gestión de usuarios con roles y permisos
- API RESTful con autenticación JWT

---

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security + JWT**
- **Spring Data JPA**
- **PostgreSQL 15+**
- **MapStruct** (mapeo de DTOs)
- **Lombok** (reducción de código boilerplate)
- **Swagger/OpenAPI** (documentación de API)
- **Maven** (gestión de dependencias)

---

## 📦 Dependencias Principales

### Core
- `spring-boot-starter-web` - Framework web
- `spring-boot-starter-data-jpa` - Persistencia de datos
- `spring-boot-starter-validation` - Validación de datos

### Seguridad
- `spring-boot-starter-security` - Seguridad de Spring
- `jjwt-api`, `jjwt-impl`, `jjwt-jackson` - JSON Web Tokens (v0.12.3)

### Base de Datos
- `postgresql` - Driver de PostgreSQL

### Documentación
- `springdoc-openapi-starter-webmvc-ui` - Swagger UI (v2.3.0)

### Utilidades
- `mapstruct` (v1.5.5.Final) - Mapeo de objetos
- `commons-io` (v2.15.1) - Manejo de archivos
- `lombok` - Generación de código

### Monitoreo
- `spring-boot-starter-actuator` - Métricas y salud

### Testing
- `spring-boot-starter-test` - Testing general
- `spring-security-test` - Testing de seguridad
- `h2` - Base de datos en memoria para tests

---

## 🚀 Instalación y Configuración

### Prerrequisitos

1. **Java 17** o superior
   ```bash
   java -version
   ```

2. **PostgreSQL 15+** instalado y ejecutándose
   ```bash
   psql --version
   ```

3. **Maven 3.8+** (opcional, el proyecto incluye Maven Wrapper)
   ```bash
   mvn -version
   ```

### Paso 1: Configurar Base de Datos

1. Abrir PostgreSQL y crear la base de datos:
   ```sql
   CREATE DATABASE laboratorios_db;
   ```

2. Conectarse a la base de datos:
   ```sql
   \c laboratorios_db
   ```

3. Ejecutar el script de creación de tablas:
   ```bash
   psql -U postgres -d laboratorios_db -f src/main/resources/schema.sql
   ```

   O copiar y ejecutar el contenido de `src/main/resources/schema.sql` en pgAdmin o tu cliente SQL preferido.

### Paso 2: Configurar Credenciales

El archivo `application.properties` ya está configurado para PostgreSQL local:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/laboratorios_db
spring.datasource.username=postgres
spring.datasource.password=1234
```

**⚠️ IMPORTANTE**: Si tu usuario o contraseña de PostgreSQL son diferentes, actualiza estos valores en:
`src/main/resources/application.properties`

### Paso 3: Compilar el Proyecto

```bash
# Con Maven Wrapper (recomendado)
./mvnw clean install

# O con Maven instalado globalmente
mvn clean install
```

### Paso 4: Ejecutar la Aplicación

```bash
# Con Maven Wrapper
./mvnw spring-boot:run

# O con Maven
mvn spring-boot:run
```

La aplicación se ejecutará en: **http://localhost:8080**

---

## 📚 Documentación de la API

Una vez que la aplicación esté ejecutándose, accede a:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

---

## 🔐 Autenticación

### Usuario Administrador por Defecto

El script SQL crea un usuario administrador:

```
Email: admin@laboratorios.edu.ec
Password: admin123
Rol: ADMIN
```

### Flujo de Autenticación

1. **Login** - Obtener token JWT:
   ```http
   POST /api/v1/auth/login
   Content-Type: application/json

   {
     "email": "admin@laboratorios.edu.ec",
     "password": "admin123"
   }
   ```

2. **Usar el token** en las siguientes peticiones:
   ```http
   Authorization: Bearer <tu-token-jwt>
   ```

---

## 🗂️ Estructura del Proyecto

```
src/main/java/com/tesis/rivas/andradre/
├── config/              # Configuraciones (Security, JWT, CORS, Swagger)
├── controller/          # Controladores REST
│   ├── api/            # Endpoints de la API
│   └── advice/         # Manejo global de excepciones
├── dto/                # Data Transfer Objects
│   ├── request/        # DTOs de entrada
│   ├── response/       # DTOs de salida
│   └── mapper/         # Mappers (MapStruct)
├── entity/             # Entidades JPA
├── repository/         # Repositorios (Spring Data JPA)
├── service/            # Lógica de negocio
│   ├── impl/          # Implementaciones
│   └── exception/     # Excepciones personalizadas
├── util/               # Utilidades (JWT, archivos, fechas)
└── scheduler/          # Tareas programadas
```

---

## 🎯 Endpoints Principales

### Autenticación
- `POST /api/v1/auth/login` - Iniciar sesión
- `POST /api/v1/auth/register` - Registrar usuario
- `POST /api/v1/auth/refresh-token` - Renovar token
- `POST /api/v1/auth/change-password` - Cambiar contraseña

### Usuarios
- `GET /api/v1/usuarios` - Listar usuarios
- `GET /api/v1/usuarios/{id}` - Obtener usuario
- `POST /api/v1/usuarios` - Crear usuario
- `PUT /api/v1/usuarios/{id}` - Actualizar usuario
- `DELETE /api/v1/usuarios/{id}` - Eliminar usuario

### Laboratorios
- `GET /api/v1/laboratorios` - Listar laboratorios
- `POST /api/v1/laboratorios` - Crear laboratorio
- `GET /api/v1/laboratorios/{id}/equipos` - Equipos del laboratorio

### Equipos
- `GET /api/v1/equipos` - Listar equipos
- `POST /api/v1/equipos` - Crear equipo
- `GET /api/v1/equipos/estado/{estado}` - Filtrar por estado

### Registro de Uso
- `POST /api/v1/registros` - Registrar entrada
- `PUT /api/v1/registros/{id}` - Registrar salida
- `GET /api/v1/registros/fecha?fecha=YYYY-MM-DD` - Por fecha

### Novedades
- `POST /api/v1/novedades` - Reportar novedad (con imágenes)
- `GET /api/v1/novedades/estado/{estado}` - Filtrar por estado
- `PUT /api/v1/novedades/{id}` - Actualizar estado

---

## 🧪 Testing

```bash
# Ejecutar todos los tests
./mvnw test

# Ejecutar tests con cobertura
./mvnw test jacoco:report
```

---

## 📊 Monitoreo

La aplicación expone endpoints de Actuator:

- **Health**: http://localhost:8080/actuator/health
- **Info**: http://localhost:8080/actuator/info
- **Metrics**: http://localhost:8080/actuator/metrics

---

## 🔧 Configuración Adicional

### Cambiar Puerto del Servidor

En `application.properties`:
```properties
server.port=9090
```

### Configurar CORS

En `application.properties`:
```properties
cors.allowed-origins=http://localhost:3000,http://localhost:4200
```

### Configurar Tamaño Máximo de Archivos

```properties
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=20MB
```

---

## 🐳 Dockerización (Próximamente)

Una vez que el proyecto funcione localmente, se creará:
- `Dockerfile` para la aplicación
- `docker-compose.yml` con PostgreSQL
- Configuración para base de datos en la nube

---

## 📝 Notas Importantes

1. **Seguridad JWT**: El secreto JWT en `application.properties` es para desarrollo. En producción, usar variables de entorno.

2. **Hibernate DDL**: Configurado en `update` para desarrollo. En producción usar `validate` y gestionar migraciones con Flyway o Liquibase.

3. **Logging**: Configurado en modo DEBUG para desarrollo. Ajustar a INFO o WARN en producción.

4. **Almacenamiento de Imágenes**: Actualmente en disco local (`./uploads/novedades`). Para producción considerar S3, Cloudinary, etc.

---

## 👥 Roles y Permisos

- **ADMIN**: Acceso completo a todas las funcionalidades
- **TECNICO**: Gestionar novedades y equipos
- **DOCENTE**: Registrar uso, ver reportes
- **ESTUDIANTE**: Registrar uso, reportar novedades

---

## 🆘 Solución de Problemas

### Error de conexión a PostgreSQL
```
Verificar que PostgreSQL esté ejecutándose:
sudo service postgresql status

Verificar credenciales en application.properties
```

### Error de compilación con Lombok
```
Asegurarse de que el IDE tenga el plugin de Lombok instalado
```

### Error con MapStruct
```
Ejecutar: ./mvnw clean compile
```

---

## 📧 Contacto

Desarrollado por: Rivas Diego y Andrade Dennisse

---

## 📄 Licencia

Este proyecto es parte de una tesis universitaria.
