package com.app.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // **Asegúrate de cambiar estos valores por los de tu configuración**
    private static final String URL = "jdbc:postgresql://localhost:5432/bd_tap_e1";
    private static final String USER = "admin"; // Tu usuario de BD
    private static final String PASS = "Admin123$"; // Tu contraseña de BD

    public static Connection getConnection() throws SQLException {

        // Establecer la conexión
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
