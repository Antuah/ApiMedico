# API REST - Médico Virtual

Una API REST para registrar y consultar información de síntomas de pacientes.

## Características

- **Base de datos**: SQLite local (archivo `medicovirtual.db`)
- **Framework**: Spring Boot 3.5.5
- **Java**: Versión 21

## Endpoints Disponibles

### 1. Registrar un Paciente

**POST** `/api/pacientes`

```json
{
    "nombre": "Juan Pérez",
    "edad": 35,
    "sintomas": "Dolor de cabeza, fiebre, dolor de garganta"
}
```

**Respuesta:**
```json
{
    "id": 1,
    "nombre": "Juan Pérez",
    "edad": 35,
    "sintomas": "Dolor de cabeza, fiebre, dolor de garganta",
    "fechaRegistro": "2025-08-28T12:06:22"
}
```

### 2. Consultar Todos los Pacientes

**GET** `/api/pacientes`

**Respuesta:**
```json
[
    {
        "id": 1,
        "nombre": "Juan Pérez",
        "edad": 35,
        "sintomas": "Dolor de cabeza, fiebre, dolor de garganta",
        "fechaRegistro": "2025-08-28T12:06:22"
    }
]
```

### 3. Consultar Paciente por ID

**GET** `/api/pacientes/{id}`

**Respuesta:**
```json
{
    "id": 1,
    "nombre": "Juan Pérez",
    "edad": 35,
    "sintomas": "Dolor de cabeza, fiebre, dolor de garganta",
    "fechaRegistro": "2025-08-28T12:06:22"
}
```

### 4. Buscar Pacientes

**GET** `/api/pacientes/buscar?nombre=Juan`

**GET** `/api/pacientes/buscar?sintoma=fiebre`

## Ejecutar la Aplicación

```bash
./mvnw spring-boot:run
```

La aplicación se ejecutará en `http://localhost:8080`

## Probar la API

### Usando curl:

```bash
# Registrar un paciente
curl -X POST http://localhost:8080/api/pacientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Ana García",
    "edad": 28,
    "sintomas": "Tos seca, dolor de pecho, fatiga"
  }'

# Consultar todos los pacientes
curl http://localhost:8080/api/pacientes

# Buscar por síntomas
curl "http://localhost:8080/api/pacientes/buscar?sintoma=tos"
```

## Base de Datos

Los datos se almacenan en un archivo SQLite local llamado `medicovirtual.db` que se crea automáticamente al ejecutar la aplicación por primera vez.

## Estructura del Proyecto

- `entity/Paciente.java` - Entidad JPA para la tabla de pacientes
- `repository/PacienteRepository.java` - Repositorio para acceso a datos
- `service/PacienteService.java` - Lógica de negocio
- `controller/PacienteController.java` - Controlador REST
- `dto/` - Objetos de transferencia de datos (DTOs)
- `config/SecurityConfig.java` - Configuración de seguridad (deshabilitada para desarrollo)
