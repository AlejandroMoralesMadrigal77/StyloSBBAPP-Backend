# StyloSBBAPP - Backend

API REST desarrollada con **Java** y **Spring Boot** para la gestión y reserva de citas de un salón de peluquería (**StyloSBB**), conectada a una base de datos **MySQL**. Proyecto desarrollado para **2º DAM**.

Este repositorio corresponde al **servidor (backend)**. La aplicación móvil se encuentra en:
- **Frontend (Android):** https://github.com/AlejandroMoralesMadrigal77/StyloSBBAPP-Frontend *(ajusta el nombre si usaste otro)*

---

## Funcionalidades principales

- **Autenticación y roles:** gestión de cuentas de usuario con diferenciación de roles (`CLIENTE` y `ADMIN`).
- **Catálogo de servicios (CRUD):** creación, consulta, actualización y eliminación de servicios (nombre, descripción, precio y duración en minutos).
- **Gestión de citas:**
  - Creación y consulta de reservas por usuario o listado global para administración.
  - Actualización de estado (`PENDIENTE`, `CONFIRMADA`, `COMPLETADA`, `CANCELADA`).
  - Cancelación / eliminación de citas.

---

## Tecnologías utilizadas

- **Lenguaje:** Java `[ej. 17 / 21]`
- **Framework:** Spring Boot `[versión]` (Spring Web / Spring Data JPA)
- **Base de datos:** MySQL `[versión]`
- **IDE:** IntelliJ IDEA
- **Gestor de dependencias:** `[Maven / Gradle]`

---

## Módulos de la API REST
