
# QuickNote API

## Descripción

QuickNote API es una API REST desarrollada para gestionar tareas,
permitiendo crear, buscar, actualizar y eliminar registros.

El proyecto utiliza una arquitectura por capas para facilitar
la comprensión del código.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit
- MockMvc
- Postman
- Docker
- Git

## Arquitectura del proyecto

- Model: representación de las entidades.
- Repository: acceso a la base de datos.
- Service: lógica de negocio.
- Controller: gestión de solicitudes HTTP.
- Exception: manejo centralizado de errores.

## Requisitos

Para ejecución local:

- Java 21
- Maven Wrapper incluido en el proyecto.

Para ejecución mediante contenedores:

- Docker.

## Ejecución local

En Windows:

    .\mvnw.cmd spring-boot:run

En Linux:

    chmod +x mvnw
    ./mvnw spring-boot:run

La API estará disponible en:

    http://localhost:8080/api/tasks

## Ejecución con Docker

Construir la imagen:

    docker build -t quicknote-api .

Crear e iniciar el contenedor:

    docker run -d --name quicknote-container -p 8080:8080 quicknote-api

Consultar contenedores activos:

    docker ps

Detener el contenedor:

    docker stop quicknote-container

Iniciar nuevamente el contenedor:

    docker start quicknote-container

## Endpoints

## Endpoints de la API

Para la gestión de tareas se implementaron los siguientes métodos:

- `GET /api/tasks`: muestra todas las tareas registradas (200).
- `GET /api/tasks/{id}`: permite buscar una tarea por su ID (200).
- `POST /api/tasks`: permite registrar una nueva tarea (201).
- `PUT /api/tasks/{id}`: permite modificar una tarea existente (200).
- `DELETE /api/tasks/{id}`: elimina una tarea por su ID (204).

Los códigos entre paréntesis corresponden a las respuestas HTTP
cuando cada operación se realiza correctamente.

## Ejemplo de solicitud POST

```json
{
    "title": "Estudiar Java",
    "description": "Practicar Spring Boot",
    "isCompleted": false
}
```

## Ejemplo de respuesta

```json
{
    "id": 1,
    "title": "Estudiar Java",
    "description": "Practicar Spring Boot",
    "isCompleted": false
}
```

## Validaciones

- El título es obligatorio.
- El título no puede estar vacío.
- El título no puede contener únicamente espacios.
- La descripción es opcional.
- El estado inicial es false si no se proporciona.
- El identificador se genera automáticamente.

## Manejo de errores


- 400: Solicitud inválida
- 404: Tarea no encontrada

Ejemplo de respuesta:

```json
{
    "message": "No se encontró la tarea con ID 999"
}
```

## Pruebas automatizadas

Se implementaron pruebas utilizando JUnit y MockMvc.

Para ejecutar las pruebas en Windows:

    .\mvnw.cmd clean test

En Linux:

    ./mvnw clean test

Casos evaluados:

- Inicio del contexto de la aplicación.
- Creación exitosa de una tarea.
- Validación de título vacío.
- Validación de título con espacios.
- Consulta de una tarea inexistente.

Resultado de la última ejecución:

- Pruebas ejecutadas: 5
- Fallos: 0
- Errores: 0

## Base de datos

Se utiliza H2 en memoria para facilitar el desarrollo
y las pruebas sin requerir infraestructura adicional.

Los registros no se conservan al reiniciar la aplicación.

## Autora

Sara Figueroa
