# Sistema de Gestión de Historias Clínicas - Backend

API REST desarrollada con Spring Boot 3.x para la gestión de pacientes, médicos e historias clínicas.

## 🚀 Características

- **Spring Boot 3.5.7** con Java 17
- **Spring Data JPA** para persistencia de datos
- **PostgreSQL** como base de datos
- **Validaciones** con `@Valid` y Bean Validation
- **Swagger/OpenAPI** para documentación interactiva de APIs
- **CRUD completo** para Pacientes, Médicos e Historias Clínicas
- **Manejo de errores** centralizado
- **Lombok** para reducir código boilerplate

## 📋 Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- PostgreSQL 12+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🔧 Configuración

### 1. Base de Datos

Crear una base de datos PostgreSQL llamada `notesdb`:

```sql
CREATE DATABASE notesdb;
```

### 2. Configuración de application.properties

El archivo `src/main/resources/application.properties` ya está configurado:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/notesdb
spring.datasource.username=postgres
spring.datasource.password=123456
```

**Importante:** Actualiza el usuario y contraseña según tu configuración de PostgreSQL.

### 3. Instalación de Dependencias

```bash
mvn clean install
```

## ▶️ Ejecución

### Opción 1: Maven
```bash
mvn spring-boot:run
```

### Opción 2: JAR
```bash
mvn clean package
java -jar target/ExamenBackend-0.0.1-SNAPSHOT.jar
```

El servidor se iniciará en: `http://localhost:8081`

## 📚 Documentación de la API

### Swagger UI

Una vez que la aplicación esté ejecutándose, accede a:

```
http://localhost:8081/swagger-ui.html
```

### API Docs (JSON)

```
http://localhost:8081/api-docs
```

## 🌐 Endpoints Principales

### Pacientes (`/api/pacientes`)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/pacientes` | Listar todos los pacientes |
| GET | `/api/pacientes/{dni}` | Buscar paciente por DNI |
| POST | `/api/pacientes` | Crear nuevo paciente |
| PUT | `/api/pacientes/{dni}` | Actualizar paciente |
| DELETE | `/api/pacientes/{dni}` | Eliminar paciente |
| GET | `/api/pacientes/buscar?filtro={texto}` | Buscar pacientes |
| GET | `/api/pacientes/existe/{dni}` | Verificar existencia |

### Médicos (`/api/medicos`)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/medicos` | Listar todos los médicos |
| GET | `/api/medicos/{cmp}` | Buscar médico por CMP |
| POST | `/api/medicos` | Crear nuevo médico |
| PUT | `/api/medicos/{cmp}` | Actualizar médico |
| DELETE | `/api/medicos/{cmp}` | Eliminar médico |
| GET | `/api/medicos/especialidad/{especialidad}` | Buscar por especialidad |
| GET | `/api/medicos/buscar?filtro={texto}` | Buscar médicos |
| GET | `/api/medicos/existe/{cmp}` | Verificar existencia |

### Historias Clínicas (`/api/historias-clinicas`)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/historias-clinicas` | Listar todas las historias |
| GET | `/api/historias-clinicas/{id}` | Buscar historia por ID |
| POST | `/api/historias-clinicas` | Crear nueva historia |
| PUT | `/api/historias-clinicas/{id}` | Actualizar historia |
| DELETE | `/api/historias-clinicas/{id}` | Eliminar historia |
| GET | `/api/historias-clinicas/paciente/{dni}` | Historias de un paciente |
| GET | `/api/historias-clinicas/medico/{cmp}` | Historias de un médico |
| GET | `/api/historias-clinicas/fechas?fechaInicio={fecha}&fechaFin={fecha}` | Por rango de fechas |
| GET | `/api/historias-clinicas/buscar?filtro={texto}` | Buscar historias |
| GET | `/api/historias-clinicas/contar/paciente/{dni}` | Contar historias |

## 📝 Ejemplos de Uso

### Crear un Paciente

```bash
curl -X POST http://localhost:8081/api/pacientes \
  -H "Content-Type: application/json" \
  -d '{
    "pacDni": "12345678",
    "pacNombre": "Juan",
    "pacApellidoPaterno": "Pérez",
    "pacApellidoMaterno": "García",
    "pacDireccion": "Av. Principal 123",
    "pacTelefono": "987654321"
  }'
```

### Crear un Médico

```bash
curl -X POST http://localhost:8081/api/medicos \
  -H "Content-Type: application/json" \
  -d '{
    "medCmp": "CMP12345",
    "medNombre": "Carlos",
    "medApellidos": "López Martínez",
    "espeNombre": "Cardiología"
  }'
```

### Crear una Historia Clínica

```bash
curl -X POST http://localhost:8081/api/historias-clinicas \
  -H "Content-Type: application/json" \
  -d '{
    "pacienteDni": "12345678",
    "medicoCmp": "CMP12345",
    "histDiagnostico": "Hipertensión arterial moderada",
    "histAnalisis": "Presión arterial 140/90, frecuencia cardíaca normal",
    "histTratamiento": "Enalapril 10mg cada 12 horas, control en 15 días"
  }'
```

## 🗂️ Estructura del Proyecto

```
src/main/java/com/leroy/sistemas/examenbackend/
├── config/
│   └── SwaggerConfig.java          # Configuración de Swagger
├── controller/
│   ├── PacienteController.java     # REST API de Pacientes
│   ├── MedicoController.java       # REST API de Médicos
│   ├── HistoriaClinicaController.java  # REST API de Historias
│   └── GlobalExceptionHandler.java # Manejo de excepciones
├── dto/
│   ├── PacienteDTO.java           # DTO para Pacientes
│   ├── MedicoDTO.java             # DTO para Médicos
│   └── HistoriaClinicaDTO.java    # DTO para Historias
├── entity/
│   ├── Paciente.java              # Entidad Paciente
│   ├── Medico.java                # Entidad Médico
│   └── HistoriaClinica.java       # Entidad Historia Clínica
├── repository/
│   ├── PacienteRepository.java    # Repositorio de Pacientes
│   ├── MedicoRepository.java      # Repositorio de Médicos
│   └── HistoriaClinicaRepository.java  # Repositorio de Historias
├── service/
│   ├── PacienteService.java       # Interfaz de servicio
│   ├── MedicoService.java         # Interfaz de servicio
│   └── HistoriaClinicaService.java # Interfaz de servicio
└── serviceImpl/
    ├── PacienteServiceImpl.java   # Implementación del servicio
    ├── MedicoServiceImpl.java     # Implementación del servicio
    └── HistoriaClinicaServiceImpl.java  # Implementación del servicio
```

## 📊 Modelo de Datos

### Paciente
- `pac_dni` (PK): DNI del paciente (8 dígitos)
- `pac_nombre`: Nombre del paciente
- `pac_apellido_paterno`: Apellido paterno
- `pac_apellido_materno`: Apellido materno
- `pac_direccion`: Dirección
- `pac_telefono`: Teléfono

### Médico
- `med_cmp` (PK): CMP del médico
- `med_nombre`: Nombre del médico
- `med_apellidos`: Apellidos del médico
- `espe_nombre`: Especialidad médica

### Historia Clínica
- `hist_id` (PK): ID autoincremental
- `pac_dni` (FK): Referencia al paciente
- `med_cmp` (FK): Referencia al médico
- `hist_fecha_atencion`: Fecha y hora de atención
- `hist_diagnostico`: Diagnóstico médico
- `hist_analisis`: Análisis del paciente
- `hist_tratamiento`: Tratamiento prescrito

## ✅ Validaciones

- **DNI**: Debe tener exactamente 8 dígitos numéricos
- **CMP**: Debe tener entre 4 y 10 caracteres
- **Nombres y Apellidos**: Entre 2 y 100 caracteres
- **Diagnóstico**: Entre 10 y 500 caracteres
- **Análisis y Tratamiento**: Máximo 1000 caracteres
- **Teléfono**: Solo números, espacios, + y -

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.5.7**: Framework principal
- **Spring Data JPA**: Capa de persistencia
- **Spring Validation**: Validaciones de datos
- **PostgreSQL**: Base de datos relacional
- **Lombok**: Reducción de código boilerplate
- **SpringDoc OpenAPI**: Documentación automática (Swagger)
- **Maven**: Gestión de dependencias

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.

## 👨‍💻 Autor

Leroy Sistemas

