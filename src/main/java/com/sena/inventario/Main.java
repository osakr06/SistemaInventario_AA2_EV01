package com.sena.inventario;

import com.sena.inventario.dao.ProductoDAO;
import com.sena.inventario.database.ConexionBD;
import com.sena.inventario.model.Producto;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;

/**
 * Punto de entrada. Presenta un menu de consola para administrar el inventario.
 */
public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final ProductoDAO PRODUCTO_DAO = new ProductoDAO();
    private static final NumberFormat FORMATO_MONEDA =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"));

    public static void main(String[] args) {
        try {
            ConexionBD.inicializarBaseDatos();
            System.out.println("Base de datos lista.\n");
            iniciarAplicacion();
        } catch (SQLException excepcion) {
            System.err.println("No fue posible iniciar el sistema: " + excepcion.getMessage());
        }
    }

    /** Controla el ciclo principal del menu. */
    private static void iniciarAplicacion() {
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            String opcion = SCANNER.nextLine().trim();

            try {
                switch (opcion) {
                    case "1" -> registrarProducto();
                    case "2" -> listarProductos();
                    case "3" -> consultarProducto();
                    case "4" -> actualizarProducto();
                    case "5" -> eliminarProducto();
                    case "0" -> {
                        continuar = false;
                        System.out.println("Gracias por utilizar el Sistema de Inventario.");
                    }
                    default -> System.out.println("Opcion no valida. Seleccione una opcion del menu.");
                }
            } catch (SQLException excepcion) {
                System.out.println("Se presento un error al acceder a la base de datos: "
                        + excepcion.getMessage());
            }

            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("====================================");
        System.out.println("       SISTEMA DE INVENTARIO");
        System.out.println("====================================");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Consultar producto por ID");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    /** Registra un nuevo producto (Create). */
    private static void registrarProducto() throws SQLException {
        System.out.println("\n--- REGISTRAR PRODUCTO ---");
        String nombre = leerTextoObligatorio("Nombre: ", 100);
        String descripcion = leerTextoOpcional("Descripcion: ", 250);
        int cantidad = leerEnteroNoNegativo("Cantidad disponible: ");
        double precio = leerPrecio("Precio unitario: ");

        Producto producto = new Producto(nombre, descripcion, cantidad, precio);
        int idGenerado = PRODUCTO_DAO.crear(producto);
        System.out.println("Producto registrado correctamente. ID asignado: " + idGenerado);
    }

    /** Muestra todos los productos (Read). */
    private static void listarProductos() throws SQLException {
        System.out.println("\n--- LISTADO DE PRODUCTOS ---");
        List<Producto> productos = PRODUCTO_DAO.listarTodos();

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        System.out.printf("%-5s %-25s %-28s %-10s %-15s%n",
                "ID", "NOMBRE", "DESCRIPCION", "CANTIDAD", "PRECIO");
        System.out.println("------------------------------------------------------------------------------------------");

        for (Producto producto : productos) {
            String descripcion = producto.getDescripcion() == null ? "" : producto.getDescripcion();
            if (descripcion.length() > 27) {
                descripcion = descripcion.substring(0, 24) + "...";
            }
            System.out.printf("%-5d %-25s %-28s %-10d %-15s%n",
                    producto.getId(),
                    limitarTexto(producto.getNombre(), 24),
                    descripcion,
                    producto.getCantidad(),
                    FORMATO_MONEDA.format(producto.getPrecio()));
        }
    }

    /** Consulta un producto por su ID (Read). */
    private static void consultarProducto() throws SQLException {
        System.out.println("\n--- CONSULTAR PRODUCTO ---");
        int id = leerEnteroPositivo("Ingrese el ID del producto: ");
        Optional<Producto> producto = PRODUCTO_DAO.buscarPorId(id);

        if (producto.isPresent()) {
            mostrarDetalle(producto.get());
        } else {
            System.out.println("No se encontro un producto con el ID " + id + ".");
        }
    }

    /** Modifica los datos de un producto (Update). */
    private static void actualizarProducto() throws SQLException {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
        int id = leerEnteroPositivo("Ingrese el ID del producto que desea actualizar: ");
        Optional<Producto> productoEncontrado = PRODUCTO_DAO.buscarPorId(id);

        if (productoEncontrado.isEmpty()) {
            System.out.println("No existe un producto con ese ID.");
            return;
        }

        System.out.println("Ingrese los nuevos datos del producto:");
        String nombre = leerTextoObligatorio("Nombre: ", 100);
        String descripcion = leerTextoOpcional("Descripcion: ", 250);
        int cantidad = leerEnteroNoNegativo("Cantidad disponible: ");
        double precio = leerPrecio("Precio unitario: ");

        Producto producto = new Producto(id, nombre, descripcion, cantidad, precio);
        if (PRODUCTO_DAO.actualizar(producto)) {
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("No se realizaron cambios. Verifique el ID.");
        }
    }

    /** Elimina un producto luego de solicitar confirmacion (Delete). */
    private static void eliminarProducto() throws SQLException {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        int id = leerEnteroPositivo("Ingrese el ID del producto que desea eliminar: ");
        Optional<Producto> producto = PRODUCTO_DAO.buscarPorId(id);

        if (producto.isEmpty()) {
            System.out.println("No existe un producto con ese ID.");
            return;
        }

        mostrarDetalle(producto.get());
        System.out.print("Confirma la eliminacion? (S/N): ");
        String confirmacion = SCANNER.nextLine().trim();

        if (confirmacion.equalsIgnoreCase("S")) {
            if (PRODUCTO_DAO.eliminar(id)) {
                System.out.println("Producto eliminado correctamente.");
            } else {
                System.out.println("No fue posible eliminar el producto.");
            }
        } else {
            System.out.println("Operacion cancelada.");
        }
    }

    private static void mostrarDetalle(Producto producto) {
        System.out.println("ID: " + producto.getId());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Descripcion: " + producto.getDescripcion());
        System.out.println("Cantidad: " + producto.getCantidad());
        System.out.println("Precio: " + FORMATO_MONEDA.format(producto.getPrecio()));
    }

    private static String leerTextoObligatorio(String mensaje, int longitudMaxima) {
        while (true) {
            System.out.print(mensaje);
            String valor = SCANNER.nextLine().trim();

            if (valor.isEmpty()) {
                System.out.println("Este campo es obligatorio.");
            } else if (valor.length() > longitudMaxima) {
                System.out.println("El texto no puede superar " + longitudMaxima + " caracteres.");
            } else {
                return valor;
            }
        }
    }

    private static String leerTextoOpcional(String mensaje, int longitudMaxima) {
        while (true) {
            System.out.print(mensaje);
            String valor = SCANNER.nextLine().trim();

            if (valor.length() > longitudMaxima) {
                System.out.println("El texto no puede superar " + longitudMaxima + " caracteres.");
            } else {
                return valor;
            }
        }
    }

    private static int leerEnteroPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = SCANNER.nextLine().trim();
            try {
                int numero = Integer.parseInt(valor);
                if (numero > 0) {
                    return numero;
                }
            } catch (NumberFormatException excepcion) {
                // Se solicita nuevamente el dato cuando no es un entero valido.
            }
            System.out.println("Ingrese un numero entero mayor que cero.");
        }
    }

    private static int leerEnteroNoNegativo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = SCANNER.nextLine().trim();
            try {
                int numero = Integer.parseInt(valor);
                if (numero >= 0) {
                    return numero;
                }
            } catch (NumberFormatException excepcion) {
                // Se solicita nuevamente el dato cuando no es un entero valido.
            }
            System.out.println("Ingrese un numero entero igual o mayor que cero.");
        }
    }

    private static double leerPrecio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = SCANNER.nextLine().trim().replace(',', '.');
            try {
                double precio = Double.parseDouble(valor);
                if (Double.isFinite(precio) && precio >= 0) {
                    return precio;
                }
            } catch (NumberFormatException excepcion) {
                // Se solicita nuevamente el dato cuando no es un precio valido.
            }
            System.out.println("Ingrese un precio numerico igual o mayor que cero. Ejemplo: 12500.50");
        }
    }

    private static String limitarTexto(String texto, int longitudMaxima) {
        if (texto == null) {
            return "";
        }
        return texto.length() > longitudMaxima
                ? texto.substring(0, longitudMaxima - 3) + "..."
                : texto;
    }
}
