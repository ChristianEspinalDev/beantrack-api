# BeanTrack

**Aplicación backend para la gestión de flotas y servicios de transporte.**

BeanTrack es un proyecto personal desarrollado con Java y Spring Boot cuyo objetivo es construir una aplicación para gestionar vehículos, conductores y servicios de transporte.

El proyecto está planteado como una aplicación backend con arquitectura por capas, persistencia relacional y una evolución progresiva hacia una API REST completa.

Su desarrollo tiene también un objetivo formativo y profesional: aplicar buenas prácticas de programación Java, diseño orientado a objetos, persistencia con JPA y desarrollo backend con Spring Boot.

> **Estado del proyecto:** En desarrollo activo.

---

## Objetivos del proyecto

BeanTrack busca cubrir las operaciones principales de una plataforma de gestión de transporte:

- Gestión de vehículos y conductores.
- Registro y seguimiento de servicios de transporte.
- Asignación de vehículos y conductores a cada servicio.
- Control de disponibilidad y estado de los recursos.
- Consulta del historial de servicios.
- Validación de las condiciones necesarias para realizar un transporte.

El objetivo es desarrollar estas funcionalidades de forma progresiva, manteniendo una estructura clara, mantenible y preparada para incorporar nuevas capacidades.

## Tecnologías

| Tecnología | Utilización |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot 4.x | Framework backend |
| Spring Data JPA | Persistencia y acceso a datos |
| Hibernate ORM | Mapeo objeto-relacional |
| PostgreSQL | Base de datos relacional |
| Neon | Alojamiento de PostgreSQL en la nube |
| Maven | Gestión de dependencias y construcción |
| Lombok | Reducción de código repetitivo |

## Arquitectura

El proyecto sigue una arquitectura por capas, separando las responsabilidades de cada componente.

```text
com.beantrack.beantrack_api
│
├── controller
│
├── dto
│
├── model
│
├── repository
│
├── service
│
└── BeantrackApiApplication.java
```

### Model

Contiene las entidades que representan el dominio de BeanTrack y las enumeraciones que definen sus estados y tipos.

Entidades principales:

- `User`: usuarios y roles de la aplicación.
- `Driver`: información de los conductores y sus permisos.
- `Vehicle`: vehículos, características y capacidad de carga.
- `TransportService`: servicios de transporte y sus asignaciones.

Enumeraciones:

- `UserRole`: ADMIN, DRIVER.
- `VehicleType`: TRUCK, VAN, SMALL_VAN.
- `ServiceStatus`: SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED.

Las relaciones se implementan mediante anotaciones JPA.

### Repository

Contiene las interfaces de acceso a datos mediante Spring Data JPA.

Repositorios previstos:

- `UserRepository`
- `DriverRepository`
- `VehicleRepository`
- `TransportServiceRepository`

Se encargarán de las operaciones de persistencia y de las consultas necesarias para recuperar información del dominio, incluyendo los historiales de vehículos y conductores.

### Service

Contendrá la lógica de negocio y coordinará las operaciones de la aplicación.

Se organizará inicialmente en servicios específicos para cada área funcional:

**VehicleService**
- Alta, consulta y modificación de vehículos.
- Comprobación de matrículas duplicadas.
- Activación y desactivación de vehículos.
- Validación de las características del vehículo.

**DriverService**
- Alta, consulta y modificación de conductores.
- Asociación de conductores con usuarios.
- Comprobación de la actividad del conductor.
- Control de la validez de los permisos de conducir.

**Servicios de gestión de transporte**
- Creación y consulta de servicios.
- Asignación de vehículos y conductores.
- Gestión de los estados del servicio.
- Validación de fechas y peso de carga.
- Control de disponibilidad y prevención de solapamientos.
- Consulta del historial de servicios.

Las reglas de negocio se implementarán en esta capa, utilizando los repositorios para acceder a la información persistida.

### DTO (Data Transfer Object)

Contendrá los objetos utilizados para intercambiar información entre los clientes de la API y la aplicación.

Se utilizarán DTO específicos para las operaciones de entrada y salida, evitando exponer directamente las entidades JPA.

Entre los DTO previstos:

| DTO | Finalidad |
|---|---|
| `VehicleRequestDTO` | Datos para crear o modificar vehículos. |
| `VehicleResponseDTO` | Información de vehículos devuelta por la API. |
| `DriverRequestDTO` | Datos para crear o modificar conductores. |
| `DriverResponseDTO` | Información de conductores devuelta por la API. |
| `TransportServiceRequestDTO` | Datos para registrar un servicio de transporte. |
| `TransportServiceResponseDTO` | Información de un servicio de transporte. |
| `ServiceStatusUpdateDTO` | Datos para actualizar el estado de un servicio. |

Los DTO incorporarán validaciones de los datos de entrada cuando corresponda.

La información sensible, como las contraseñas, no se incluirá en los DTO de respuesta.

### Controller

Contendrá los controladores REST responsables de recibir las peticiones HTTP, delegar las operaciones en la capa Service y devolver las respuestas correspondientes.

Controladores previstos:

- `VehicleController`
- `DriverController`
- `TransportServiceController`

Los recursos principales de la API serán:

| Recurso | Operaciones previstas |
|---|---|
| `/api/vehicles` | Alta, consulta, modificación y gestión de vehículos. |
| `/api/drivers` | Alta, consulta y modificación de conductores. |
| `/api/transport-services` | Creación, consulta y actualización de servicios. |
| `/api/vehicles/{id}/services` | Historial de servicios de un vehículo. |
| `/api/drivers/{id}/services` | Historial de servicios de un conductor. |

Los controladores gestionarán las solicitudes y respuestas HTTP, mientras que las reglas de negocio permanecerán en Service.

La gestión de usuarios y la autenticación se incorporarán en una fase posterior, junto con la seguridad de la API.

## Modelo de dominio

El modelo inicial está compuesto por cuatro entidades principales:

| Entidad | Descripción |
|---|---|
| User | Usuarios y roles de la aplicación. |
| Driver | Información de los conductores y sus permisos. |
| Vehicle | Vehículos, características y capacidad. |
| TransportService | Servicios de transporte y sus asignaciones. |

Las relaciones principales son:

- Un usuario puede tener un perfil de conductor.
- Un conductor puede realizar diferentes servicios de transporte.
- Un vehículo puede participar en diferentes servicios de transporte.
- Cada servicio tiene asignado un conductor y un vehículo.

<img width="1350" height="2310" alt="image" src="https://github.com/user-attachments/assets/d2f02ceb-7ccb-4867-8644-74785e81cee2" />


## Reglas de negocio previstas

La aplicación incorporará validaciones para garantizar la coherencia de las operaciones:

- No permitir matrículas duplicadas.
- Impedir la asignación de vehículos inactivos.
- Impedir la asignación de conductores inactivos.
- Comprobar la validez del permiso de conducir en la fecha del servicio.
- Verificar que el peso de la carga no supere la capacidad del vehículo.
- Comprobar que la fecha de llegada sea posterior a la de salida.
- Evitar que un vehículo o conductor tenga servicios solapados.
- Controlar las transiciones entre los distintos estados de un servicio.

## Estado actual

### Implementado

- [x] Configuración inicial de Spring Boot y Java 21.
- [x] Configuración de PostgreSQL en Neon.
- [x] Definición de las entidades JPA.
- [x] Definición de las enumeraciones del dominio.
- [x] Relaciones entre entidades mediante anotaciones JPA.
- [x] Interfaces Repository mediante Spring Data JPA.
- [x] Generación y actualización inicial del esquema de base de datos mediante Hibernate.
- [x] Comprobación del arranque del contexto de Spring y conexión con PostgreSQL.

### Pendiente de desarrollo

- [ ] Implementación de la lógica de negocio mediante Service.
- [ ] Desarrollo de DTO y validaciones de entrada.
- [ ] Implementación de los controladores REST.
- [ ] Operaciones CRUD de vehículos, conductores y servicios.
- [ ] Gestión centralizada de excepciones.
- [ ] Control de disponibilidad y solapamientos.
- [ ] Consulta del historial de servicios.
- [ ] Pruebas unitarias y de integración.
- [ ] Documentación de la API mediante OpenAPI/Swagger.
- [ ] Integración de seguridad y autenticación.
- [ ] Migraciones de base de datos con Flyway.
- [ ] Docker y despliegue en la nube.

Las funcionalidades pendientes se incorporarán progresivamente. Actualmente, el proyecto se encuentra en su fase inicial de modelado y persistencia y todavía no dispone de endpoints REST funcionales.

## Configuración y ejecución

### Requisitos

- JDK 21.
- Maven Wrapper incluido en el proyecto.
- Acceso a una base de datos PostgreSQL.

### Variables de entorno

La conexión a PostgreSQL se configura mediante variables de entorno para evitar almacenar credenciales en el código fuente.

Es necesario definir:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

`DB_URL` debe contener una URL JDBC de PostgreSQL.

### Ejecución

En Windows, desde el directorio raíz del proyecto:

```powershell
.\mvnw.cmd clean test
```

Para iniciar la aplicación:

```powershell
.\mvnw.cmd spring-boot:run
```

## Evolución del proyecto

BeanTrack se desarrolla de forma incremental, priorizando una base sólida antes de incorporar nuevas tecnologías.

Las siguientes etapas contemplan la implementación de la lógica de negocio, la exposición de la API REST, las pruebas, la seguridad y el despliegue.

Se valorará la incorporación de Spring Security para la autenticación, OAuth2 para el acceso mediante proveedores externos, Flyway para las migraciones de base de datos y Docker para facilitar la ejecución y distribución de la aplicación.

---

**BeanTrack — Proyecto personal de desarrollo backend con Java y Spring Boot.**
