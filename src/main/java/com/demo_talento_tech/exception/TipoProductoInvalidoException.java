package com.demo_talento_tech.exception;

public class TipoProductoInvalidoException extends RuntimeException {

  public TipoProductoInvalidoException() {
    super("Tipo de producto invalido");
  }
}
