package com.app.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PersonaDAO {

    public boolean guardar(Persona persona) {
        // Query de inserción. Usamos '?' para evitar inyección SQL (PreparedStatement)
        String sql = "INSERT INTO persona (curp,nombre, primer_apellido,segundo_apellido) VALUES (?,?,?,?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 1. Asignar los valores del objeto Persona a los parámetros del SQL
            ps.setString(1, persona.getCurp());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getPrimerapellido());
            ps.setString(4, persona.getSegundoapellido());


            // 2. Ejecutar la sentencia de actualización (INSERT)
            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0; // Retorna true si se insertó al menos una fila

        } catch (SQLException e) {
            System.err.println("Error al guardar la persona: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    //Select
    //Modificar
    //Eliminar

}
