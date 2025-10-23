package com.demo_talento_tech.entity;

import com.demo_talento_tech.exception.NumeroNegativoException;
import com.demo_talento_tech.exception.TipoProductoInvalidoException;

public class Producto {

  public static final int TIPO_PRODUCTO_COMIDA = 1;
  public static final int TIPO_PRODUCTO_BEBIDA = 2;
  private long id;
  private String nombre;
  private double precio;
  private int stock;
  private int tipoProducto;

  public Producto(long id, String nombre, double precio, int stock, int tipoProducto) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
    this.tipoProducto = tipoProducto;
  }

  public Producto(String nombre, double precio, int stock, int tipoProducto) {
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
    this.tipoProducto = tipoProducto;
  }

  public Producto(Producto p) {
    this.id = p.id;
    this.nombre = p.nombre;
    this.precio = p.precio;
    this.stock = p.stock;
    this.tipoProducto = p.tipoProducto;
  }

  public Producto() {
  }

  public long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public int getStock() {
    return stock;
  }

  public int getTipoProducto() {
    return tipoProducto;
  }

  public void setId(long id) {
    this.id = id;
  }

  public void setNombre(String nombre) {
    if (nombre == null || nombre.trim().isEmpty()) {
      throw new RuntimeException("Debe ingresar un nombre");
    }
    this.nombre = nombre;
  }

  public void setPrecio(double precio) throws NumeroNegativoException {
    if (precio < 0) {
      throw new NumeroNegativoException();
    }
    this.precio = precio;
  }

  public void setStock(int stock) throws NumeroNegativoException {
    if (stock < 0) {
      throw new NumeroNegativoException();
    }
    this.stock = stock;
  }

  public void setTipoProducto(int tipoProducto) throws TipoProductoInvalidoException {
    if (tipoProducto != TIPO_PRODUCTO_COMIDA && tipoProducto != TIPO_PRODUCTO_BEBIDA) {
      throw new TipoProductoInvalidoException();
    }
    this.tipoProducto = tipoProducto;
  }

  public LineaPedido toLineaPedido() {
    return new LineaPedido(this.id, this.nombre, this.precio, 1);
  }

  @Override
  public String toString() {
    return String.format(
        "%-5d | %-20s | %10.2f | %6d | %-10s",
        id,
        nombre,
        precio,
        stock,
        tipoProducto == TIPO_PRODUCTO_COMIDA ? "Comida" : "Bebida"
    );
  }
}
