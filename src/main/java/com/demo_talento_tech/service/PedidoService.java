package com.demo_talento_tech.service;

import com.demo_talento_tech.entity.Bebida;
import com.demo_talento_tech.entity.Comida;
import com.demo_talento_tech.entity.Pedido;
import com.demo_talento_tech.entity.Producto;
import com.demo_talento_tech.repository.LineaPedidoRepository;
import com.demo_talento_tech.repository.PedidoRepository;
import java.util.List;
import java.util.Scanner;

public class PedidoService {

  private PedidoRepository pedidoRepository;
  private LineaPedidoRepository lineaPedidoRepository;

  public PedidoService(PedidoRepository pedidoRepository,
      LineaPedidoRepository lineaPedidoRepository) {
    this.pedidoRepository = pedidoRepository;
    this.lineaPedidoRepository = lineaPedidoRepository;
  }

  public Pedido get(long id) throws Exception {
    var lineas = this.lineaPedidoRepository.getLineasPedido(id);
    var pedido = this.pedidoRepository.get(id);
    pedido.setLineasPedido(lineas);
    return pedido;
  }


  public List<Pedido> getAll() throws Exception {
    return this.pedidoRepository.getAll();
  }

  public Pedido create(Pedido entity) throws Exception {
    entity.controlarPedidoVacio();
    var pedido = this.pedidoRepository.create(entity);
    boolean exito = this.lineaPedidoRepository.createLineasPedido(pedido.getId(),
        entity.getLineasPedido());
    if (exito) {//por ahora dejar asi
      pedido.setLineasPedido(entity.getLineasPedido());
    }
    return pedido;
  }

  public Pedido update(long id, Pedido entity) throws Exception {
    var pedido = this.pedidoRepository.update(id, entity);
    this.lineaPedidoRepository.deleteLineasPedido(id);
    boolean exito = this.lineaPedidoRepository.createLineasPedido(pedido.getId(),
        entity.getLineasPedido());
    if (exito) {//por ahora dejar asi
      pedido.setLineasPedido(entity.getLineasPedido());
    }
    return pedido;
  }

  public void delete(long idPedido) throws Exception {
    this.lineaPedidoRepository.deleteLineasPedido(idPedido);
    this.pedidoRepository.delete(idPedido);
  }
}
