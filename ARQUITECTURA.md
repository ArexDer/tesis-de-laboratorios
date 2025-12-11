# 📚 Arquitectura del Sistema de Gestión de Laboratorios

## 📋 Tabla de Contenidos
1. [Visión General](#visión-general)
2. [Estructura de Carpetas](#estructura-de-carpetas)
3. [Capa de Entidades](#capa-de-entidades)
4. [Capa de Repositorios](#capa-de-repositorios)
5. [Capa de Servicios](#capa-de-servicios)
6. [Capa de Controladores](#capa-de-controladores)
7. [Configuración de Seguridad](#configuración-de-seguridad)
8. [DTOs y Transferencia de Datos](#dtos-y-transferencia-de-datos)
9. [Flujo de Datos Completo](#flujo-de-datos-completo)

---

## Visión General

Este proyecto implementa un **sistema de gestión de laboratorios** utilizando **Spring Boot 3.x** con las siguientes características principales:

- **Arquitectura en Capas**: Separación clara entre entidades, repositorios, servicios y controladores
- **Seguridad JWT**: Autenticación y autorización basada en tokens JWT
- **Control de Acceso por Roles**: 4 roles (ADMIN, TECNICO, DOCENTE, ESTUDIANTE)
- **API RESTful**: Endpoints bien estructurados siguiendo convenciones REST
- **Documentación OpenAPI**: Swagger UI para documentación interactiva

### Tecnologías Principales
- **Spring Boot 3.x**
- **Spring Security 6.x** con JWT
- **Spring Data JPA** con Hibernate
- **PostgreSQL** (base de datos)
- **Lombok** (reducción de código boilerplate)
- **Swagger/OpenAPI** (documentación)

---

## Estructura de Carpetas

```
src/main/java/com/tesis/rivas/andradre/tesis/de/laboratorios/
│
├── 📁 config/              # Configuraciones de Spring
│   ├── CorsConfig.java
│   ├── JwtAuthenticationFilter.java
│   ├── OpenApiConfig.java
│   └── SecurityConfig.java
│
├── 📁 controller/          # Controladores REST (Capa de Presentación)
│   ├── AuthController.java
│   ├── EquipoController.java
│   ├── LaboratorioController.java
│   ├── NovedadController.java
│   ├── RegistroUsoController.java
│   └── UsuarioController.java
│
├── 📁 dto/                 # Data Transfer Objects
│   ├── request/           # DTOs para peticiones
│   │   ├── CreateEquipoRequest.java
│   │   ├── CreateLaboratorioRequest.java
│   │   ├── CreateNovedadRequest.java
│   │   ├── CreateRegistroRequest.java
│   │   ├── LoginRequest.java
│   │   ├── RegistroRequest.java
│   │   ├── UpdateEquipoRequest.java
│   │   ├── UpdateLaboratorioRequest.java
│   │   ├── UpdateNovedadRequest.java
│   │   └── UpdateUsuarioRequest.java
│   │
│   └── response/          # DTOs para respuestas
│       ├── ApiResponse.java
│       ├── EquipoDTO.java
│       ├── LaboratorioDTO.java
│       ├── LoginResponse.java
│       ├── NovedadDTO.java
│       ├── RegistroUsoDTO.java
│       └── UsuarioResponseDTO.java
│
├── 📁 entity/              # Entidades JPA (Modelo de Dominio)
│   ├── Equipo.java
│   ├── ImagenNovedad.java
│   ├── Laboratorio.java
│   ├── Novedad.java
│   ├── RegistroUso.java
│   └── Usuario.java
│
├── 📁 exception/           # Manejo de excepciones
│   ├── BusinessException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
│
├── 📁 repository/          # Repositorios JPA (Capa de Acceso a Datos)
│   ├── EquipoRepository.java
│   ├── ImagenNovedadRepository.java
│   ├── LaboratorioRepository.java
│   ├── NovedadRepository.java
│   ├── RegistroUsoRepository.java
│   └── UsuarioRepository.java
│
├── 📁 service/             # Servicios (Lógica de Negocio)
│   ├── AuthService.java
│   ├── CustomUserDetailsService.java
│   ├── EquipoService.java
│   ├── LaboratorioService.java
│   ├── NovedadService.java
│   ├── RegistroUsoService.java
│   └── UsuarioService.java
│
├── 📁 util/                # Utilidades
│   └── JwtUtil.java
│
└── TesisDeLaboratoriosApplication.java  # Clase principal
```

---

## Capa de Entidades

Las entidades representan el **modelo de dominio** y se mapean directamente a tablas en la base de datos.

### 1. Usuario.java

**Propósito**: Representa los usuarios del sistema y maneja la autenticación.

**Características especiales**:
- Implementa `UserDetails` de Spring Security para integración con autenticación
- Define 4 roles mediante el enum `Rol`: ADMIN, TECNICO, DOCENTE, ESTUDIANTE
- Incluye auditoría automática con `@PrePersist` y `@PreUpdate`

**Campos principales**:
```java
- idUsuario: Long (PK)
- cedula: String (unique)
- nombres: String
- apellidos: String
- email: String (unique, usado como username)
- password: String (encriptado con BCrypt)
- rol: Rol (enum)
- activo: Boolean
- createdAt, updatedAt: LocalDateTime
```

**Relaciones**:
- Ninguna relación directa desde Usuario (otras entidades referencian a Usuario)

**Índices**:
- `idx_usuario_cedula` en cedula
- `idx_usuario_email` en email
- `idx_usuario_rol` en rol

---

### 2. Laboratorio.java

**Propósito**: Representa los laboratorios físicos disponibles.

**Campos principales**:
```java
- idLaboratorio: Long (PK)
- nombre: String (unique)
- ubicacion: String
- capacidadEquipos: Integer
- descripcion: String (TEXT)
- horarioApertura: LocalTime
- horarioCierre: LocalTime
- activo: Boolean
- createdAt: LocalDateTime
```

**Relaciones**:
- Referenciado por: Equipo, RegistroUso, Novedad

**Índices**:
- `idx_laboratorio_nombre` en nombre
- `idx_laboratorio_activo` en activo

---

### 3. Equipo.java

**Propósito**: Representa el inventario de equipos en cada laboratorio.

**Campos principales**:
```java
- idEquipo: Long (PK)
- laboratorio: Laboratorio (ManyToOne)
- codigoInventario: String (unique)
- nombre: String (tipo de equipo)
- marca: String
- modelo: String
- estado: String (DISPONIBLE, EN_USO, MANTENIMIENTO, FUERA_SERVICIO)
- fechaAdquisicion: LocalDate
- createdAt: LocalDateTime
```

**Relaciones**:
- `@ManyToOne` con Laboratorio (un equipo pertenece a un laboratorio)
- Referenciado por: Novedad (opcional)

**Índices**:
- `idx_equipo_codigo` en codigoInventario
- `idx_equipo_laboratorio` en id_laboratorio
- `idx_equipo_estado` en estado

---

### 4. RegistroUso.java

**Propósito**: Registra el uso de laboratorios por parte de usuarios.

**Campos principales**:
```java
- idRegistro: Long (PK)
- usuario: Usuario (ManyToOne)
- laboratorio: Laboratorio (ManyToOne)
- fecha: LocalDate
- horaEntrada: LocalTime
- horaSalida: LocalTime (nullable)
- observacion: String (TEXT)
- createdAt: LocalDateTime
```

**Relaciones**:
- `@ManyToOne` con Usuario
- `@ManyToOne` con Laboratorio

**Índices**:
- `idx_registro_usuario` en id_usuario
- `idx_registro_laboratorio` en id_laboratorio
- `idx_registro_fecha` en fecha

---

### 5. Novedad.java

**Propósito**: Representa reportes de incidencias o novedades en laboratorios/equipos.

**Campos principales**:
```java
- idNovedad: Long (PK)
- usuario: Usuario (ManyToOne - quien reporta)
- laboratorio: Laboratorio (ManyToOne)
- equipo: Equipo (ManyToOne, opcional)
- titulo: String
- descripcion: String (TEXT)
- estado: EstadoNovedad (PENDIENTE, EN_PROCESO, SOLUCIONADA)
- fechaReporte: LocalDateTime
- fechaSolucion: LocalDateTime (nullable)
- prioridad: Integer (1-5)
- imagenes: List<ImagenNovedad> (OneToMany)
- createdAt: LocalDateTime
```

**Relaciones**:
- `@ManyToOne` con Usuario (quien reporta)
- `@ManyToOne` con Laboratorio
- `@ManyToOne` con Equipo (opcional)
- `@OneToMany` con ImagenNovedad (cascade ALL, orphanRemoval)

**Índices**:
- `idx_novedad_usuario` en id_usuario
- `idx_novedad_laboratorio` en id_laboratorio
- `idx_novedad_estado` en estado
- `idx_novedad_fecha` en fecha_reporte
- `idx_novedad_prioridad` en prioridad

---

### 6. ImagenNovedad.java

**Propósito**: Almacena imágenes asociadas a novedades (evidencia fotográfica).

**Campos principales**:
```java
- idImagen: Long (PK)
- novedad: Novedad (ManyToOne)
- nombreArchivo: String
- urlImagen: String
- tipoMime: String
- tamanoBytes: Integer
- esPrincipal: Boolean
- uploadedAt: LocalDateTime
```

**Relaciones**:
- `@ManyToOne` con Novedad

**Índices**:
- `idx_imagen_novedad` en id_novedad

---

### Diagrama de Relaciones entre Entidades

```mermaid
erDiagram
    USUARIO ||--o{ REGISTRO_USO : "registra"
    USUARIO ||--o{ NOVEDAD : "reporta"
    
    LABORATORIO ||--o{ EQUIPO : "contiene"
    LABORATORIO ||--o{ REGISTRO_USO : "es_usado_en"
    LABORATORIO ||--o{ NOVEDAD : "tiene"
    
    EQUIPO ||--o{ NOVEDAD : "puede_tener"
    
    NOVEDAD ||--o{ IMAGEN_NOVEDAD : "tiene"
    
    USUARIO {
        Long idUsuario PK
        String cedula UK
        String email UK
        String password
        Rol rol
        Boolean activo
    }
    
    LABORATORIO {
        Long idLaboratorio PK
        String nombre UK
        String ubicacion
        Integer capacidadEquipos
        LocalTime horarioApertura
        LocalTime horarioCierre
    }
    
    EQUIPO {
        Long idEquipo PK
        Long idLaboratorio FK
        String codigoInventario UK
        String nombre
        String estado
    }
    
    REGISTRO_USO {
        Long idRegistro PK
        Long idUsuario FK
        Long idLaboratorio FK
        LocalDate fecha
        LocalTime horaEntrada
        LocalTime horaSalida
    }
    
    NOVEDAD {
        Long idNovedad PK
        Long idUsuario FK
        Long idLaboratorio FK
        Long idEquipo FK
        String titulo
        EstadoNovedad estado
        Integer prioridad
    }
    
    IMAGEN_NOVEDAD {
        Long idImagen PK
        Long idNovedad FK
        String urlImagen
        Boolean esPrincipal
    }
```

---

## Capa de Repositorios

Los repositorios extienden `JpaRepository` y proporcionan acceso a datos con métodos CRUD automáticos.

### Patrón General

Todos los repositorios siguen este patrón:

```java
public interface XxxRepository extends JpaRepository<Entidad, Long> {
    // Métodos de consulta personalizados
}
```

### Repositorios Principales

#### 1. UsuarioRepository.java
```java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByCedula(String cedula);
}
```

**Métodos personalizados**:
- `findByEmail()`: Buscar usuario por email (usado en autenticación)
- `existsByEmail()`: Verificar si existe un email
- `existsByCedula()`: Verificar si existe una cédula

---

#### 2. LaboratorioRepository.java
```java
public interface LaboratorioRepository extends JpaRepository<Laboratorio, Long> {
    List<Laboratorio> findByActivoTrue();
    boolean existsByNombre(String nombre);
}
```

---

#### 3. EquipoRepository.java
```java
public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByLaboratorioIdLaboratorio(Long idLaboratorio);
    List<Equipo> findByEstado(String estado);
    boolean existsByCodigoInventario(String codigoInventario);
}
```

---

#### 4. RegistroUsoRepository.java
```java
public interface RegistroUsoRepository extends JpaRepository<RegistroUso, Long> {
    List<RegistroUso> findByUsuarioIdUsuario(Long idUsuario);
    List<RegistroUso> findByLaboratorioIdLaboratorio(Long idLaboratorio);
    List<RegistroUso> findByFechaBetween(LocalDate inicio, LocalDate fin);
}
```

---

#### 5. NovedadRepository.java
```java
public interface NovedadRepository extends JpaRepository<Novedad, Long> {
    List<Novedad> findByEstado(Novedad.EstadoNovedad estado);
    List<Novedad> findByLaboratorioIdLaboratorio(Long idLaboratorio);
    List<Novedad> findByUsuarioIdUsuario(Long idUsuario);
}
```

---

#### 6. ImagenNovedadRepository.java
```java
public interface ImagenNovedadRepository extends JpaRepository<ImagenNovedad, Long> {
    List<ImagenNovedad> findByNovedadIdNovedad(Long idNovedad);
}
```

---

## Capa de Servicios

Los servicios contienen la **lógica de negocio** y actúan como intermediarios entre controladores y repositorios.

### Patrón General de Servicios

```java
@Service
@RequiredArgsConstructor
public class XxxService {
    private final XxxRepository repository;
    
    // Métodos de lógica de negocio
    // - Validaciones
    // - Transformaciones
    // - Orquestación de operaciones
}
```

### Servicios Principales

#### 1. AuthService.java

**Responsabilidades**:
- Registro de nuevos usuarios
- Autenticación (login)
- Generación de tokens JWT
- Refresh de tokens

**Métodos principales**:

```java
@Transactional
public LoginResponse register(RegistroRequest request) {
    // 1. Validar que email y cédula no existan
    // 2. Crear usuario con password encriptado
    // 3. Guardar en BD
    // 4. Generar tokens JWT
    // 5. Retornar LoginResponse
}

public LoginResponse login(LoginRequest request, AuthenticationManager authManager) {
    // 1. Autenticar con Spring Security
    // 2. Buscar usuario en BD
    // 3. Verificar que esté activo
    // 4. Generar tokens JWT
    // 5. Retornar LoginResponse
}

public LoginResponse refreshToken(String refreshToken) {
    // 1. Extraer email del token
    // 2. Validar token
    // 3. Generar nuevos tokens
    // 4. Retornar LoginResponse
}
```

**Conexiones**:
- Usa `UsuarioRepository` para acceso a datos
- Usa `PasswordEncoder` para encriptar contraseñas
- Usa `JwtUtil` para generar tokens
- Usa `AuthenticationManager` (inyectado como parámetro para evitar dependencia circular)

---

#### 2. UsuarioService.java

**Responsabilidades**:
- CRUD de usuarios
- Activar/desactivar usuarios
- Conversión de entidades a DTOs

**Métodos principales**:

```java
@Transactional(readOnly = true)
public Page<UsuarioResponseDTO> getAllUsuarios(Pageable pageable) {
    // Obtener usuarios paginados y convertir a DTO
}

@Transactional(readOnly = true)
public UsuarioResponseDTO getUsuarioById(Long id) {
    // Buscar por ID o lanzar ResourceNotFoundException
}

@Transactional
public UsuarioResponseDTO updateUsuario(Long id, UpdateUsuarioRequest request) {
    // Actualizar campos no nulos del request
}

@Transactional
public void deleteUsuario(Long id) {
    // Soft delete: marcar como inactivo
}

private UsuarioResponseDTO convertToDTO(Usuario usuario) {
    // Mapeo manual de entidad a DTO
}
```

---

#### 3. LaboratorioService.java

**Responsabilidades**:
- CRUD de laboratorios
- Validación de horarios
- Gestión de estado activo/inactivo

**Flujo típico de creación**:
```java
@Transactional
public LaboratorioDTO createLaboratorio(CreateLaboratorioRequest request) {
    // 1. Validar que el nombre no exista
    // 2. Validar horarios (apertura < cierre)
    // 3. Crear entidad Laboratorio
    // 4. Guardar en BD
    // 5. Convertir a DTO y retornar
}
```

---

#### 4. EquipoService.java

**Responsabilidades**:
- CRUD de equipos
- Validación de código de inventario único
- Gestión de estados (DISPONIBLE, EN_USO, etc.)
- Asociación con laboratorios

**Flujo típico de creación**:
```java
@Transactional
public EquipoDTO createEquipo(CreateEquipoRequest request) {
    // 1. Validar que el código de inventario no exista
    // 2. Buscar laboratorio por ID
    // 3. Crear entidad Equipo
    // 4. Asociar con laboratorio
    // 5. Guardar en BD
    // 6. Convertir a DTO y retornar
}
```

---

#### 5. RegistroUsoService.java

**Responsabilidades**:
- Registrar entradas y salidas de laboratorios
- Validación de horarios del laboratorio
- Consultas por usuario, laboratorio o rango de fechas

**Flujo de registro**:
```java
@Transactional
public RegistroUsoDTO createRegistro(CreateRegistroRequest request) {
    // 1. Buscar usuario por ID
    // 2. Buscar laboratorio por ID
    // 3. Validar que el laboratorio esté activo
    // 4. Validar horarios (opcional)
    // 5. Crear registro
    // 6. Guardar en BD
    // 7. Convertir a DTO y retornar
}
```

---

#### 6. NovedadService.java

**Responsabilidades**:
- CRUD de novedades
- Gestión de estados (PENDIENTE, EN_PROCESO, SOLUCIONADA)
- Asociación con imágenes
- Filtrado por estado, laboratorio, usuario

**Flujo de creación con imágenes**:
```java
@Transactional
public NovedadDTO createNovedad(CreateNovedadRequest request) {
    // 1. Buscar usuario, laboratorio, equipo (opcional)
    // 2. Crear entidad Novedad
    // 3. Procesar URLs de imágenes
    // 4. Crear entidades ImagenNovedad
    // 5. Asociar imágenes con novedad
    // 6. Guardar en BD (cascade guarda imágenes)
    // 7. Convertir a DTO y retornar
}
```

---

#### 7. CustomUserDetailsService.java

**Responsabilidades**:
- Implementar `UserDetailsService` de Spring Security
- Cargar usuarios por email para autenticación

```java
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;
    
    @Override
    public UserDetails loadUserByUsername(String email) {
        return usuarioRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }
}
```

---

## Capa de Controladores

Los controladores exponen **endpoints REST** y delegan la lógica de negocio a los servicios.

### Patrón General de Controladores

```java
@RestController
@RequestMapping("/api/v1/xxx")
@RequiredArgsConstructor
@Tag(name = "Nombre", description = "Descripción")
public class XxxController {
    private final XxxService service;
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
    public ResponseEntity<ApiResponse<Page<XxxDTO>>> getAll(Pageable pageable) {
        // Delegar al servicio y retornar respuesta
    }
}
```

### Controladores Principales

#### 1. AuthController.java

**Endpoints**:
- `POST /api/v1/auth/login` - Iniciar sesión
- `POST /api/v1/auth/register` - Registrar usuario
- `POST /api/v1/auth/refresh-token` - Refrescar token
- `POST /api/v1/auth/logout` - Cerrar sesión (stateless)

**Características**:
- **Público**: No requiere autenticación
- Usa `@Valid` para validación de DTOs
- Retorna `LoginResponse` con tokens JWT

**Ejemplo**:
```java
@PostMapping("/login")
public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
    LoginResponse response = authService.login(request, authenticationManager);
    return ResponseEntity.ok(ApiResponse.success("Login exitoso", response));
}
```

---

#### 2. UsuarioController.java

**Endpoints**:
- `GET /api/v1/usuarios` - Listar usuarios (paginado)
- `GET /api/v1/usuarios/{id}` - Obtener usuario por ID
- `PUT /api/v1/usuarios/{id}` - Actualizar usuario
- `PATCH /api/v1/usuarios/{id}/toggle-status` - Activar/desactivar
- `DELETE /api/v1/usuarios/{id}` - Eliminar (soft delete)

**Control de acceso**:
- Solo ADMIN puede acceder a estos endpoints

---

#### 3. LaboratorioController.java

**Endpoints**:
- `POST /api/v1/laboratorios` - Crear laboratorio
- `GET /api/v1/laboratorios` - Listar todos
- `GET /api/v1/laboratorios/{id}` - Obtener por ID
- `PUT /api/v1/laboratorios/{id}` - Actualizar
- `DELETE /api/v1/laboratorios/{id}` - Eliminar

**Control de acceso**:
- ADMIN y TECNICO pueden crear/actualizar/eliminar
- Todos los roles autenticados pueden listar y ver

---

#### 4. EquipoController.java

**Endpoints**:
- `POST /api/v1/equipos` - Crear equipo
- `GET /api/v1/equipos` - Listar todos
- `GET /api/v1/equipos/{id}` - Obtener por ID
- `GET /api/v1/equipos/laboratorio/{idLaboratorio}` - Por laboratorio
- `GET /api/v1/equipos/estado/{estado}` - Por estado
- `PUT /api/v1/equipos/{id}` - Actualizar
- `DELETE /api/v1/equipos/{id}` - Eliminar

---

#### 5. RegistroUsoController.java

**Endpoints**:
- `POST /api/v1/registros` - Crear registro
- `GET /api/v1/registros` - Listar todos
- `GET /api/v1/registros/{id}` - Obtener por ID
- `GET /api/v1/registros/usuario/{idUsuario}` - Por usuario
- `GET /api/v1/registros/laboratorio/{idLaboratorio}` - Por laboratorio
- `GET /api/v1/registros/fecha` - Por rango de fechas

**Control de acceso**:
- Todos los roles autenticados pueden crear registros
- ADMIN y TECNICO pueden ver todos los registros

---

#### 6. NovedadController.java

**Endpoints**:
- `POST /api/v1/novedades` - Crear novedad
- `GET /api/v1/novedades` - Listar todas
- `GET /api/v1/novedades/{id}` - Obtener por ID
- `GET /api/v1/novedades/estado/{estado}` - Por estado
- `PUT /api/v1/novedades/{id}` - Actualizar
- `PATCH /api/v1/novedades/{id}/estado` - Cambiar estado
- `DELETE /api/v1/novedades/{id}` - Eliminar

**Control de acceso**:
- Todos pueden reportar novedades
- ADMIN y TECNICO pueden actualizar estados

---

## Configuración de Seguridad

### 1. SecurityConfig.java

**Responsabilidades**:
- Configurar la cadena de filtros de seguridad
- Definir endpoints públicos y protegidos
- Configurar autenticación stateless (JWT)
- Registrar beans de seguridad

**Configuración principal**:

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) {
    http
        .csrf(AbstractHttpConfigurer::disable)  // Deshabilitar CSRF (API stateless)
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(
                "/api/v1/auth/**",      // Endpoints de autenticación públicos
                "/swagger-ui/**",        // Swagger público
                "/v3/api-docs/**"
            ).permitAll()
            .anyRequest().authenticated()  // Todo lo demás requiere autenticación
        )
        .sessionManagement(session -> session
            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)  // Sin sesiones
        )
        .authenticationProvider(authenticationProvider())
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
    
    return http.build();
}
```

**Beans importantes**:

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder(12);  // BCrypt con strength 12
}

@Bean
public AuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
    authProvider.setUserDetailsService(userDetailsService);
    authProvider.setPasswordEncoder(passwordEncoder());
    return authProvider;
}
```

---

### 2. JwtAuthenticationFilter.java

**Responsabilidades**:
- Interceptar cada petición HTTP
- Extraer y validar el token JWT del header `Authorization`
- Autenticar al usuario en el contexto de seguridad de Spring

**Flujo de ejecución**:

```java
@Override
protected void doFilterInternal(HttpServletRequest request, 
                                 HttpServletResponse response, 
                                 FilterChain filterChain) {
    // 1. Extraer header Authorization
    String authHeader = request.getHeader("Authorization");
    
    // 2. Verificar formato "Bearer <token>"
    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        filterChain.doFilter(request, response);
        return;
    }
    
    // 3. Extraer token
    String jwt = authHeader.substring(7);
    String userEmail = jwtUtil.extractUsername(jwt);
    
    // 4. Si el usuario no está autenticado, validar token
    if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);
        
        if (jwtUtil.isTokenValid(jwt, userDetails)) {
            // 5. Crear autenticación y establecer en contexto
            UsernamePasswordAuthenticationToken authToken = 
                new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());
            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }
    }
    
    // 6. Continuar con la cadena de filtros
    filterChain.doFilter(request, response);
}
```

**Conexiones**:
- Usa `JwtUtil` para validar tokens
- Usa `CustomUserDetailsService` para cargar usuarios
- Establece autenticación en `SecurityContextHolder`

---

### 3. JwtUtil.java

**Responsabilidades**:
- Generar tokens JWT (access y refresh)
- Extraer información de tokens (email, expiración)
- Validar tokens

**Métodos principales**:

```java
public String generateToken(UserDetails userDetails) {
    // Generar token de acceso (válido por 24 horas)
}

public String generateRefreshToken(UserDetails userDetails) {
    // Generar refresh token (válido por 7 días)
}

public String extractUsername(String token) {
    // Extraer email del token
}

public boolean isTokenValid(String token, UserDetails userDetails) {
    // Validar que el token no esté expirado y pertenezca al usuario
}
```

---

### 4. CorsConfig.java

**Responsabilidades**:
- Configurar CORS para permitir peticiones desde el frontend

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("http://localhost:3000", "http://localhost:4200")
            .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH")
            .allowedHeaders("*")
            .allowCredentials(true);
    }
}
```

---

## DTOs y Transferencia de Datos

Los DTOs (Data Transfer Objects) separan la representación interna (entidades) de la externa (API).

### Ventajas de usar DTOs

1. **Seguridad**: No exponer campos sensibles (ej: password)
2. **Flexibilidad**: Diferentes representaciones para diferentes casos de uso
3. **Desacoplamiento**: Cambios en entidades no afectan la API
4. **Validación**: Validaciones específicas por operación

### DTOs de Request

#### RegistroRequest.java
```java
@Data
public class RegistroRequest {
    @NotBlank
    private String cedula;
    
    @NotBlank
    private String nombres;
    
    @NotBlank
    private String apellidos;
    
    @Email
    @NotBlank
    private String email;
    
    @NotBlank
    @Size(min = 6)
    private String password;
    
    @NotNull
    private Usuario.Rol rol;
}
```

#### CreateLaboratorioRequest.java
```java
@Data
public class CreateLaboratorioRequest {
    @NotBlank
    private String nombre;
    
    @NotBlank
    private String ubicacion;
    
    @NotNull
    @Min(1)
    private Integer capacidadEquipos;
    
    private String descripcion;
    
    @NotNull
    private LocalTime horarioApertura;
    
    @NotNull
    private LocalTime horarioCierre;
}
```

### DTOs de Response

#### ApiResponse.java

**Propósito**: Wrapper genérico para todas las respuestas de la API.

```java
@Data
@Builder
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;
    
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
            .success(true)
            .message(message)
            .data(data)
            .timestamp(LocalDateTime.now())
            .build();
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
            .success(false)
            .message(message)
            .data(null)
            .timestamp(LocalDateTime.now())
            .build();
    }
}
```

#### UsuarioResponseDTO.java
```java
@Data
@Builder
public class UsuarioResponseDTO {
    private Long idUsuario;
    private String cedula;
    private String nombres;
    private String apellidos;
    private String email;
    private String rol;
    private Boolean activo;
    private LocalDateTime createdAt;
    // NO incluye password
}
```

#### LoginResponse.java
```java
@Data
@Builder
public class LoginResponse {
    private String token;
    private String refreshToken;
    private Long idUsuario;
    private String email;
    private String nombres;
    private String apellidos;
    private String rol;
}
```

---

## Flujo de Datos Completo

### Ejemplo 1: Registro de Usuario

```mermaid
sequenceDiagram
    participant C as Cliente
    participant AC as AuthController
    participant AS as AuthService
    participant UR as UsuarioRepository
    participant PE as PasswordEncoder
    participant JU as JwtUtil
    participant DB as Base de Datos
    
    C->>AC: POST /api/v1/auth/register<br/>{cedula, nombres, email, password, rol}
    AC->>AC: Validar @Valid RegistroRequest
    AC->>AS: register(request)
    
    AS->>UR: existsByEmail(email)
    UR->>DB: SELECT * FROM usuario WHERE email = ?
    DB-->>UR: false
    UR-->>AS: false
    
    AS->>UR: existsByCedula(cedula)
    UR->>DB: SELECT * FROM usuario WHERE cedula = ?
    DB-->>UR: false
    UR-->>AS: false
    
    AS->>PE: encode(password)
    PE-->>AS: hashedPassword
    
    AS->>AS: Usuario.builder()...build()
    AS->>UR: save(usuario)
    UR->>DB: INSERT INTO usuario...
    DB-->>UR: usuario guardado
    UR-->>AS: usuario
    
    AS->>JU: generateToken(usuario)
    JU-->>AS: accessToken
    
    AS->>JU: generateRefreshToken(usuario)
    JU-->>AS: refreshToken
    
    AS->>AS: LoginResponse.builder()...build()
    AS-->>AC: LoginResponse
    
    AC->>AC: ApiResponse.success(...)
    AC-->>C: 201 Created<br/>ApiResponse<LoginResponse>
```

---

### Ejemplo 2: Login y Petición Autenticada

```mermaid
sequenceDiagram
    participant C as Cliente
    participant AC as AuthController
    participant AM as AuthenticationManager
    participant CUDS as CustomUserDetailsService
    participant AS as AuthService
    participant UR as UsuarioRepository
    participant JU as JwtUtil
    
    Note over C: 1. LOGIN
    C->>AC: POST /api/v1/auth/login<br/>{email, password}
    AC->>AS: login(request, authManager)
    
    AS->>AM: authenticate(email, password)
    AM->>CUDS: loadUserByUsername(email)
    CUDS->>UR: findByEmail(email)
    UR-->>CUDS: Usuario (UserDetails)
    CUDS-->>AM: UserDetails
    AM->>AM: Validar password con BCrypt
    AM-->>AS: Autenticación exitosa
    
    AS->>UR: findByEmail(email)
    UR-->>AS: Usuario
    
    AS->>JU: generateToken(usuario)
    JU-->>AS: accessToken
    
    AS->>JU: generateRefreshToken(usuario)
    JU-->>AS: refreshToken
    
    AS-->>AC: LoginResponse
    AC-->>C: 200 OK<br/>ApiResponse<LoginResponse>
    
    Note over C: 2. PETICIÓN AUTENTICADA
    C->>C: Guardar token
    
    participant JAF as JwtAuthenticationFilter
    participant LC as LaboratorioController
    participant LS as LaboratorioService
    participant LR as LaboratorioRepository
    
    C->>JAF: GET /api/v1/laboratorios<br/>Header: Authorization: Bearer <token>
    JAF->>JAF: Extraer token del header
    JAF->>JU: extractUsername(token)
    JU-->>JAF: email
    
    JAF->>CUDS: loadUserByUsername(email)
    CUDS->>UR: findByEmail(email)
    UR-->>CUDS: Usuario
    CUDS-->>JAF: UserDetails
    
    JAF->>JU: isTokenValid(token, userDetails)
    JU-->>JAF: true
    
    JAF->>JAF: Establecer autenticación en SecurityContext
    JAF->>LC: Continuar con petición
    
    LC->>LS: getAllLaboratorios(pageable)
    LS->>LR: findAll(pageable)
    LR-->>LS: Page<Laboratorio>
    LS->>LS: Convertir a DTOs
    LS-->>LC: Page<LaboratorioDTO>
    
    LC->>LC: ApiResponse.success(...)
    LC-->>C: 200 OK<br/>ApiResponse<Page<LaboratorioDTO>>
```

---

### Ejemplo 3: Crear Novedad con Imágenes

```mermaid
sequenceDiagram
    participant C as Cliente
    participant NC as NovedadController
    participant NS as NovedadService
    participant UR as UsuarioRepository
    participant LR as LaboratorioRepository
    participant ER as EquipoRepository
    participant NR as NovedadRepository
    participant DB as Base de Datos
    
    C->>NC: POST /api/v1/novedades<br/>{idUsuario, idLaboratorio, idEquipo,<br/>titulo, descripcion, urlsImagenes}
    
    NC->>NC: Verificar autorización (@PreAuthorize)
    NC->>NS: createNovedad(request)
    
    NS->>UR: findById(idUsuario)
    UR->>DB: SELECT * FROM usuario WHERE id = ?
    DB-->>UR: Usuario
    UR-->>NS: Usuario
    
    NS->>LR: findById(idLaboratorio)
    LR->>DB: SELECT * FROM laboratorio WHERE id = ?
    DB-->>LR: Laboratorio
    LR-->>NS: Laboratorio
    
    NS->>ER: findById(idEquipo)
    ER->>DB: SELECT * FROM equipo WHERE id = ?
    DB-->>ER: Equipo
    ER-->>NS: Equipo
    
    NS->>NS: Novedad.builder()<br/>.usuario(usuario)<br/>.laboratorio(laboratorio)<br/>.equipo(equipo)<br/>...build()
    
    loop Para cada URL de imagen
        NS->>NS: ImagenNovedad.builder()<br/>.novedad(novedad)<br/>.urlImagen(url)<br/>...build()
        NS->>NS: novedad.getImagenes().add(imagen)
    end
    
    NS->>NR: save(novedad)
    Note over NR,DB: Cascade ALL guarda<br/>automáticamente las imágenes
    NR->>DB: INSERT INTO novedad...
    DB->>DB: INSERT INTO imagen_novedad...
    DB-->>NR: Novedad con imágenes
    NR-->>NS: Novedad
    
    NS->>NS: convertToDTO(novedad)
    NS-->>NC: NovedadDTO
    
    NC->>NC: ApiResponse.success(...)
    NC-->>C: 201 Created<br/>ApiResponse<NovedadDTO>
```

---

## Resumen de Conexiones entre Capas

### Flujo General de una Petición

```
Cliente HTTP
    ↓
[JwtAuthenticationFilter] → Valida token JWT
    ↓
[Controller] → Recibe petición, valida DTOs
    ↓
[Service] → Lógica de negocio, validaciones
    ↓
[Repository] → Acceso a datos
    ↓
[Base de Datos]
    ↓
[Repository] → Retorna entidades
    ↓
[Service] → Convierte a DTOs
    ↓
[Controller] → Envuelve en ApiResponse
    ↓
Cliente HTTP
```

### Dependencias entre Componentes

```mermaid
graph TD
    Controller[Controllers] --> Service[Services]
    Service --> Repository[Repositories]
    Repository --> Entity[Entities]
    
    Controller --> DTO_Request[Request DTOs]
    Controller --> DTO_Response[Response DTOs]
    Service --> DTO_Response
    
    JwtFilter[JwtAuthenticationFilter] --> JwtUtil[JwtUtil]
    JwtFilter --> UserDetailsService[CustomUserDetailsService]
    UserDetailsService --> Repository
    
    SecurityConfig[SecurityConfig] --> JwtFilter
    SecurityConfig --> UserDetailsService
    SecurityConfig --> PasswordEncoder[PasswordEncoder]
    
    AuthService[AuthService] --> JwtUtil
    AuthService --> PasswordEncoder
    AuthService --> Repository
    
    Controller --> SecurityConfig
    
    style Controller fill:#e1f5ff
    style Service fill:#fff4e1
    style Repository fill:#e8f5e9
    style Entity fill:#fce4ec
```

### Tabla de Responsabilidades por Capa

| Capa | Responsabilidad | Ejemplos |
|------|----------------|----------|
| **Entidades** | Modelo de dominio, mapeo ORM | Usuario, Laboratorio, Equipo |
| **Repositorios** | Acceso a datos, consultas | findByEmail(), findByEstado() |
| **Servicios** | Lógica de negocio, validaciones | Validar horarios, encriptar passwords |
| **Controladores** | Endpoints REST, validación de entrada | @PostMapping, @GetMapping |
| **DTOs** | Transferencia de datos, validación | RegistroRequest, UsuarioResponseDTO |
| **Config** | Configuración de seguridad, CORS | SecurityConfig, JwtAuthenticationFilter |
| **Util** | Utilidades transversales | JwtUtil |
| **Exception** | Manejo de errores | GlobalExceptionHandler |

---

## Control de Acceso por Roles

### Matriz de Permisos

| Endpoint | ADMIN | TECNICO | DOCENTE | ESTUDIANTE |
|----------|-------|---------|---------|------------|
| **Usuarios** |
| Listar usuarios | ✅ | ❌ | ❌ | ❌ |
| Actualizar usuario | ✅ | ❌ | ❌ | ❌ |
| **Laboratorios** |
| Crear/Actualizar/Eliminar | ✅ | ✅ | ❌ | ❌ |
| Listar/Ver | ✅ | ✅ | ✅ | ✅ |
| **Equipos** |
| Crear/Actualizar/Eliminar | ✅ | ✅ | ❌ | ❌ |
| Listar/Ver | ✅ | ✅ | ✅ | ✅ |
| **Registros de Uso** |
| Crear registro | ✅ | ✅ | ✅ | ✅ |
| Ver todos | ✅ | ✅ | ❌ | ❌ |
| Ver propios | ✅ | ✅ | ✅ | ✅ |
| **Novedades** |
| Reportar novedad | ✅ | ✅ | ✅ | ✅ |
| Actualizar estado | ✅ | ✅ | ❌ | ❌ |
| Ver todas | ✅ | ✅ | ✅ | ✅ |

### Implementación con @PreAuthorize

```java
// Solo ADMIN
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<?> deleteUsuario(@PathVariable Long id) { ... }

// ADMIN o TECNICO
@PreAuthorize("hasAnyRole('ADMIN', 'TECNICO')")
public ResponseEntity<?> createLaboratorio(@RequestBody CreateLaboratorioRequest request) { ... }

// Cualquier usuario autenticado
@PreAuthorize("isAuthenticated()")
public ResponseEntity<?> createRegistro(@RequestBody CreateRegistroRequest request) { ... }
```

---

## Conclusión

Este sistema implementa una **arquitectura en capas bien definida** con:

1. **Separación de responsabilidades**: Cada capa tiene un propósito claro
2. **Seguridad robusta**: JWT + Spring Security con control de acceso por roles
3. **Escalabilidad**: Fácil agregar nuevas entidades y funcionalidades
4. **Mantenibilidad**: Código organizado y bien estructurado
5. **Trazabilidad**: Auditoría automática con timestamps

### Puntos Clave

- **Entidades** definen el modelo de dominio
- **Repositorios** acceden a la base de datos
- **Servicios** implementan la lógica de negocio
- **Controladores** exponen la API REST
- **DTOs** separan la representación interna de la externa
- **Seguridad** protege endpoints con JWT y roles
- **Excepciones** se manejan globalmente

### Próximos Pasos Recomendados

1. Implementar paginación en todos los endpoints de listado
2. Agregar más validaciones de negocio
3. Implementar caché para consultas frecuentes
4. Agregar logging con SLF4J
5. Implementar tests unitarios e integración
6. Documentar con Swagger todas las operaciones
7. Implementar upload real de imágenes (actualmente solo URLs)
