package com.demo_talento_tech.ui;

import java.util.Scanner;

public class Menu {

  private final MenuPedido menuPedido;
  private final MenuProducto menuProducto;
  private final Scanner scanner;
  private String nombreCliente = "";

  public Menu(MenuPedido menuPedido, MenuProducto menuProducto, Scanner scanner) {
    this.menuPedido = menuPedido;
    this.menuProducto = menuProducto;
    this.scanner = scanner;
  }

  String opciones = """
      Usuario: %-20s
      -----Menu Principal-----
      1-Productos
      2-Pedidos
      3-Modificar nombre
      4-Salir
      """;

  public void run() {
    this.pedirNombreCliente();
    label:
    while (true) {

      try {
        printOpciones();
        System.out.print("ingrese opcion: ");

        int opcionUsuario = Integer.parseInt(scanner.nextLine());

        switch (opcionUsuario) {
          case 1 -> this.menuProducto.run();
          case 2 -> this.menuPedido.run();
          case 3 -> this.pedirNombreCliente();
          case 4 -> {
            printDespedida();
            break label;
          }
          default -> System.err.println("\nOpcion invalida");
        }
      } catch (Exception e) {
        System.err.println("\nOpcion invalida");
      }
    }
  }

  private void pedirNombreCliente() {
    String re = "^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ'\\s]{2,50}$";
    String nombreCliente;
    boolean esValido = false;
    System.out.println("Bienvenido");

    do {
      System.out.print("Ingrese su nombre y apellido: ");
      nombreCliente = scanner.nextLine();
      esValido = nombreCliente.matches(re);
      if (!esValido) {
        System.out.println("\nNombre invalido");
      }
    } while (!esValido);
    this.nombreCliente = nombreCliente;
  }

  private void printOpciones() {
    System.out.println(String.format(opciones, this.nombreCliente));
  }

  private void printDespedida() {
    System.out.println("Adios, gracias por usar nuestra app");
  }
}
