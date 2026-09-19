package com.umg.tienda.dao;

import com.umg.tienda.conexion.ConexionBD;
import com.umg.tienda.modelo.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public List<Empleado> listarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();

        String sql = """
                SELECT id_empleado, id_puesto, nombre, apellidos, fecha_contratacion
                FROM empleados
                ORDER BY id_empleado
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                Empleado empleado = new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getInt("id_puesto"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getDate("fecha_contratacion").toLocalDate()
                );

                empleados.add(empleado);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar empleados: " + e.getMessage());
        }

        return empleados;
    }
}
