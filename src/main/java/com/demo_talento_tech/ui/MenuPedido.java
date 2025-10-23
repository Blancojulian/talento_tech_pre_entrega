package com.demo_talento_tech.ui;

import com.demo_talento_tech.entity.LineaPedido;
import com.demo_talento_tech.entity.Pedido;
import com.demo_talento_tech.entity.Producto;
import com.demo_talento_tech.exception.PedidoVacioException;
import com.demo_talento_tech.exception.StockInsuficienteException;
import com.demo_talento_tech.service.PedidoService;
import com.demo_talento_tech.service.ProductoService;
import com.demo_talento_tech.utils.InputHelper;
import com.demo_talento_tech.utils.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuPedido {

  private final Scanner sc;
  private final PedidoService pedidoService;
  private final ProductoService productoService;

  public MenuPedido(PedidoService pedidoService, ProductoService productoService, Scanner scanner) {
    this.pedidoService = pedidoService;
    this.productoService = productoService;
    this.sc = scanner;
  }

  public void run() {
    label:
    while (true) {

      try {
        System.out.println("""
            -----Menu Pedido-----
            1-Crear pedido
            2-Listar pedido
            3-Buscar y actualizar pedido
            4-Eliminar pedido
            5-Volver
            """);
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
    var pair = crearPedidoDesdeConsola();
    System.out.println("despues crearPedidoDesdeConsola");
    System.out.println(pair);
    try {
      this.pedidoService.create(pair.a);
      pair.b.forEach((p) -> {
        try {
          productoService.update(p.getId(), p);
        } catch (Exception e) {
          System.out.println("Error: " + e.getMessage());
        }
      });
    } catch (Exception e) {
      System.out.println(e.getMessage());
      System.out.println("Fallo al crear el pedido");
    }
  }

  private void show() {

    try {
      System.out.println("""
          ==============================================
                        Listado Productos
          ==============================================
          """);
      List<Pedido> pedidos = pedidoService.getAll();
      if (pedidos.isEmpty()) {
        System.out.println("No hay pedidos\n");
      } else {
        pedidos.forEach(System.out::println);
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      System.out.println("Fallo al traer los pedidos");
    }
  }

  private void searchAndUpdate() {

    try {
      System.out.println("""
          ==============================================
                        Busqueda Pedido
          ==============================================
          """);
      System.out.println("Ingrese nombre del producto");
      String nombre = sc.nextLine();
      Producto p = productoService.getByName(nombre.trim());
      if (p == null) {
        System.out.println("No existe el producto buscado");
        return;
      }
      p = productoService.update(p.getId(), p);
      if (p == null) {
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
                        Eliminar Pedido
          ==============================================
          """);
      System.out.print("Ingrese Id del pedido: ");
      long idPedido = this.sc.nextLong();
      if (sc.hasNextLine()) {
        sc.nextLine();
      }
      Pedido p = pedidoService.get(idPedido);
      if (p == null) {
        System.out.println("No existe el pedido buscado");
        return;
      }
      boolean res = InputHelper.confimar(sc, "¿Desea eliminar el producto?");
      if (!res) {
        return;
      }
      pedidoService.delete(p.getId());
      System.out.println("Pedido eliminado");
    } catch (Exception e) {
      System.out.println("Fallo al eliminar los productos");
    }
  }

  private Pair<Pedido, List<Producto>> crearPedidoDesdeConsola() {

    System.out.println("""
        ==============================================
                      Ingreso Pedido
        ==============================================
        """);
    var pedido = new Pedido();
    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese nombre del cliente: ");
      pedido.setNombreCliente(sc.nextLine().trim());
    });

    var productosModificados = agregarLineasDesdeConsola(pedido);

    return new Pair<>(pedido, productosModificados);

  }

  private List<Producto> agregarLineasDesdeConsola(Pedido pedido) {
    List<LineaPedido> lineasOriginales = new ArrayList<>(pedido.getLineasPedido());
    List<Producto> productosModificados = new ArrayList<>();
    pedido.limpiarLineasPedido();

    while (true) {
      System.out.println(pedido);

      System.out.println("""
          -----Menu Ingreso Pedido-----
          1-Listar productos
          2-Buscar productos
          3-Agregar producto
          4-Eliminar producto
          5-Confimar pedido
          6-Volver
          """);
      System.out.print("Ingrese una opcion: ");

      int opcionUsuario = sc.nextInt();
      if (sc.hasNextLine()) {
        sc.nextLine();
      }

      try {
        switch (opcionUsuario) {
          case 1 -> showProductos();
          case 2 -> searchProductos();
          case 3 -> {
            var p = addProducto(pedido);
            if (p != null) {
              productosModificados.add(p);
            }
          }
          case 4 -> {
            long id = eliminarProductoDelPedido(pedido);
            productosModificados.removeIf((p) -> p.getId() == id);
          }
          case 5 -> {// se confirma la operacion
            pedido.controlarPedidoVacio();
            return productosModificados;
          }
          case 6 -> {//se cancela la operacion
            pedido.setLineasPedido(lineasOriginales);
            return List.of();
          }
          default -> System.err.println("\nOpcion invalida");
        }
      } catch (PedidoVacioException | StockInsuficienteException ex) {
        System.out.println(ex.getMessage());

      } catch (Exception ex) {
        System.out.println("Fallo al agregar el producto");
      }
    }
  }

  private void showProductos() {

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
        System.out.println("No hay productos");
      } else {
        productos.forEach(System.out::println);
      }
    } catch (Exception e) {
      System.out.println("Fallo al traer los productos");
    }
  }

  private void searchProductos() {
    try {
      System.out.println("""
          ==============================================
                        Busqueda Productos
          ==============================================
          """);
      System.out.println("Ingrese nombre del producto");
      String nombre = sc.nextLine();
      List<Producto> productos = productoService.getAllByName(nombre.trim());
      if (productos.isEmpty()) {
        System.out.println("No hay productos");
      } else {
        productos.forEach(System.out::println);
      }
    } catch (Exception e) {
      System.out.println("Fallo al traer los productos");
    }
  }

  private Producto addProducto(Pedido pedido) throws Exception {
    final long[] id = new long[1];
    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese Id del producto: ");
      id[0] = Long.parseLong(sc.nextLine());
    });
    Producto producto = productoService.get(id[0]);
    if (producto == null) {
      System.out.println("No existe el producto buscado");
      return null;
    }
    LineaPedido lineaPedido = producto.toLineaPedido();
    InputHelper.ejecutarConManejo(() -> {
      System.out.print("Ingrese cantidad: ");
      int cantidad = Integer.parseInt(sc.nextLine());
      lineaPedido.setCantidad(cantidad);
    });
    productoService.controlarStock(producto, lineaPedido);
    pedido.agregarLineaPedido(lineaPedido);
    producto.setStock(producto.getStock() - lineaPedido.getCantidad());
    return producto;
  }

  private long eliminarProductoDelPedido(Pedido pedido) throws Exception {
    final long[] id = new long[1];
    InputHelper.ejecutarConManejo(() -> {
      System.out.println("Ingrese Id del producto");
      id[0] = sc.nextLong();
    });
    pedido.eliminarLineaPedido(id[0]);
    return id[0];
  }
}
