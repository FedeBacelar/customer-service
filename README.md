# Customer Service

Microservicio responsable de registrar, consultar y actualizar clientes. También consulta mediante OpenFeign los productos que cada cliente tiene asociados.

## Funcionalidades

- Registrar clientes.
- Consultar un cliente por ID.
- Actualizar nombre, apellido, correo y teléfono.
- Mantener inmutables el ID y el documento.
- Validar la unicidad de documento y correo.
- Consultar productos asociados mediante `product-service`.
- Persistir los clientes en una base MySQL propia.

## Integración

```mermaid
flowchart LR
    Config["Config Server :8888"] -->|configuración| Customer["customer-service :8081"]
    Customer -->|registro y descubrimiento| Eureka["Eureka Server :8761"]
    Customer -->|Feign: consulta productos| Product["product-service :8082"]
    Product -->|Feign: valida cliente| Customer
    Customer --> DB[("customer_db")]
```

La comunicación entre servicios utiliza sus nombres registrados en Eureka; no se configuran URLs directas entre Customer y Product.

## Arquitectura

El servicio aplica arquitectura hexagonal pragmática:

- **Domain:** modelo y reglas de cliente sin dependencias de Spring, HTTP o JPA.
- **Application:** casos de uso, comandos, vistas y puertos de entrada y salida.
- **Infrastructure:** adaptadores REST, persistencia JPA, cliente Feign y mapeadores.

Los modelos de dominio son independientes de las entidades de persistencia. MapStruct realiza las conversiones entre las distintas representaciones.

## Tecnologías principales

Java 21, Spring Boot 4.1.0, Spring Cloud 2025.1.2, Spring Data JPA, OpenFeign, Eureka Client, Config Client, MySQL, Flyway, MapStruct, Lombok y Springdoc OpenAPI.

## Requisitos

- Java 21.
- MySQL 8.0 o superior accesible; el entorno local fue probado con MySQL 8.4.
- [Config Server](https://github.com/FedeBacelar/config-server) en `localhost:8888`.
- [Eureka Server](https://github.com/FedeBacelar/eureka-server) en `localhost:8761`.
- [Product Service](https://github.com/FedeBacelar/product-service) para consultar productos.

## Base de datos

La base y el usuario deben existir antes de iniciar la aplicación. Con un usuario administrador de MySQL:

```sql
CREATE DATABASE IF NOT EXISTS customer_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

CREATE USER IF NOT EXISTS 'customer_user'@'%'
    IDENTIFIED BY 'customer_local_password';

GRANT ALL PRIVILEGES ON customer_db.* TO 'customer_user'@'%';
```

Flyway ejecuta las migraciones y crea las tablas al iniciar, pero no crea la base ni el usuario.

## Configuración

La aplicación obtiene sus propiedades desde el repositorio remoto [fintech-config](https://github.com/FedeBacelar/fintech-config), a través de Config Server.

Las siguientes variables se definen en el entorno donde se ejecuta `customer-service`:

| Variable | Valor local predeterminado |
|---|---|
| `CUSTOMER_DB_URL` | `jdbc:mysql://localhost:3307/customer_db?useSSL=false&allowPublicKeyRetrieval=true` |
| `CUSTOMER_DB_USERNAME` | `customer_user` |
| `CUSTOMER_DB_PASSWORD` | `customer_local_password` |

Los valores predeterminados corresponden al entorno local de desarrollo. Si MySQL utiliza otro puerto o credenciales, deben sobrescribirse mediante estas variables.

## Ejecución

Orden general del ecosistema:

```text
MySQL → Config Server → Eureka Server → Customer Service y Product Service
```

Customer y Product pueden iniciarse en cualquier orden. Ambos deben estar disponibles para probar todas las operaciones integradas.

Desde este repositorio:

```text
# Windows
.\mvnw.cmd spring-boot:run

# Linux o macOS
./mvnw spring-boot:run
```

El servicio queda disponible en `http://localhost:8081`.

## API REST

| Método | Endpoint | Descripción | Respuesta |
|---|---|---|---|
| `POST` | `/api/customers` | Registra un cliente | `201 Created` |
| `GET` | `/api/customers/{id}` | Consulta un cliente | `200 OK` |
| `PUT` | `/api/customers/{id}` | Actualiza sus datos modificables | `200 OK` |
| `GET` | `/api/customers/{id}/products` | Consulta sus productos mediante Feign | `200 OK` |

Ejemplo de registro:

```http
POST /api/customers
Content-Type: application/json

{
  "document": "30111222",
  "firstName": "Ana",
  "lastName": "García",
  "email": "ana.garcia@example.com",
  "phone": "1122334455"
}
```

La consulta de productos devuelve una lista vacía cuando el cliente existe pero no tiene productos.

## Errores contemplados

| Código | Situación |
|---|---|
| `400 Bad Request` | Cuerpo inválido, incompleto o mal formado |
| `404 Not Found` | Cliente inexistente |
| `409 Conflict` | Documento o correo duplicado |
| `503 Service Unavailable` | Product Service no está disponible |

Estos errores utilizan una respuesta uniforme con fecha, estado HTTP, mensaje, ruta y errores de validación por campo cuando corresponda.

## Documentación y verificación

- Swagger UI: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
- OpenAPI JSON: [http://localhost:8081/v3/api-docs](http://localhost:8081/v3/api-docs)
- Health check: [http://localhost:8081/actuator/health](http://localhost:8081/actuator/health)

Con MySQL y Config Server disponibles:

```text
# Windows
.\mvnw.cmd clean verify

# Linux o macOS
./mvnw clean verify
```

## Repositorios relacionados

- [product-service](https://github.com/FedeBacelar/product-service)
- [config-server](https://github.com/FedeBacelar/config-server)
- [eureka-server](https://github.com/FedeBacelar/eureka-server)
- [fintech-config](https://github.com/FedeBacelar/fintech-config)
