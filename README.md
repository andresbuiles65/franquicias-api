API de Franquicias

Prueba técnica. API REST para manejar franquicias, sus sucursales y los productos que vende cada sucursal.

Hecho con Java 25 y Spring Boot 3.5.6. La base de datos es MySQL y la API se puede levantar junto con la BD usando Docker Compose.

Qué se puede hacer
Crear, listar y buscar franquicias
Agregar sucursales a una franquicia
Agregar productos a una sucursal
Modificar el stock de un producto
Eliminar productos
Consultar el producto con mayor stock por sucursal de una franquicia
Cambiar el nombre a franquicias, sucursales y productos
Tecnologías
Java 25
Spring Boot 3.5.6
Spring Web
Spring Data JPA (Hibernate)
MySQL 8
Lombok
Swagger / OpenAPI (para probar los endpoints)
Maven
Docker y Docker Compose
Modelo de datos
Franquicia: id, nombre. Tiene muchas sucursales.
Sucursal: id, nombre, franquicia a la que pertenece. Tiene muchos productos.
Producto: id, nombre, stock, sucursal a la que pertenece.
Requisitos

Para correrlo con Docker (lo más fácil):

Tener Docker Desktop instalado y corriendo
Puertos 8080 y 3306 libres

Para correrlo sin Docker:

Java 25
Maven
MySQL corriendo en el puerto 3306
Cómo levantar el proyecto
Con Docker (recomendado)

Desde la carpeta del proyecto:

docker compose up -d --build

La primera vez tarda varios minutos porque descarga Maven, compila el proyecto, descarga MySQL y arranca todo.

Para ver los logs:

docker compose logs -f api

Para apagar todo:

docker compose down
Sin Docker
Levantar un MySQL en el puerto 3306 con una base de datos llamada franquicias_db.
Revisar que las credenciales de src/main/resources/application.yml coincidan con tu MySQL.
Correr:
mvnw.cmd clean install
mvnw.cmd spring-boot:run

En Linux o Mac usar ./mvnw en lugar de mvnw.cmd.

Probar la API

Una vez arriba, abrir en el navegador:

Swagger: http://localhost:8080/swagger-ui.html
Health: http://localhost:8080/actuator/health

Desde Swagger se pueden probar todos los endpoints sin necesidad de Postman.

Endpoints

Todas las rutas empiezan con /api/v1/.

Franquicias

POST /franquicias - crear franquicia
GET /franquicias - listar franquicias
GET /franquicias/{id} - buscar franquicia por id
GET /franquicias/{id}/productos-mayor-stock - producto con mayor stock por sucursal
PATCH /franquicias/{id}/nombre - cambiar nombre

Sucursales

POST /franquicias/{franquiciaId}/sucursales - crear sucursal en una franquicia
GET /franquicias/{franquiciaId}/sucursales - listar sucursales de una franquicia
GET /sucursales/{id} - buscar sucursal por id
PATCH /sucursales/{id}/nombre - cambiar nombre

Productos

POST /sucursales/{sucursalId}/productos - crear producto en una sucursal
GET /sucursales/{sucursalId}/productos - listar productos de una sucursal
GET /productos/{id} - buscar producto por id
PUT /productos/{id}/stock - actualizar stock
PATCH /productos/{id}/nombre - cambiar nombre
DELETE /productos/{id} - eliminar producto
Ejemplo

Crear una franquicia:

POST /api/v1/franquicias

{
"nombre": "Reto Empanadas"
}

Respuesta:

{
"id": 1,
"nombre": "Reto Empanadas"
}
Estructura del proyecto
franquicias-api/
├── src/main/java/com/franquicias/api/
│   ├── FranquiciasApiApplication.java
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   └── dto/
│       ├── request/
│       └── response/
├── src/main/resources/
│   └── application.yml
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
Notas
Usé MySQL porque es una de las opciones que decía el enunciado.
Las validaciones de los datos de entrada las hice con anotaciones (@NotBlank, @Min) en los DTOs.
Cuando un recurso no existe devuelve 404, cuando los datos están mal devuelve 400.
Si una sucursal no tiene productos, no aparece en el resultado del endpoint de mayor stock. Si hay empate en stock, se elige el producto con menor id.
Problemas comunes
Si el puerto 8080 está ocupado, cerrar la aplicación que lo esté usando.
Si el puerto 3306 está ocupado, puede ser que ya tengas MySQL instalado localmente. Habría que apagarlo o cambiar el puerto en el docker-compose.
Si la API no arranca, revisar los logs con docker compose logs -f api y confirmar que MySQL esté healthy.