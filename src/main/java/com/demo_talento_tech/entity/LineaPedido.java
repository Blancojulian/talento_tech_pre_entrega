package com.demo_talento_tech.entity;

import com.demo_talento_tech.exception.NumeroNegativoException;

public class LineaPedido {

  private long id;
  private long idPedido;
  private long idProducto;
  private String nombreProducto;
  private double precio;
  private int cantidad;


  public LineaPedido(long id, long idPedido, long idProducto, String nombreProducto, double precio,
      int cantidad) {
    this.id = id;
    this.idPedido = idPedido;
    this.idProducto = idProducto;
    this.nombreProducto = nombreProducto;
    this.precio = precio;
    this.cantidad = cantidad;
  }

  public LineaPedido(long idPedido, long idProducto, String nombreProducto, double precio,
      int cantidad) {
    this.idPedido = idPedido;
    this.idProducto = idProducto;
    this.nombreProducto = nombreProducto;
    this.precio = precio;
    this.cantidad = cantidad;
  }

  public LineaPedido(long idProducto, String nombreProducto, double precio,
      int cantidad) {
    this.idProducto = idProducto;
    this.nombreProducto = nombreProducto;
    this.precio = precio;
    this.cantidad = cantidad;
  }

  public long getId() {
    return id;
  }

  public long getIdPedido() {
    return idPedido;
  }

  public long getIdProducto() {
    return idProducto;
  }

  public String getNombreProducto() {
    return nombreProducto;
  }

  public double getPrecio() {
    return precio;
  }

  public int getCantidad() {
    return cantidad;
  }

  public void setId(long id) {
    this.id = id;
  }

  public void setIdPedido(long idPedido) {
    this.idPedido = idPedido;
  }

  public void setIdProducto(long idProducto) {
    this.idProducto = idProducto;
  }

  public void setNombreProducto(String nombreProducto) {
    this.nombreProducto = nombreProducto;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public void setCantidad(int cantidad) {
    if (cantidad < 0) {
      throw new NumeroNegativoException();
    }
    this.cantidad = cantidad;
  }

  public double calcularSubtotal() {
    return this.cantidad * this.precio;
  }

  @Override
  public String toString() {
    return String.format("│ %-10d │ %-20s │ %-8.2f │ %-10d │ %-10.2f │%n",
        this.idProducto,
        this.nombreProducto,
        this.precio,
        this.cantidad,
        this.calcularSubtotal());

  }
}
