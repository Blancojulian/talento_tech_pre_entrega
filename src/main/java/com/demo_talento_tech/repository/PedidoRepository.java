package com.demo_talento_tech.repository;

import com.demo_talento_tech.db.AdministradorConexiones;
import com.demo_talento_tech.entity.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepository implements IRepository<Pedido, Long> {

  //por ahora agregar LineaPedidoRepository, pero nose si es mejor hacer un join
  private final LineaPedidoRepository lineaPedidoRepository;

  public PedidoRepository(LineaPedidoRepository lineaPedidoRepository) {
    this.lineaPedidoRepository = lineaPedidoRepository;
  }

  public Pedido get(Long id) throws Exception {
    Pedido pedido = null;

    try (Connection conn = AdministradorConexiones.getConnection()) {

      String sql = "SELECT id, nombre_cliente, fecha FROM pedidos WHERE id = ?";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setLong(1, id);
      ResultSet resultSet = statement.executeQuery();

      if (resultSet.next()) {
        pedido = this.crearPedido(resultSet);
        pedido.setLineasPedido(this.lineaPedidoRepository.getLineasPedido(pedido.getId()));
      }
    }
    return pedido;
  }

  public List<Pedido> getAll() throws Exception {
    List<Pedido> pedidos = new ArrayList<>();

    try (Connection conn = AdministradorConexiones.getConnection()) {

      String sql = "SELECT id, nombre_cliente, fecha FROM pedidos";

      Statement statement = conn.createStatement();
      ResultSet resultSet = statement.executeQuery(sql);

      while (resultSet.next()) {
        var p = this.crearPedido(resultSet);
        p.setLineasPedido(this.lineaPedidoRepository.getLineasPedido(p.getId()));
        pedidos.add(p);
      }
    }
    return pedidos;
  }

  public Pedido create(Pedido entity) throws Exception {
    Pedido retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "INSERT INTO pedidos (nombre_cliente, fecha) values (?, ?);";
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, entity.getNombreCliente());
      statement.setTimestamp(2, Timestamp.valueOf(entity.getFecha()));
      statement.executeUpdate();

      ResultSet res = statement.getGeneratedKeys();
      if (res.next()) {
        retorno = new Pedido(entity);
        retorno.setId(res.getLong(1));
      }
    }
    return retorno;
  }

  public Pedido update(Long id, Pedido entity) throws Exception {
    Pedido retorno = null;
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = """
          UPDATE pedidos SET
          nombre_cliente = ?, fecha = ?
          WHERE id = ?
          """;
      var statement = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      statement.setString(1, entity.getNombreCliente());
      statement.setTimestamp(2, Timestamp.valueOf(entity.getFecha()));
      statement.setLong(3, id);
      int rows = statement.executeUpdate();
      if (rows > 0) {
        retorno = new Pedido(entity);
        retorno.setId(id);
      }
    }
    return retorno;
  }

  public void delete(Long id) throws Exception {
    try (Connection conn = AdministradorConexiones.getConnection()) {
      String sql = "DELETE FROM pedidos WHERE id = ?;";
      var stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
      stmt.setLong(1, id);
      stmt.executeUpdate();
    }
  }

  private Pedido crearPedido(ResultSet resultSet) throws Exception {
    long id = resultSet.getLong("id");
    String nombreCliente = resultSet.getString("nombre_cliente");
    LocalDateTime fecha = resultSet.getTimestamp("fecha").toLocalDateTime();

    return new Pedido(id, nombreCliente, fecha);
  }
}
