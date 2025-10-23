package com.demo_talento_tech;

import com.demo_talento_tech.db.migrations.Migrate;
import com.demo_talento_tech.repository.LineaPedidoRepository;
import com.demo_talento_tech.repository.PedidoRepository;
import com.demo_talento_tech.repository.ProductoRepository;
import com.demo_talento_tech.service.PedidoService;
import com.demo_talento_tech.service.ProductoService;
import com.demo_talento_tech.ui.Menu;
import com.demo_talento_tech.ui.MenuPedido;
import com.demo_talento_tech.ui.MenuProducto;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    Migrate.run();

    Scanner sc = new Scanner(System.in);

    LineaPedidoRepository lineaRepo = new LineaPedidoRepository();

    PedidoService pedidoService = new PedidoService(new PedidoRepository(lineaRepo),
        lineaRepo);
    ProductoService productoService = new ProductoService(new ProductoRepository(), sc);

    Menu menu = new Menu(
        new MenuPedido(pedidoService, productoService, sc),
        new MenuProducto(productoService, sc),
        sc);
    menu.run();
  }
}