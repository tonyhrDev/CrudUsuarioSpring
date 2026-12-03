# Proyecto CRUD Usuarios

Sistema de gestión de usuarios (Crear, Leer, Actualizar y Eliminar) desarrollado con **Spring Boot** y **MySQL**, enfocado en la implementación de buenas prácticas de arquitectura y seguridad.

## 📖 Acerca del proyecto
Este proyecto fue desarrollado con fines prácticos y de revisión teórica. Su estructura permite reutilizarlo como base, indagar más en su funcionamiento y realizar los ajustes necesarios para escalarlo hacia un entorno productivo sólido.

## 🛠️ Tecnologías y Frameworks
* **Lenguaje:** Java 17
* **Framework:** Spring Boot 4.2.0
* **Arquitectura:** MVC (Modelo-Vista-Controlador)
* **Base de Datos:** MySQL
* **Gestor de dependencias:** Maven

## 🔐 Seguridad
* **Spring Security:** Control de acceso, autenticación y protección de rutas.
* **Argon2:** Algoritmo utilizado para el cifrado seguro (hashing) de contraseñas.

## ⚙️ Configuración de la Base de Datos

1. Crea una base de datos en tu instancia local de MySQL:
   ```sql
   CREATE DATABASE crud_usuarios;
   ```

2. Configura tus credenciales en el archivo `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/crud_usuarios?useSSL=false&serverTimezone=UTC
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   spring.jpa.hibernate.ddl-auto=update
   ```

## 🚀 Instalación y Ejecución

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com
   cd proyecto-crud-usuarios
   ```

2. **Compilar el proyecto con Maven:**
   ```bash
   mvn clean install
   ```

3. **Ejecutar la aplicación:**
   ```bash
   mvn spring-boot:run
   ```

## 🤝 Contribuciones
Las sugerencias, mejoras y *pull requests* son bienvenidos para continuar fortaleciendo la arquitectura y funcionalidades del proyecto.
