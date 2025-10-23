package com.demo_talento_tech.exception;

public class StockInsuficienteException extends RuntimeException {

  public StockInsuficienteException(String producto) {
    super("Stock del producto " + producto + " insuficiente");
  }
}
