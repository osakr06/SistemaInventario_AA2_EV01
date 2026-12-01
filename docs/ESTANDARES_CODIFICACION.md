# Estandares de codificacion aplicados

Para mantener el codigo legible y facilitar su mantenimiento se aplican las siguientes convenciones:

| Elemento | Convencion | Ejemplo del proyecto |
|---|---|---|
| Paquetes | Letras minusculas | `com.sena.inventario.dao` |
| Clases | UpperCamelCase | `Producto`, `ProductoDAO`, `ConexionBD` |
| Metodos | lowerCamelCase | `listarTodos()`, `buscarPorId()` |
| Variables | lowerCamelCase | `nombre`, `cantidad`, `conexion` |
| Constantes | MAYUSCULAS_CON_GUION_BAJO | `URL_CONEXION` |
| SQL | Palabras clave en mayuscula | `SELECT`, `INSERT`, `UPDATE`, `DELETE` |

Adicionalmente:

- Se utilizan nombres descriptivos en español para facilitar la comprension del modulo.
- Las clases tienen una responsabilidad definida: modelo, acceso a datos, conexion y ejecucion de la aplicacion.
- Se utilizan comentarios para explicar la finalidad de las clases y operaciones principales.
- Se usan `PreparedStatement` para parametrizar las consultas SQL.
- Se implementa `try-with-resources` para cerrar automaticamente conexiones, sentencias y resultados.
- Se validan los datos ingresados: nombre obligatorio, cantidad entera no negativa y precio numerico no negativo.
