package com.sena.inventario.dao;

import com.sena.inventario.database.ConexionBD;
import com.sena.inventario.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Contiene las operaciones de acceso a datos (CRUD) para los productos.
 */
public class ProductoDAO {

    /** Inserta un producto y devuelve el identificador generado por la base de datos. */
    public int crear(Producto producto) throws SQLException {
        String sql = "INSERT INTO productos (nombre, descripcion, cantidad, precio) VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getNombre());
            sentencia.setString(2, producto.getDescripcion());
            sentencia.setInt(3, producto.getCantidad());
            sentencia.setDouble(4, producto.getPrecio());
            sentencia.executeUpdate();

            // SQLite permite consultar el ultimo ID generado en la misma conexion.
            try (Statement consultaId = conexion.createStatement();
                 ResultSet resultado = consultaId.executeQuery("SELECT last_insert_rowid()")) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
        }

        throw new SQLException("No fue posible obtener el ID del producto creado.");
    }

    /** Consulta todos los productos registrados. */
    public List<Producto> listarTodos() throws SQLException {
        String sql = "SELECT id, nombre, descripcion, cantidad, precio FROM productos ORDER BY id";
        List<Producto> productos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                productos.add(mapearProducto(resultado));
            }
        }

        return productos;
    }

    /** Busca un producto por su identificador. */
    public Optional<Producto> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, cantidad, precio FROM productos WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearProducto(resultado));
                }
            }
        }

        return Optional.empty();
    }

    /** Actualiza los datos de un producto existente. */
    public boolean actualizar(Producto producto) throws SQLException {
        String sql = "UPDATE productos SET nombre = ?, descripcion = ?, cantidad = ?, precio = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getNombre());
            sentencia.setString(2, producto.getDescripcion());
            sentencia.setInt(3, producto.getCantidad());
            sentencia.setDouble(4, producto.getPrecio());
            sentencia.setInt(5, producto.getId());

            return sentencia.executeUpdate() > 0;
        }
    }

    /** Elimina un producto por su identificador. */
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;
        }
    }

    /** Convierte una fila del ResultSet en un objeto Producto. */
    private Producto mapearProducto(ResultSet resultado) throws SQLException {
        return new Producto(
                resultado.getInt("id"),
                resultado.getString("nombre"),
                resultado.getString("descripcion"),
                resultado.getInt("cantidad"),
                resultado.getDouble("precio")
        );
    }
}
