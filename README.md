# 🚀 TechLab E-Commerce - Backend API

API RESTful desarrollada en **Java** con **Spring Boot** para la gestión integral de la plataforma de comercio electrónico **TechLab**.

La aplicación proporciona los servicios necesarios para la administración del catálogo de productos, procesamiento del carrito de compras, gestión de pedidos y control de acceso basado en roles.

---

# 🛠️ Tecnologías y Arquitectura

Este proyecto está desarrollado siguiendo una **arquitectura en capas** (Controller → Service → Repository).

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven
- Lombok
- Cloudinary SDK

---

# ⚙️ Características principales

- Autenticación con perfiles **ADMIN** y **CLIENTE**.
- CRUD completo de productos.
- Subida de imágenes mediante Cloudinary.
- Borrado lógico (Soft Delete) de productos.
- Gestión completa de pedidos.
- Máquina de estados para pedidos.
- Control automático de stock.
- Inserción automática de datos iniciales (Data Seeding).

---

# 📋 Flujo de Estados de un Pedido

```text
PENDIENTE
      │
      ▼
CONFIRMADO
      │
      ▼
 ENVIADO
      │
      ▼
 ENTREGADO

También puede pasar a:

PENDIENTE ─────► CANCELADO
CONFIRMADO ───► CANCELADO
```

---

# 🚀 Configuración del proyecto

## 1. Requisitos

Instalar previamente:

- Java JDK 17 o superior
- Maven
- MySQL 8

---

## 2. Crear la Base de Datos

Ejecutar:

```sql
CREATE DATABASE techlab_db;

CREATE USER 'techlab_user'@'localhost'
IDENTIFIED BY 'techlab_password';

GRANT ALL PRIVILEGES
ON techlab_db.*
TO 'techlab_user'@'localhost';

FLUSH PRIVILEGES;
```

Spring Boot generará automáticamente todas las tablas.

---

## 3. Configuración

Editar:

```
src/main/resources/application.properties
```

Ejemplo:

```properties
# Puerto

server.port=8080

# Base de Datos

spring.datasource.url=jdbc:mysql://localhost:3306/techlab_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD

# Hibernate

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Cloudinary

cloudinary.cloud-name=TU_CLOUD_NAME
cloudinary.api-key=TU_API_KEY
cloudinary.api-secret=TU_API_SECRET
```

---

## 4. Ejecutar el proyecto

Desde la raíz del proyecto:

```bash
mvn clean install
```

Luego:

```bash
mvn spring-boot:run
```

La API estará disponible en:

```
http://localhost:8080
```

---

# 👤 Usuarios de prueba

Al iniciar por primera vez la aplicación se crean automáticamente dos usuarios.

| Rol | Email | Contraseña |
|------|--------|------------|
| ADMIN | admin@techlab.com | admin123 |
| CLIENTE | cliente@techlab.com | cliente123 |

---

# 📂 Arquitectura del proyecto

```
src
└── main
    ├── java
    │   └── com.techlab.ecommerce
    │       ├── controller
    │       ├── service
    │       ├── repository
    │       ├── model
    │       ├── dto
    │       ├── config
    │       ├── exception
    │       └── EcommerceApplication.java
    │
    └── resources
        └── application.properties
```

---

# 📌 Funcionalidades

## Productos

- Crear productos
- Editar productos
- Eliminar mediante Soft Delete
- Buscar productos
- Listar productos disponibles
- Subir imágenes a Cloudinary

## Categorías

- Crear categorías
- Editar categorías
- Eliminar categorías
- Listar categorías

## Pedidos

- Crear pedido
- Confirmar pedido
- Cancelar pedido
- Enviar pedido
- Entregar pedido
- Consultar historial

## Stock

- Validación de disponibilidad.
- Descuento automático.
- Restauración al cancelar.

---

# 📖 API REST

Ejemplo de endpoints:

## Productos

| Método | Endpoint |
|---------|----------|
| GET | /productos |
| GET | /productos/{id} |
| POST | /productos |
| PUT | /productos/{id} |
| DELETE | /productos/{id} |

## Categorías

| Método | Endpoint |
|---------|----------|
| GET | /categorias |
| POST | /categorias |
| PUT | /categorias/{id} |
| DELETE | /categorias/{id} |

## Pedidos

| Método | Endpoint |
|---------|----------|
| GET | /pedidos |
| GET | /pedidos/{id} |
| POST | /pedidos |
| PUT | /pedidos/{id}/confirmar |
| PUT | /pedidos/{id}/cancelar |
| PUT | /pedidos/{id}/enviar |
| PUT | /pedidos/{id}/entregar |

---

# 🧑‍💻 Autor

**Leandro Nahuel Gomez**

Desarrollador Backend Java

- Java
- Spring Boot
- MySQL
- Hibernate
- Angular
