package com.umg.tienda.dao;
import com.umg.tienda.conexion.ConexionBD; import com.umg.tienda.modelo.Producto; import java.sql.*; import java.util.*;
public class ProductoDAO {
 public List<Producto> listar()throws SQLException{List<Producto> l=new ArrayList<>();try(Connection c=ConexionBD.obtenerConexion();PreparedStatement p=c.prepareStatement("SELECT id_producto,id_marca,nombre,precio,stock FROM productos ORDER BY id_producto DESC");ResultSet r=p.executeQuery()){while(r.next())l.add(new Producto(r.getInt(1),r.getInt(2),r.getString(3),r.getDouble(4),r.getInt(5)));}return l;}
 public void insertar(Producto x)throws SQLException{try(Connection c=ConexionBD.obtenerConexion();PreparedStatement p=c.prepareStatement("INSERT INTO productos(id_marca,nombre,precio,stock) VALUES(?,?,?,?)")){p.setInt(1,x.getIdMarca());p.setString(2,x.getNombre());p.setDouble(3,x.getPrecio());p.setInt(4,x.getStock());p.executeUpdate();}}
}
