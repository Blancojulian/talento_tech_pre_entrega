package com.demo_talento_tech.db.migrations;

import com.demo_talento_tech.db.AdministradorConexiones;
import java.sql.Connection;
import java.sql.Statement;

public class Migrate {

  public static void main(String[] args) {
    run();

  }

  public static void run() {
    try (Connection conn = AdministradorConexiones.getConnection(); Statement st = conn.createStatement()) {

      st.execute("PRAGMA foreign_keys = ON");

      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS tipos_producto (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL UNIQUE
              )
          """);

      st.executeUpdate("""
              INSERT INTO tipos_producto (nombre)
              SELECT 'comida'
              WHERE NOT EXISTS (SELECT 1 FROM tipos_producto WHERE nombre = 'comida');
          
              INSERT INTO tipos_producto (nombre)
              SELECT 'bebida'
              WHERE NOT EXISTS (SELECT 1 FROM tipos_producto WHERE nombre = 'bebida');
          """);

      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS productos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                precio REAL NOT NULL,
                stock INTEGER NOT NULL,
                tipo_producto INTEGER NOT NULL, -- 1 comida / 2 bebida
                fecha_vencimiento INTEGER,      -- epoch millis (solo comida)
                litros REAL,                      -- solo bebida
                FOREIGN KEY (tipo_producto) REFERENCES tipos_producto(id)
              )
          """);

      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS comidas (
                fecha_vencimiento INTEGER      -- epoch millis (solo comida)
              )
          """);
      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS bebidas (
                litros REAL                      -- solo bebida
              )
          """);

      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS pedidos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha DATETIME NOT NULL,
                nombre_cliente TEXT NOT NULL
              )
          """);

      st.executeUpdate("""
              CREATE TABLE IF NOT EXISTS lineas_pedido (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                id_pedido INTEGER NOT NULL,
                id_producto INTEGER NOT NULL,
                precio REAL NOT NULL,
                cantidad REAL NOT NULL,
                FOREIGN KEY (id_pedido) REFERENCES pedido(id) ON DELETE CASCADE,
                FOREIGN KEY (id_producto) REFERENCES producto(id)
              )
          """);
      System.out.println("Migracion exitosa");
    } catch (Exception e) {
      System.out.println("Fallo al realizar las migraciones: " + e.getMessage());
    }
  }
}
