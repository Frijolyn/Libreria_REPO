# 📚 Libreria_REPO - Sistema de Gestión de Librería

Este proyecto es una aplicación web backend desarrollada con **Spring Boot** para la administración de una librería. Permite registrar, listar, actualizar y eliminar libros, aplicando buenas prácticas de arquitectura en capas y validación de datos.

## 👨‍🎓 Datos del Estudiante
* **Nombre:** Moreno Derek
* **Asignatura:** Backend
* **NRC:** N0113
* **Institución:** Pontificia Universidad Católica del Ecuador (PUCE)

## 🛠️ Tecnologías Utilizadas
* **Java 21**
* **Spring Boot** (Spring Web, Spring Data JPA)
* **Thymeleaf** (Motor de plantillas)
* **PostgreSQL** (Base de datos)
* **Tailwind CSS & Flowbite** (Estilos y componentes UI)
* **Jakarta Validation** (Validación de formularios)

## ✨ Características Principales
* **CRUD Completo:** Gestión total de libros (Crear, Leer, Actualizar, Eliminar).
* **Nuevos Atributos:** El modelo de datos incluye `isbn`, `anioPublicacion` e `idioma`.
* **Validación con Regex:** Uso de expresiones regulares (`@Pattern`) y `@NotBlank` para asegurar la integridad de los datos (Ej. ISBN de 13 números exactos).
* **Manejo de Errores:** Mensajes de validación dinámicos en el formulario renderizados con Thymeleaf.

## 🚀 Cómo ejecutar el proyecto
1. Asegúrate de tener PostgreSQL corriendo y una base de datos creada.
2. Configura tus credenciales en `src/main/resources/application.properties`.
3. Ejecuta la aplicación usando Maven:
   ```bash
   ./mvnw spring-boot:run
