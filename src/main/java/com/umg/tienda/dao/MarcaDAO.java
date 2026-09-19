package com.umg.tienda.dao;
import com.umg.tienda.conexion.ConexionBD; import com.umg.tienda.modelo.Marca; import java.sql.*; import java.util.*;
public class MarcaDAO {
 public List<Marca> listar() throws SQLException { List<Marca> l=new ArrayList<>(); try(Connection c=ConexionBD.obtenerConexion(); PreparedStatement p=c.prepareStatement("SELECT id_marca,nombre FROM marcas ORDER BY id_marca DESC"); ResultSet r=p.executeQuery()){while(r.next())l.add(new Marca(r.getInt(1),r.getString(2)));} return l; }
 public void insertar(Marca m) throws SQLException {try(Connection c=ConexionBD.obtenerConexion(); PreparedStatement p=c.prepareStatement("INSERT INTO marcas(nombre) VALUES(?)")){p.setString(1,m.getNombre());p.executeUpdate();}}
}
