package com.umg.tienda.dao;
import com.umg.tienda.conexion.ConexionBD; import com.umg.tienda.modelo.Cliente; import java.sql.*; import java.util.*;
public class ClienteDAO {
 public List<Cliente> listar() throws SQLException {List<Cliente> l=new ArrayList<>();try(Connection c=ConexionBD.obtenerConexion();PreparedStatement p=c.prepareStatement("SELECT id_cliente,nit,nombre,apellidos,email FROM clientes ORDER BY id_cliente DESC");ResultSet r=p.executeQuery()){while(r.next())l.add(new Cliente(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5)));}return l;}
 public void insertar(Cliente x)throws SQLException{try(Connection c=ConexionBD.obtenerConexion();PreparedStatement p=c.prepareStatement("INSERT INTO clientes(nit,nombre,apellidos,email) VALUES(?,?,?,?)")){p.setString(1,x.getNit());p.setString(2,x.getNombre());p.setString(3,x.getApellidos());p.setString(4,x.getEmail());p.executeUpdate();}}
}
