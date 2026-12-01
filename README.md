# Sistema de Inventario - GA7-220501096-AA2-EV01

## 1. Descripcion

Aplicacion de consola desarrollada en Java que permite administrar productos de un inventario. El modulo utiliza JDBC para conectarse a una base de datos relacional SQLite y ofrece las operaciones CRUD: crear, consultar, actualizar y eliminar productos.

## 2. Tecnologias

- Java 17 o superior.
- Maven 3.8 o superior.
- JDBC (Java Database Connectivity).
- SQLite mediante el controlador `org.xerial:sqlite-jdbc`.
- Git y GitHub para el control de versiones.

La dependencia JDBC se descarga automaticamente desde Maven Central durante la primera compilacion, por lo que se requiere conexion a Internet en ese momento.

## 3. Requisitos previos

1. Instalar un JDK (se recomienda Java 17 o superior).
2. Instalar Apache Maven.
3. Verificar las instalaciones desde una terminal:

```bash
java -version
mvn -version
```

## 4. Ejecucion

1. Descomprimir la carpeta del proyecto.
2. Abrir una terminal en la carpeta donde se encuentra `pom.xml`.
3. Ejecutar:

```bash
mvn clean compile exec:java
```

La primera ejecucion crea automaticamente la carpeta `data` y el archivo `data/inventario.db`. Tambien crea la tabla `productos` si aun no existe.

## 5. Funcionalidades

| Opcion | Funcionalidad | Operacion CRUD |
|---|---|---|
| 1 | Registrar un producto | Create / INSERT |
| 2 | Listar todos los productos | Read / SELECT |
| 3 | Consultar un producto por ID | Read / SELECT |
| 4 | Actualizar un producto | Update / UPDATE |
| 5 | Eliminar un producto | Delete / DELETE |
| 0 | Salir | — |

Cada producto contiene: identificador, nombre, descripcion, cantidad disponible y precio unitario.

## 6. Estructura del proyecto

```text
SistemaInventario_AA2_EV01/
├── src/
│   └── main/
│       ├── java/com/sena/inventario/
│       │   ├── Main.java
│       │   ├── dao/ProductoDAO.java
│       │   ├── database/ConexionBD.java
│       │   └── model/Producto.java
│       └── resources/schema.sql
├── docs/
├── data/                 (se crea al ejecutar; no se versiona)
├── pom.xml
├── .gitignore
├── README.md
└── ENLACE_REPOSITORIO.txt
```

## 7. Conexion JDBC

La clase `ConexionBD` utiliza `DriverManager.getConnection()` con la URL `jdbc:sqlite:data/inventario.db`. La clase `ProductoDAO` concentra las sentencias SQL y utiliza `PreparedStatement` para enviar los datos a la base de datos de forma parametrizada. Los recursos JDBC se cierran mediante `try-with-resources`.

## 8. Control de versiones con Git

Desde la carpeta del proyecto, ejecutar:

```bash
git init
git add .
git commit -m "Creacion del modulo de inventario en Java con JDBC"
git branch -M main
git remote add origin URL_DE_TU_REPOSITORIO
git push -u origin main
```

Reemplazar `URL_DE_TU_REPOSITORIO` por la URL HTTPS del repositorio creado en GitHub. Registrar la URL real en `ENLACE_REPOSITORIO.txt` antes de entregar.

## 9. Observaciones para la evidencia

- Ejecutar y probar las cinco opciones del menu.
- Tomar capturas de la ejecucion y de las operaciones CRUD para usarlas como soporte si el instructor las solicita.
- No incluir contrasenas ni datos personales sensibles en el repositorio.
- La base de datos local se genera automaticamente y esta excluida de Git mediante `.gitignore`.
