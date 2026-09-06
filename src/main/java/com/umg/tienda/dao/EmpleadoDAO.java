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

    public boolean insertar(Empleado empleado) {

        String sql = "INSERT INTO empleados "
                   + "(id_puesto, nombre, apellidos, fecha_contratacion) "
                   + "VALUES (?, ?, ?, ?)";

        try (
            Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setInt(1, empleado.getIdPuesto());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getApellidos());

            ps.setDate(
                4,
                java.sql.Date.valueOf(
                    empleado.getFechaContratacion()
                )
            );

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                "Error al registrar empleado: " + e.getMessage()
            );

            return false;
        }
    }

    public List<Empleado> listarEmpleados() {

        List<Empleado> empleados = new ArrayList<>();

        String sql = "SELECT id_empleado, id_puesto, nombre, "
                   + "apellidos, fecha_contratacion "
                   + "FROM empleados "
                   + "ORDER BY id_empleado";

        try (
            Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Empleado empleado = new Empleado(
                    rs.getInt("id_empleado"),
                    rs.getInt("id_puesto"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getDate(
                        "fecha_contratacion"
                    ).toLocalDate()
                );

                empleados.add(empleado);
            }

        } catch (SQLException e) {

            System.out.println(
                "Error al consultar empleados: "
                + e.getMessage()
            );
        }

        return empleados;
    }
}