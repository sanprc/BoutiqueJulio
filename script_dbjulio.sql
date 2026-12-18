
DROP DATABASE IF EXISTS dbjulio;
CREATE DATABASE dbjulio;
USE dbjulio;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(250) NOT NULL UNIQUE,
    clave VARCHAR(1024) NOT NULL,
    salt VARCHAR(10) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    pregunta VARCHAR(150) NULL,
    respuesta VARCHAR(100) NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE persona (
    cedula VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL
);

CREATE TABLE proveedor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    empresa VARCHAR(100) NOT NULL UNIQUE,
    tipo_proveedor VARCHAR(30) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    direccion VARCHAR(200) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    cedula VARCHAR(20) NOT NULL UNIQUE,
    FOREIGN KEY (cedula) REFERENCES persona(cedula)
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    categoria VARCHAR(30) NOT NULL,
    talla VARCHAR(10) NOT NULL,
    color VARCHAR(30) NOT NULL,
    descripcion VARCHAR(255) NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    id_proveedor INT NULL,
    imagen VARCHAR(255) NULL,
    FOREIGN KEY (id_proveedor) REFERENCES proveedor(id) ON DELETE SET NULL
);

INSERT INTO persona (cedula, nombre, apellidos) VALUES
('1-1234-5678', 'Maria', 'Rojas Mora'),
('2-0456-0789', 'Luis', 'Vargas Solis'),
('1-0987-6543', 'Ana', 'Jimenez Castro'),
('3-0321-0654', 'Carlos', 'Mora Salas');

INSERT INTO proveedor (empresa, tipo_proveedor, telefono, correo, direccion, activo, cedula) VALUES
('Distribuidora Moda CR', 'Ropa', '8888-1234', 'ventas@modacr.com', 'San Jose, Escazu, 200 m norte del parque', TRUE, '1-1234-5678'),
('Calzado Express S.A.', 'Calzado', '2222-4567', 'pedidos@calzadoexpress.com', 'Heredia, Santo Domingo, frente a la iglesia', TRUE, '2-0456-0789'),
('Accesorios Luna', 'Accesorios', '8765-4321', 'contacto@accesoriosluna.com', 'Alajuela, Centro, local 12', TRUE, '1-0987-6543'),
('Textiles del Sol', 'Telas', '2440-1122', 'info@textilesdelsol.com', 'Cartago, Paraiso, zona industrial', FALSE, '3-0321-0654');

INSERT INTO producto (codigo, nombre, marca, categoria, talla, color, descripcion, precio, stock, id_proveedor, imagen) VALUES
('BL-001', 'Blusa floral manga corta', 'Zara', 'Blusas', 'M', 'Rosado', 'Blusa liviana con estampado de flores, ideal para el verano.', 18500, 12, 1, 'fotos/blusa_floral.png'),
('PN-014', 'Jean skinny azul', 'Levis', 'Pantalones', 'L', 'Azul', 'Jean de corte ajustado y tela elastica.', 32900, 7, 1, 'fotos/jean_azul.png'),
('VS-021', 'Vestido de verano', 'Mango', 'Vestidos', 'S', 'Coral', 'Vestido corto con cinturon, tela fresca.', 27500, 5, 1, 'fotos/vestido_verano.png'),
('ZP-005', 'Sandalias de tacon', 'Steve Madden', 'Zapatos', '38', 'Cafe', 'Sandalias con tacon ancho y correa ajustable.', 41000, 2, 2, 'fotos/sandalias_tacon.png'),
('AC-010', 'Cartera morada', 'Nine West', 'Accesorios', 'Unica', 'Morado', 'Cartera mediana con asa y cierre dorado.', 36000, 9, 3, 'fotos/cartera_morada.png'),
('FL-003', 'Falda plisada', 'H&M', 'Faldas', 'M', 'Verde', 'Falda plisada de largo medio.', 15900, 3, 1, 'fotos/falda_plisada.png');
