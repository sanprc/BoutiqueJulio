# Boutique Julio 👗

Sistema de escritorio para la gestión de una boutique, desarrollado en **Java (Swing)** con **NetBeans** y base de datos **MySQL**.

Proyecto final del curso de Programación.

## Funcionalidades

- **Inicio de sesión** de usuarios, con contraseñas protegidas con SHA-256 y sal (salt)
- **Registro** de nuevos usuarios y **recuperación de contraseña**
- **Administración de productos**: código, nombre, marca, categoría, talla, color, precio, stock e imagen
- **Administración de proveedores**: empresa, tipo, teléfono, correo y dirección
- **Gestión de usuarios**
- Ventana principal (MDI) con menús para cada módulo

## Capturas

<p align="center">
  <img src="capturas/productos.png" alt="Mantenimiento de productos" width="100%">
</p>

<table>
  <tr>
    <td width="35%"><img src="capturas/login.png" alt="Inicio de sesión"></td>
    <td><img src="capturas/proveedores.png" alt="Mantenimiento de proveedores"></td>
  </tr>
  <tr>
    <td align="center">Inicio de sesión</td>
    <td align="center">Mantenimiento de proveedores</td>
  </tr>
</table>

## Tecnologías

- Java SE (Swing), configurado para JDK 26
- NetBeans (proyecto Ant)
- MySQL
- Librerías incluidas en `lib/`:
  - MySQL Connector/J 9.1.0
  - Gson 2.10
  - Apache Commons Codec 1.16.1

## Estructura del proyecto

```
src/
├── clases/        Conexión a la base de datos, encriptación, estilos y utilidades
├── dao/           Acceso a datos (usuarios, personas, productos, proveedores)
│   └── validaciones/
├── dominio/       Clases del modelo (Usuario, Persona, Producto, Proveedor)
├── formularios/   Ventanas de la aplicación (login, registro, productos, proveedores...)
├── imagenes/      Íconos y fondos de la interfaz
└── puertos/       Interfaces
fotos/             Fotos de ejemplo de los productos
script_dbjulio.sql Script para crear la base de datos
```

## Cómo ejecutarlo

1. **Crear la base de datos:** ejecuta el archivo `script_dbjulio.sql` en MySQL (por ejemplo, desde MySQL Workbench). Crea la base `dbjulio` con sus tablas y datos de ejemplo. ⚠️ Si ya existe una base llamada `dbjulio`, el script la borra y la vuelve a crear.
2. **Configurar la conexión:** abre `src/clases/Conexion.java` y cambia el usuario y la contraseña por los de tu MySQL:
   ```java
   private static final String USER = "root";
   private static final String PASSWORD = "Contraseña_de_mysql*";
   ```
3. **Abrir el proyecto** en NetBeans (*File → Open Project*) y verificar que las librerías de la carpeta `lib/` estén agregadas.
4. **Ejecutar** el proyecto (F6). La aplicación inicia en la ventana de inicio de sesión (`formularios.FrmLogin`).

## Autora

**Sandra Milagros Vásquez Piscoya**
