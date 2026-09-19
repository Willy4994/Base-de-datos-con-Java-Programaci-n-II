# Tienda MVC con Bootstrap

Proyecto académico desarrollado en Java para demostrar arquitectura **Modelo–Vista–Controlador (MVC)**, persistencia con **JDBC/MySQL** e interfaces responsivas con **Bootstrap**.

## Módulos implementados
- Marcas: registro y visualización.
- Productos: registro y visualización, asociados a una marca.
- Clientes: registro y visualización.

## Arquitectura
- **Modelo:** clases Java en `com.umg.tienda.modelo`.
- **Acceso a datos:** DAO en `com.umg.tienda.dao`.
- **Controladores:** Servlets en `com.umg.tienda.controlador`.
- **Vistas:** JSP dentro de `src/main/webapp/WEB-INF/views`.

## Tecnologías
Java 17, Maven, Jakarta Servlet/JSP, JDBC, MySQL y Bootstrap 5.

## Cómo ejecutar
1. Ejecutar `sql/tienda.sql` en MySQL.
2. Revisar usuario y contraseña en `ConexionBD.java` (por defecto: `root` / `Root1234!`).
3. Abrir el proyecto Maven en NetBeans.
4. Configurar Apache Tomcat 10.1+ como servidor.
5. Ejecutar **Clean and Build** y luego **Run**.
6. Abrir la aplicación y navegar entre Marcas, Productos y Clientes.

> Si tu contraseña de MySQL es distinta, cambia `PASSWORD` en `src/main/java/com/umg/tienda/conexion/ConexionBD.java`.

## Video demostrativo
**Link del video:** PEGAR_AQUI_EL_ENLACE_DEL_VIDEO

Duración máxima solicitada: 2 minutos.
