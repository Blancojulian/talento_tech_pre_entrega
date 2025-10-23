package com.demo_talento_tech.entity;

import java.util.Date;

public class Bebida extends Producto {

  private double litros;

  public Bebida(long id, String nombre, double precio, int stock, int tipoProducto, double litros) {
    super(id, nombre, precio, stock, tipoProducto);
    this.litros = litros;
  }

  public Bebida(String nombre, double precio, int stock, int tipoProducto, double litros) {
    super(nombre, precio, stock, tipoProducto);
    this.litros = litros;
  }

  public Bebida(Bebida p) {
    super(p);
    this.litros = p.litros;
  }

  public double getLitros() {
    return litros;
  }

  public void setLitros(double litros) {
    this.litros = litros;
  }
}
