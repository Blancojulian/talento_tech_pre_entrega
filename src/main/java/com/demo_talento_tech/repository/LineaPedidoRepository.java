package com.demo_talento_tech.repository;

import com.demo_talento_tech.db.AdministradorConexiones;
import com.demo_talento_tech.entity.LineaPedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

//id_pedido id_producto nombre_producto
public class LineaPedidoRepository {

  public List<LineaPedido> getLineasPedido(long idPedido) throws Exception {
    List<LineaPedido> lista = new ArrayList<LineaPedido>();
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = """
          SELECT
              lp.id,
              lp.id_pedido,
              lp.id_producto,
              pro.nombre AS nombre_producto,
              lp.precio,
              lp.cantidad
          FROM lineas_pedido lp
          LEFT JOIN productos pro ON lp.id_producto = pro.id
          WHERE lp.id_pedido = ?
          """;
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, idPedido);
      ResultSet resultSet = statement.executeQuery();

      while (resultSet.next()) {
        lista.add(this.crearLineaPedido(resultSet));
      }
    }
    return lista;

  }

  public boolean createLineasPedido(long idPedido, List<LineaPedido> lineasPedido)
      throws Exception {
    Connection auxConn = null;
    String sql = "INSERT INTO lineas_pedido (id_pedido, id_producto, precio, cantidad) VALUES (?, ?, ?, ?)";
    try (Connection conn = AdministradorConexiones.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      auxConn = conn;
      conn.setAutoCommit(false);

      for (LineaPedido linea : lineasPedido) {
        pstmt.setLong(1, idPedido);
        pstmt.setLong(2, linea.getIdProducto());
        pstmt.setDouble(3, linea.getPrecio());
        pstmt.setInt(4, linea.getCantidad());

        pstmt.executeUpdate();

        try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
          if (generatedKeys.next()) {
            linea.setId(generatedKeys.getLong(1));
            linea.setIdPedido(idPedido);
          }
        }
      }

      conn.commit();
      conn.setAutoCommit(true);
      return true;

    } catch (SQLException e) {
      try {
        if (auxConn != null) {
          auxConn.rollback();
          auxConn.setAutoCommit(true);
        }

      } catch (SQLException ex) {
        ex.printStackTrace();
      }
      e.printStackTrace();
      return false;
    }
  }

  public void deleteLineasPedido(long idPedido) throws Exception {
    List<LineaPedido> lista = new ArrayList<LineaPedido>();
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "DELETE FROM lineas_pedido WHERE id_pedido = ?";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, idPedido);
      statement.executeUpdate();
    }

  }


  private LineaPedido crearLineaPedido(ResultSet resultSet) throws Exception {

    long id = resultSet.getLong("id");
    long idPedido = resultSet.getLong("id_pedido");
    long idProducto = resultSet.getLong("id_producto");
    String nombreProducto = resultSet.getString("nombre_producto");
    double precio = resultSet.getDouble("precio");
    int cantidad = resultSet.getInt("cantidad");
    return new LineaPedido(id, idPedido, idProducto, nombreProducto, precio, cantidad);
  }
}
