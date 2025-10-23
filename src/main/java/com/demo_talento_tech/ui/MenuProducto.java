package com.demo_talento_tech.ui;

import com.demo_talento_tech.entity.Bebida;
import com.demo_talento_tech.entity.Comida;
import com.demo_talento_tech.entity.Producto;
import com.demo_talento_tech.service.PedidoService;
import com.demo_talento_tech.service.ProductoService;
import com.demo_talento_tech.utils.InputHelper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MenuProducto {

  private final ProductoService productoService;
  private final Scanner sc;

  public MenuProducto(ProductoService productoService, Scanner scanner) {
    this.productoService = productoService;
    this.sc = scanner;
  }

  String opciones = """
      -----Menu Productos-----
      1-Agregar producto
      2-Listar productos
      3-Buscar y actualizar producto
      4-Eliminar producto
      5-Volver
      """;

  public void run() {
    label:
    while (true) {

      try {
        System.out.println(opciones);
        System.out.print("ingrese opcion: ");

        int opcionUsuario = Integer.parseInt(sc.nextLine());

        switch (opcionUsuario) {
          case 1 -> create();
          case 2 -> show();
          case 3 -> searchAndUpdate();
          case 4 -> delete();
          case 5 -> {
            break label;
          }
          default -> System.err.println("\nOpcion invalida");
        }
      } catch (Exception e) {
        System.err.println("\nOpcion invalida");
      }
    }
  }

  private void create() {
    Producto p = crearProductoDesdeConsola();
    try {
      this.productoService.create(p);
    } catch (Exception e) {
      System.out.println("Fallo al crear el producto");
    }
  }

  private void show() {

    try {
      System.out.println("""
          ==============================================
                        Listado Productos
          ==============================================
          """);
      String titulos = String.format(
          "%-5s | %-20s | %10s | %6s | %-10s",
          "Id", "Nombre", "Precio", "Stock", "Tipo"
      );
      String separador = "------+----------------------+------------+--------+------------";
      System.out.println(titulos);
      System.out.println(separador);
      List<Producto> productos = productoService.getAll();
      if (productos.isEmpty()) {
        System.out.println("No hay productos\n");
      } else {
        productos.forEach(System.out::println);
      }
    } catch (Exception e) {
      System.out.println("Fallo al traer los productos");
    }
  }

  private void searchAndUpdate() {

    try {
      System.out.println("""
          ==============================================
                        Busqueda Producto
          ==============================================
          """);
      System.out.print("Ingrese nombre del producto: ");
      String nombre = sc.nextLine();
      Producto p = productoService.getByName(nombre.trim());
      System.out.println(p);
      if (p == null) {
        System.out.println("No existe el producto buscado");
        return;
      }

      p = menuUpdateProducto(p);

      if (p != null) {
        p = productoService.update(p.getId(), p);
        System.out.println("Producto actulizado");
        System.out.println(p);
      }

    } catch (Exception e) {
      System.out.println("Fallo al traer los productos");
    }
  }

  private void delete() {

    try {
      System.out.println("""
          ==============================================
                        Eliminar Producto
          ==============================================
          """);
      System.out.println("Ingrese nombre del producto");
      String nombre = sc.nextLine().trim();
      Producto p = productoService.getByName(nombre);
      if (p == null) {
        System.out.println("No existe el producto buscado");
        return;
      }
      System.out.println(p);
      boolean res = InputHelper.confimar(sc, "¿Desea eliminar el producto?");
      if (!res) {
        return;
      }
      productoService.delete(p.getId());
      System.out.println("Producto eliminado");
    } catch (Exception e) {
      System.out.println("Fallo al traer los productos");
    }
  }

  private Producto menuUpdateProducto(Producto producto) {
    Producto auxProducto = new Producto(producto);

    while (true) {

      System.out.println("""
          -----Modificar Producto-----
          1-Cambiar nombre
          2-Cambiar precio
          3-Cambiar stock
          4-Cambiar tipo de producto
          5-Confimar
          6-Cancelar
          """);
      System.out.print("ingrese opcion: ");

      int opcionUsuario = sc.nextInt();
      if (sc.hasNextLine()) {
        sc.nextLine();
      }

      switch (opcionUsuario) {
        case 1 -> {
          InputHelper.ejecutarConManejo(() -> {
            System.out.print("Ingrese nombre del producto: ");
            auxProducto.setNombre(sc.nextLine().trim());
          });
        }
        case 2 -> {
          InputHelper.ejecutarConManejo(() -> {
            System.out.print("Ingrese precio: ");
            auxProducto.setPrecio(Double.parseDouble(sc.nextLine()));
          });
        }
        case 3 -> {
          InputHelper.ejecutarConManejo(() -> {
            System.out.print("Ingrese stock: ");
            auxProducto.setStock(Integer.parseInt(sc.nextLine()));
          });
        }
        case 4 -> {
          InputHelper.ejecutarConManejo(() -> {
            System.out.print("Ingrese tipo de producto (1=Comida, 2=Bebida): ");
            auxProducto.setTipoProducto(Integer.parseInt(sc.nextLine()));
          });
        }
        case 5 -> {
          return auxProducto;
        }
        case 6 -> {
          return null;
        }
        default -> System.err.println("\nOpcion invalida");
      }
    }
  }

  private Producto crearProductoDesdeConsola() {

    System.out.println("""
        ==============================================
                      Ingreso Producto
        ==============================================
        """);
    var producto = new Producto();
    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese nombre del producto: ");
      producto.setNombre(sc.nextLine().trim());
    });

    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese precio: ");
      producto.setPrecio(Double.parseDouble(sc.nextLine()));
    });

    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese stock: ");
      producto.setStock(Integer.parseInt(sc.nextLine()));
    });

    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese tipo de producto (1=Comida, 2=Bebida): ");
      producto.setTipoProducto(Integer.parseInt(sc.nextLine()));
    });

    if (producto.getTipoProducto() == Producto.TIPO_PRODUCTO_COMIDA) {

      final Date[] fecha = new Date[1];
      InputHelper.ejecutarConManejo(() -> {
        System.out.print("Ingrese fecha de vencimiento (dd/MM/yyyy): ");
        String fechaStr = sc.nextLine();
        fecha[0] = new SimpleDateFormat("dd/MM/yyyy").parse(fechaStr);
      });

      return new Comida(producto.getNombre(), producto.getPrecio(), producto.getStock(),
          producto.getTipoProducto(), fecha[0]);

    } else { //BEBIDA
      System.out.print("Ingrese cantidad en litros: ");
      double litros = Double.parseDouble(sc.nextLine());

      return new Bebida(producto.getNombre(), producto.getPrecio(), producto.getStock(),
          producto.getTipoProducto(), litros);
    }


  }
}
