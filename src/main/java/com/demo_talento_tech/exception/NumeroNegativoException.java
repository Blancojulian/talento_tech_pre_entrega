package com.demo_talento_tech.exception;

public class NumeroNegativoException extends RuntimeException {

  public NumeroNegativoException() {
    super("No se puede ingresar un numero negativo");
  }
}
