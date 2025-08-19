🧾 Client Service – README

## 📌 Descripción

Microservicio encargado de la gestión de clientes. Implementado con Java 17, Spring Boot 3, arquitectura limpia, 
y comunicación por eventos con RabbitMQ. Incluye documentación Swagger, pruebas unitarias, validación con Postman y
despliegue en contenedores Docker.
---
## ⚙️ Tecnologías utilizadas
- Java 17 + Spring Boot 3
- JPA (Hibernate)
- MySQL
- RabbitMQ
- Swagger (Springdoc OpenAPI)
- Docker & Docker Compose
- Postman (colección de pruebas incluida)
---

## 🚀 Requisitos previos
- Docker instalado (docker -v)
- Docker Compose instalado (docker compose version)
- Puerto 8081 libre para el servicio
- Puerto 3306 libre para MySQL
---

## 🐳 Despliegue con Docker Compose
1. Clonar el repositorio
```bash
  git clone https://github.com/jsandovalz/client-service.git
  cd client-service
 ```
2. Levantar la base de datos MySQL
```bash
docker-compose up -d client-db 
```
3. Crear el package
```bash
  mvn clean install package 
```
4. Levantar los contenedores
```bash
docker compose up --build
```
5. Verificar estado
- API disponible en: http://localhost:8081/api/clients
- Documentación Swagger: http://localhost:8081/swagger-ui/index.html

6. Popular la DB 
```bash
docker exec -i client-db mysql -uuser -p12345 clientdb < src/main/resources/data.sql
```
7. Crear red externa para Docker
```bash
docker network create microservice-net
```
---

## 📖 Documentación con Swagger
Incluye documentación interactiva con Swagger UI para explorar y probar los endpoints.- URL: http://localhost:8081/swagger-ui/index.html
- Generado automáticamente con Springdoc OpenAPI
- Permite probar endpoints directamente desde el navegador

---
## 🧪 Validación de API con Postman
- Abrir Postman
- Importar el archivo: postman/client-service.postman_collection.json
- Ejecutar las pruebas CRUD:
- GET /api/clients
- GET /api/clients/{id}
- POST /api/clients
- PUT /api/clients/{id}
- DELETE /api/clients/{id}
---

## 🧪 Pruebas unitarias
Ejecutar con Maven:
```bash
mvn test
```
Incluye:
- Pruebas de unidad para ClientService
- Pruebas de integración para endpoints REST
---

## 🛠️ Buenas prácticas aplicadas
- Clean Code y Clean Architecture
- Patrón Repository
- DTOs separados de entidades
- Manejo global de excepciones
- Pruebas automatizadas
- Documentación Swagger
- Despliegue Dockerizado con healthchecks
---
 


