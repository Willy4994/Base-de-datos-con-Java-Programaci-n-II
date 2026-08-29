# Tienda JDBC + POO

Proyecto Java basado en el diagrama Entidad-Relación de 7 tablas.

## Requisitos
- Java 17 o superior
- Maven
- MySQL 8 o superior

## Ejecución
1. Ejecute `sql/tienda.sql` en MySQL.
2. Abra `ConexionBD.java`.
3. Cambie `TU_PASSWORD` por la contraseña de su usuario `root`.
4. Desde la carpeta del proyecto ejecute:
   ```bash
   mvn clean compile
   ```
5. Ejecute la clase `com.umg.tienda.Main` desde su IDE.

## Resultado esperado
La consola debe mostrar los 3 empleados insertados en la base de datos.
