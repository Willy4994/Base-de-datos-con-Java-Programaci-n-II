package com.umg.tienda.dao;

import com.umg.tienda.conexion.ConexionBD;
import com.umg.tienda.modelo.Marca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MarcaDAO {

    public boolean insertar(Marca marca) {

        String sql = "INSERT INTO marcas (nombre) VALUES (?)";

        try (
            Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, marca.getNombre());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println(
                "Error al registrar marca: " + e.getMessage()
            );

            return false;
        }
    }
}