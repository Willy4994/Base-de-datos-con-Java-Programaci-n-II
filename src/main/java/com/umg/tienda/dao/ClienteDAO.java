package com.umg.tienda.dao;

import com.umg.tienda.conexion.ConexionBD;
import com.umg.tienda.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public boolean insertar(Cliente cliente) {

        String sql = "INSERT INTO clientes "
                   + "(nit, nombre, apellidos, email) "
                   + "VALUES (?, ?, ?, ?)";

        try (
            Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, cliente.getNit());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellidos());
            ps.setString(4, cliente.getEmail());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                "Error al registrar cliente: " + e.getMessage()
            );

            return false;
        }
    }
}