package com.demo_talento_tech.entity;

import java.util.Date;

public class Comida extends Producto {

  private Date fechaVencimiento;

  public Comida(long id, String nombre, double precio, int stock, int tipoProducto,
      Date fechaVencimiento) {
    super(id, nombre, precio, stock, tipoProducto);
    this.fechaVencimiento = fechaVencimiento;
  }

  public Comida(String nombre, double precio, int stock, int tipoProducto, Date fechaVencimiento) {
    super(nombre, precio, stock, tipoProducto);
    this.fechaVencimiento = fechaVencimiento;
  }

  public Comida(Comida p) {
    super(p);
    this.fechaVencimiento = p.fechaVencimiento;
  }

  public Date getFechaVencimiento() {
    return this.fechaVencimiento;
  }

  public void setFechaVencimiento(Date fecha) {
    this.fechaVencimiento = fecha;
  }
}
