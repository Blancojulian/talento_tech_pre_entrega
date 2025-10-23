package com.demo_talento_tech.exception;

public class ProductoDuplicadoException extends RuntimeException {

  public ProductoDuplicadoException(String nombreProducto) {
    super("El producto" + nombreProducto + " ya se encuenta ");
  }
}
