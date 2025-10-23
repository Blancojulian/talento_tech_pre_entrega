package com.demo_talento_tech.entity;

import com.demo_talento_tech.exception.PedidoVacioException;
import com.demo_talento_tech.exception.ProductoDuplicadoException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Pedido {

  private long id;
  private List<LineaPedido> lineasPedido;
  private String nombreCliente;
  private LocalDateTime fecha;


  public Pedido() {
    this.lineasPedido = new ArrayList<>();
    this.fecha = LocalDateTime.now();
    this.lineasPedido = new ArrayList<>();
  }

  public Pedido(long id, String nombreCliente, LocalDateTime fecha) {
    this.id = id;
    this.nombreCliente = nombreCliente;
    this.fecha = fecha;
    this.lineasPedido = new ArrayList<>();
  }

  public Pedido(long id, String nombreCliente, LocalDateTime fecha,
      List<LineaPedido> lineasPedido) {
    this.id = id;
    this.nombreCliente = nombreCliente;
    this.fecha = fecha;
    this.lineasPedido = lineasPedido != null ? lineasPedido : new ArrayList<>();
  }

  public Pedido(Pedido p) {
    this.id = p.id;
    this.fecha = p.fecha;
    this.lineasPedido = p.lineasPedido;
  }

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public List<LineaPedido> getLineasPedido() {
    return lineasPedido;
  }

  public void setLineasPedido(List<LineaPedido> lineasPedido) {
    if (lineasPedido != null) {
      this.lineasPedido = lineasPedido;
    }
  }

  public LocalDateTime getFecha() {
    return fecha;
  }

  public String getNombreCliente() {
    return this.nombreCliente;
  }

  public void setNombreCliente(String nombreCliente) throws Exception {
    String re = "^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ'\\s]{2,50}$";
    if (!nombreCliente.matches(re)) {
      throw new Exception("Nombre invalido");
    }
    this.nombreCliente = nombreCliente.trim();
  }


  public void agregarLineaPedido(LineaPedido lineaPedido) throws Exception {
    if (lineaPedido == null) {
      throw new Exception("Debe agregar una linea producto");
    }
    controlarSiExisteProductoEnElPedido(lineaPedido);
    lineaPedido.setIdPedido(this.id);
    this.lineasPedido.add(lineaPedido);
  }


  public void agregarLineasPedido(List<LineaPedido> lineasPedido) {
    if (lineasPedido != null) {
      if (this.lineasPedido == null) {
        this.lineasPedido = new ArrayList<>();
      }

      for (LineaPedido linea : lineasPedido) {
        controlarSiExisteProductoEnElPedido(linea);
        linea.setIdPedido(this.id);
      }
      this.lineasPedido.addAll(lineasPedido);
    }
  }

  // Función para eliminar una línea de pedido
  public boolean eliminarLineaPedido(long idProducto) {
    return lineasPedido.removeIf((lp) -> lp.getIdPedido() == idProducto);
  }

  // Función para eliminar una línea de pedido por ID de producto
  public boolean eliminarLineaPedidoPorIdProducto(long idProducto) {
    if (lineasPedido != null) {
      return lineasPedido.removeIf(linea -> linea.getIdProducto() == idProducto);
    }
    return false;
  }


  // Función para obtener la cantidad total de productos
  public double getCantidadTotalProductos() {
    if (lineasPedido == null || lineasPedido.isEmpty()) {
      return 0.0;
    }

    return lineasPedido.stream()
        .mapToDouble(LineaPedido::getCantidad)
        .sum();
  }

  public boolean isEmpty() {
    return lineasPedido == null || lineasPedido.isEmpty();
  }

  // Función para limpiar todas las líneas de pedido
  public void limpiarLineasPedido() {
    if (lineasPedido != null) {
      lineasPedido.clear();
    }
  }

  public void controlarPedidoVacio() {
    if (lineasPedido == null || lineasPedido.isEmpty()) {
      throw new PedidoVacioException();
    }
  }

  private void controlarSiExisteProductoEnElPedido(LineaPedido lineaPedido) {
    Optional<LineaPedido> resultado = lineasPedido.stream()
        .filter(p -> p.getNombreProducto().equals(lineaPedido.getNombreProducto()))
        .findFirst();
    if (resultado.isPresent()) {
      throw new ProductoDuplicadoException(lineaPedido.getNombreProducto());
    }
  }

  public double calcularTotal() {
    if (this.isEmpty()) {
      return 0d;
    }
    return lineasPedido.stream()
        .mapToDouble(LineaPedido::calcularSubtotal)
        .sum();
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("ID: ").append(id).append("\n");
    sb.append("Cliente: ").append(nombreCliente).append("\n");
    sb.append("Fecha: ").append(fecha).append("\n\n");
    sb.append("Total: ").append(this.calcularTotal()).append("\n\n");

    if (this.isEmpty()) {
      return sb.append("pedido vacio\n").toString();
    }
    sb.append(String.format("│ %-10s │ %-20s │ %-8s │ %-10s │ %-10s │%n",
        "ID Producto", "Nombre", "Precio", "Cantidad", "Subtotal"));
    sb.append("├────────────┼────────────────────┼──────────┼────────────┼────────────┤\n");

    for (LineaPedido linea : lineasPedido) {
      sb.append(linea);
    }
    return sb.toString();
  }

}
