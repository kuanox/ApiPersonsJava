# Persons API

## 🏠 Descripción

Una API RESTful para la gestión de personas con autenticación JWT, construida con Spring Boot. Permite operaciones CRUD completas sobre entidades de personas, incluyendo información de dirección en formato JSON. Incluye documentación interactiva con Swagger UI, validación de datos, manejo robusto de errores y pruebas unitarias e integradas.

## ✨ Características

- 🔐 **Autenticación JWT**: Sistema seguro de autenticación con tokens JWT
- 👥 **Gestión de Personas**: CRUD completo para entidades de personas
- 📍 **Direcciones JSON**: Soporte para direcciones complejas en formato JSONB
- 📄 **Documentación Swagger**: UI interactiva para explorar y probar la API
- ✅ **Validación de Datos**: Validación automática con Jakarta Validation
- 🛡️ **Seguridad**: Configuración de Spring Security con filtros JWT
- 🧪 **Pruebas**: Cobertura con pruebas unitarias e integradas
- 🗄️ **Base de Datos**: Soporte para PostgreSQL (producción) y H2 (desarrollo)

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Descripción |
|------------|---------|-------------|
| **Spring Boot** | 3.5.6 | Framework principal para el backend |
| **Java** | 21 | Lenguaje de programación |
| **PostgreSQL** | 42.7.4 | Base de datos relacional para producción |
| **JWT (JJWT)** | 0.11.5 | Biblioteca para tokens JWT |
| **Lombok** | 1.18.32 | Reducción de código boilerplate |
| **Spring Security** | - | Framework de seguridad |
| **SpringDoc OpenAPI** | 2.6.0 | Generación de documentación Swagger |
| **Jackson** | - | Procesamiento JSON |
| **Hibernate Types** | 2.21.1 | Soporte para tipos JSONB |
| **JUnit** | - | Framework de pruebas |
| **Maven** | - | Gestión de dependencias y build |

## 🚀 Inicio Rápido

### 📋 Prerrequisitos

- **Java 21** o superior instalado
- **Maven 3.6+** para gestión de dependencias
- **PostgreSQL 15+** para entorno de producción (opcional para desarrollo)

### 🏃‍♂️ Ejecución del Proyecto

#### Opción 1: Modo Desarrollo (Recomendado para empezar)

```bash
# Usar perfil de desarrollo con H2 Database
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

#### Opción 2: Modo Producción (con PostgreSQL)

1. **Crear base de datos PostgreSQL:**
   ```sql
   CREATE DATABASE db_persons;
   ```

2. **Configurar credenciales** en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://SERVER:PORT/db_persons
   spring.datasource.username=usuario
   spring.datasource.password=password
   ```

3. **Ejecutar la aplicación:**
   ```bash
   ./mvnw spring-boot:run
   ```

### 🌐 Acceso a la Aplicación

Una vez ejecutada, la aplicación estará disponible en:

- **API Base**: `http://localhost:3000`
- **Swagger UI**: `http://localhost:3000/swagger-ui/index.html`
- **H2 Console** (solo en modo dev): `http://localhost:3000/h2-console`

## 📚 Uso de la API

### 🔑 Autenticación

Primero, registra un usuario o inicia sesión para obtener un token JWT:

#### Registro de Usuario
```bash
POST /api/v1/auth/register
Content-Type: application/json

{
  "firstname": "Juan",
  "lastname": "Pérez",
  "email": "juan.perez@example.com",
  "password": "password123"
}
```

#### Inicio de Sesión
```bash
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "juan.perez@example.com",
  "password": "password123"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 👤 Gestión de Personas

Incluye el token JWT en el header `Authorization: Bearer <token>` para las siguientes operaciones.

#### Crear Persona
```bash
POST /api/v1/persons
Authorization: Bearer <token>
Content-Type: application/json

{
  "rut": "12345678-9",
  "firstname": "María",
  "lastname": "González",
  "birthDate": "1990-05-15",
  "address": {
    "street": "Calle Principal 123",
    "city": "Santiago",
    "country": "Chile",
    "postalCode": "8320000"
  }
}
```

#### Obtener Todas las Personas
```bash
GET /api/v1/persons
Authorization: Bearer <token>
```

#### Obtener Persona por ID
```bash
GET /api/v1/persons/1
Authorization: Bearer <token>
```

#### Actualizar Persona
```bash
PUT /api/v1/persons/1
Authorization: Bearer <token>
Content-Type: application/json

{
  "rut": "12345678-9",
  "firstname": "María",
  "lastname": "Rodríguez",
  "birthDate": "1990-05-15",
  "address": {
    "street": "Nueva Calle 456",
    "city": "Santiago",
    "country": "Chile",
    "postalCode": "8320000"
  }
}
```

#### Eliminar Persona
```bash
DELETE /api/v1/persons/1
Authorization: Bearer <token>
```

## 🗂️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/previred/api/persons/
│   │   ├── config/           # Configuraciones (Security, JWT, Swagger)
│   │   ├── controller/       # Controladores REST
│   │   ├── dto/             # Objetos de Transferencia de Datos
│   │   ├── exeption/        # Manejo de excepciones
│   │   ├── model/           # Entidades JPA
│   │   ├── repository/      # Repositorios de datos
│   │   ├── service/         # Lógica de negocio
│   │   └── PersonApiApplication.java
│   └── resources/           # Archivos de configuración
└── test/                    # Pruebas unitarias e integradas
```

## 🧪 Pruebas

Ejecutar todas las pruebas:

```bash
./mvnw test
```


## 🔧 Configuración

### Variables de Entorno

| Variable | Descripción | Valor por Defecto |
|----------|-------------|-------------------|
| `server.port` | Puerto del servidor | 3000 |
| `spring.profiles.active` | Perfil activo | default |
| `security.jwt.secret-key` | Clave secreta JWT | (requerida) |
| `security.jwt.expiration-time` | Tiempo de expiración JWT | 86400000 (24h) |

### Perfiles de Spring

- **default**: Configuración para producción con PostgreSQL
- **dev**: Configuración para desarrollo con H2 Database

## 📖 API Endpoints

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| POST | `/api/v1/auth/register` | Registrar nuevo usuario | No |
| POST | `/api/v1/auth/login` | Iniciar sesión | No |
| GET | `/api/v1/persons` | Obtener todas las personas | Sí |
| GET | `/api/v1/persons/{id}` | Obtener persona por ID | Sí |
| POST | `/api/v1/persons` | Crear nueva persona | Sí |
| PUT | `/api/v1/persons/{id}` | Actualizar persona | Sí |
| DELETE | `/api/v1/persons/{id}` | Eliminar persona | Sí |


## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.



