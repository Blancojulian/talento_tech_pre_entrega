package com.demo_talento_tech.repository;

import com.demo_talento_tech.db.AdministradorConexiones;
import com.demo_talento_tech.entity.Bebida;
import com.demo_talento_tech.entity.Comida;
import com.demo_talento_tech.entity.Producto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements IRepository<Producto, Long> {


  public Producto get(Long id) throws Exception {
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "SELECT * FROM productos WHERE id = ?;";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, id);
      ResultSet resultSet = statement.executeQuery();

      if (resultSet.next()) {
        return this.crearProducto(resultSet);
      }
    }
    return null;
  }

  public Producto getByName(String nombre) throws Exception {
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "SELECT * FROM productos WHERE nombre LIKE ?;";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, "%" + nombre + "%");
      ResultSet resultSet = statement.executeQuery();

      if (resultSet.next()) {
        return this.crearProducto(resultSet);
      }
    }
    return null;

  }

  public List<Producto> getAll() throws Exception {
    List<Producto> productos = new ArrayList<>();

    try (Connection conn = AdministradorConexiones.getConnection()) {

      String sql = "SELECT * FROM productos;";

      Statement statement = conn.createStatement();
      ResultSet resultSet = statement.executeQuery(sql);

      while (resultSet.next()) {
        productos.add(this.crearProducto(resultSet));
      }
    }
    return productos;
  }

  public List<Producto> getAllByName(String name) throws Exception {
    List<Producto> productos = new ArrayList<>();

    try (Connection conn = AdministradorConexiones.getConnection()) {

      String sql = "SELECT * FROM productos WHERE nombre LIKE ?;";

      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, "%" + name + "%");
      ResultSet resultSet = statement.executeQuery();

      while (resultSet.next()) {
        productos.add(this.crearProducto(resultSet));
      }
    }
    return productos;
  }

  public Producto create(Producto entity) throws Exception {
    Producto retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "INSERT INTO productos (nombre, precio, stock, tipo_producto) values (?,?,?,?);";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, entity.getNombre());
      statement.setDouble(2, entity.getPrecio());
      statement.setInt(3, entity.getStock());
      statement.setInt(4, entity.getTipoProducto());
      statement.execute();

      ResultSet res = statement.getGeneratedKeys();
      if (res.next()) {
        retorno = new Producto(entity);
        retorno.setId(res.getLong(1));
      }
    }
    return retorno;
  }

  public Comida create(long idProducto, Comida entity) throws Exception {
    Comida retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "INSERT INTO comidas (id_producto, fecha_vencimiento) values (?,?);";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, idProducto);
      statement.setDate(2, new Date(entity.getFechaVencimiento().getTime()));
      statement.execute();

      ResultSet res = statement.getGeneratedKeys();
      if (res.next()) {
        retorno = new Comida(entity);
        retorno.setId(res.getLong(1));
      }
    }
    return retorno;
  }

  public Bebida create(long idProducto, Bebida entity) throws Exception {
    Bebida retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "INSERT INTO bebidas (id_producto, litros) values (?,?);";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, idProducto);
      statement.setDouble(2, entity.getLitros());
      statement.execute();

      ResultSet res = statement.getGeneratedKeys();
      if (res.next()) {
        retorno = new Bebida(entity);
        retorno.setId(res.getLong(1));
      }
    }
    return retorno;
  }

  public Producto update(Long id, Producto entity) throws Exception {
    Producto retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = """
          UPDATE productos SET
          nombre = ?, precio = ?, stock = ?, tipo_producto = ?
          WHERE id = ?
          """;
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, entity.getNombre());
      statement.setDouble(2, entity.getPrecio());
      statement.setInt(3, entity.getStock());
      statement.setInt(4, entity.getTipoProducto());
      statement.setLong(5, id);
      int rows = statement.executeUpdate();
      if (rows > 0) {
        retorno = new Producto(entity);
        retorno.setId(id);
      }
    }
    return retorno;
  }

  public void delete(Long id) throws Exception {
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "DELETE FROM productos WHERE id = ?;";
      var stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      stmt.setLong(1, id);
      stmt.executeUpdate();
    }
  }

  private Producto crearProducto(ResultSet resultSet) throws Exception {

    long id = resultSet.getLong("id");
    String nombre = resultSet.getString("nombre");
    double precio = resultSet.getDouble("precio");
    int stock = resultSet.getInt("stock");
    int tipoProducto = resultSet.getInt("tipo_producto");

    return new Producto(id, nombre, precio, stock, tipoProducto);
  }
}
