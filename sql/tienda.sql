DROP DATABASE IF EXISTS tienda_poo;
CREATE DATABASE tienda_poo
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE tienda_poo;

CREATE TABLE puestos (
    id_puesto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    salario_base FLOAT NOT NULL
);

CREATE TABLE empleados (
    id_empleado INT AUTO_INCREMENT PRIMARY KEY,
    id_puesto INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_contratacion DATE NOT NULL,
    CONSTRAINT fk_empleados_puestos
        FOREIGN KEY (id_puesto) REFERENCES puestos(id_puesto)
);

CREATE TABLE marcas (
    id_marca INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

CREATE TABLE productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    id_marca INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    precio FLOAT NOT NULL,
    stock INT NOT NULL,
    CONSTRAINT fk_productos_marcas
        FOREIGN KEY (id_marca) REFERENCES marcas(id_marca)
);

CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nit VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

CREATE TABLE facturas (
    id_factura INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_empleado INT NOT NULL,
    fecha DATETIME NOT NULL,
    total FLOAT NOT NULL,
    CONSTRAINT fk_facturas_clientes
        FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    CONSTRAINT fk_facturas_empleados
        FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado)
);

CREATE TABLE detalle_facturas (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_factura INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario FLOAT NOT NULL,
    subtotal FLOAT NOT NULL,
    CONSTRAINT fk_detalles_facturas
        FOREIGN KEY (id_factura) REFERENCES facturas(id_factura),
    CONSTRAINT fk_detalles_productos
        FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);

-- 3 registros por tabla
INSERT INTO puestos (nombre, salario_base) VALUES
('Cajero', 4200.00),
('Vendedor', 4500.00),
('Supervisor', 6000.00);

INSERT INTO empleados (id_puesto, nombre, apellidos, fecha_contratacion) VALUES
(1, 'Ana', 'López', '2025-01-15'),
(2, 'Carlos', 'Pérez', '2024-08-10'),
(3, 'María', 'Gómez', '2023-03-20');

INSERT INTO marcas (nombre) VALUES
('Samsung'),
('Logitech'),
('Kingston');

INSERT INTO productos (id_marca, nombre, precio, stock) VALUES
(1, 'Monitor 24 pulgadas', 1250.00, 10),
(2, 'Mouse inalámbrico', 185.00, 25),
(3, 'Memoria USB 64 GB', 95.00, 40);

INSERT INTO clientes (nit, nombre, apellidos, email) VALUES
('5487963-1', 'Luis', 'Ramírez', 'luis.ramirez@example.com'),
('7854126-9', 'Sofía', 'Morales', 'sofia.morales@example.com'),
('CF', 'Pedro', 'Castillo', 'pedro.castillo@example.com');

INSERT INTO facturas (id_cliente, id_empleado, fecha, total) VALUES
(1, 1, '2026-08-20 10:30:00', 1435.00),
(2, 2, '2026-08-21 14:15:00', 190.00),
(3, 3, '2026-08-22 09:00:00', 1250.00);

INSERT INTO detalle_facturas
(id_factura, id_producto, cantidad, precio_unitario, subtotal) VALUES
(1, 1, 1, 1250.00, 1250.00),
(1, 2, 1, 185.00, 185.00),
(2, 3, 2, 95.00, 190.00),
(3, 1, 1, 1250.00, 1250.00);
