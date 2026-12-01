package com.sena.inventario.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Administra la conexion JDBC y la creacion inicial de la base de datos.
 */
public final class ConexionBD {

    private static final String URL_CONEXION = "jdbc:sqlite:data/inventario.db";

    private ConexionBD() {
        // Evita crear instancias de esta clase de utilidad.
    }

    /**
     * Abre una conexion con la base de datos SQLite.
     * La carpeta data se crea automaticamente si no existe.
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            Files.createDirectories(Path.of("data"));
        } catch (IOException excepcion) {
            throw new SQLException("No fue posible crear la carpeta de la base de datos.", excepcion);
        }

        return DriverManager.getConnection(URL_CONEXION);
    }

    /**
     * Crea la tabla productos cuando se ejecuta el programa por primera vez.
     */
    public static void inicializarBaseDatos() throws SQLException {
        String sqlCrearTabla = """
                CREATE TABLE IF NOT EXISTS productos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL CHECK (length(trim(nombre)) > 0),
                    descripcion TEXT,
                    cantidad INTEGER NOT NULL CHECK (cantidad >= 0),
                    precio REAL NOT NULL CHECK (precio >= 0)
                )
                """;

        try (Connection conexion = obtenerConexion();
             Statement sentencia = conexion.createStatement()) {
            sentencia.execute("PRAGMA foreign_keys = ON");
            sentencia.execute(sqlCrearTabla);
        }
    }
}
