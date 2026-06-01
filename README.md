

Microservicio de gestión de direcciones para la plataforma Karübag.

Gestiona las direcciones de retiro de los clientes, permitiendo múltiples direcciones por cliente.
- Java 21
- Spring Boot 3.5.14
- Spring Data JPA
- PostgreSQL (Neon)

`8085`

`karubag_direccion`


| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | /api/direcciones | Listar todas las direcciones |
| GET | /api/direcciones/cliente/{clienteId} | Listar por cliente |
| GET | /api/direcciones/comuna/{comuna} | Listar por comuna |
| GET | /api/direcciones/{id} | Obtener dirección por ID |
| POST | /api/direcciones | Crear dirección |
| PUT | /api/direcciones/{id} | Actualizar dirección |
| DELETE | /api/direcciones/{id} | Eliminar dirección |


```bash
```
```
spring.datasource.url=jdbc:postgresql://<host>/karubag_direccion
spring.datasource.username=<usuario>
spring.datasource.password=<contraseña>
```