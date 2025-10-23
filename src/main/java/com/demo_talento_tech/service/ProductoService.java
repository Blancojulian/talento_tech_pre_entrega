package com.demo_talento_tech.service;

import com.demo_talento_tech.entity.Bebida;
import com.demo_talento_tech.entity.Comida;
import com.demo_talento_tech.entity.LineaPedido;
import com.demo_talento_tech.entity.Producto;
import com.demo_talento_tech.exception.StockInsuficienteException;
import com.demo_talento_tech.repository.ProductoRepository;
import java.util.List;
import java.util.Scanner;

public class ProductoService {

  private final ProductoRepository productoRepository;

  public ProductoService(ProductoRepository productoRepository, Scanner scanner) {
    this.productoRepository = productoRepository;
  }

  public Producto get(long id) throws Exception {
    return this.productoRepository.get(id);
  }

  public Producto getByName(String nombre) throws Exception {
    return this.productoRepository.getByName(nombre);
  }

  public List<Producto> getAll() throws Exception {
    return this.productoRepository.getAll();
  }

  public List<Producto> getAllByName(String nombre) throws Exception {
    return this.productoRepository.getAllByName(nombre);
  }

  //esta ambiguo, probar quecreen comida y bebida, sino quitar sobrecarga
  public Producto create(Producto entity) throws Exception {
    Producto retorno = this.productoRepository.create(entity);
    if (entity instanceof Comida comida) {
      return this.productoRepository.create(retorno.getId(), comida);
    } else if (entity instanceof Bebida bebida) {
      return this.productoRepository.create(retorno.getId(), bebida);
    }

    return retorno;
  }

  public Producto update(long id, Producto entity) throws Exception {
    return this.productoRepository.update(id, entity);
  }

  public void delete(long id) throws Exception {
    this.productoRepository.delete(id);
  }

  public void controlarStock(Producto producto, LineaPedido lineaPedido) throws Exception {
    if (producto.getStock() <= 0 || producto.getStock() < lineaPedido.getCantidad()) {
      throw new StockInsuficienteException(producto.getNombre());
    }
  }


}
