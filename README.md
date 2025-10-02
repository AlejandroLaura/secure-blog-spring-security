# 📝 Secure Blog API - Spring Security

Este proyecto es el **Trabajo Práctico Integrador Final** del curso *"Seguridad con Spring Security"* de TodoCode Academy.  
Se trata de una API RESTful para la gestión de un blog online, con **autenticación, autorización y control de acceso** mediante **JWT y OAuth2**.

---

## 🚀 Tecnologías usadas
- Java 17
- Spring Boot 3
- Spring Security (JWT, OAuth2)
- JPA / Hibernate
- MySQL
- Lombok
- Actuator
- Maven

---

## ⚙️ Funcionalidades principales
- 🔑 **Autenticación JWT** para login de usuarios.  
- 🌐 **OAuth2 Login** (Google y GitHub).  
- 🔒 Control de acceso por **Roles y Permisos** (ADMIN, AUTHOR, USER).  
- ✍️ CRUD de **Usuarios, Roles, Permisos, Autores y Posteos**.  
- 🔐 Encriptación de contraseñas con **BCrypt**.  

---

## 🗂️ Modelo de entidades
- **UserSec** → usuarios del sistema (con roles y flags de seguridad).  
- **Role** → nombre y lista de permisos.  
- **Permission** → permisos específicos de acceso.  
- **Author** → autores del blog.  
- **Post** → posteos asociados a autores.  

---

## ▶️ Cómo ejecutar el proyecto
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/TuUsuario/secure-blog-spring-security.git

2.Configurar las variables de entorno para la base de datos en application.properties o application.yml.
3.Levantar la base de datos MySQL.
4.Ejecutar.

🔮 Próximas mejoras

Dockerización con Docker Compose (app + base de datos).

Tests unitarios y de integración.

Documentación con Swagger/OpenAPI.

👨‍💻 Autor: Alejandro Laura
📌 Proyecto académico - TodoCode Academy
   ```bash
   git clone https://github.com/TuUsuario/secure-blog-spring-security.git
