package com.demo_talento_tech.exception;

public class PedidoVacioException extends RuntimeException {

  public PedidoVacioException() {
    super("El pedido estavacio");
  }
}
