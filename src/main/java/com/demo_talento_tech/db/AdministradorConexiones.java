package com.demo_talento_tech.db;

import java.sql.DriverManager;
import java.sql.Connection;

public class AdministradorConexiones {
  public static Connection getConnection() {
    String hosts = "localhost";  // 127.0.0.1
    String port = "3306";
    String password = "";
    String username = "root" ;
    String nombredb = "desafio2";

    // driver de conexion a la base de datos
    String driveClassName = "com.mysql.cj.jdbc.Driver";
    // aplicamos manejo de excepciones que se ve en el curso avanzado
    Connection connection;
    try {
      // com.mysql.cj.jdbc CONSTRUYE UNA CLASE A PARTIR DE UN OBJETO COMPILADO
      //Class.forName(driveClassName);
      //url de conexion
      //String url ="jdbc:mysql://"+hosts+":"+port+"/"+nombredb+"?serverTimeZone=UTC&useSSL=false";
      //url = "jdbc:sqlite:C:/sqlite/db/commerce_db.db";
      var url = "jdbc:sqlite:commerce_db.db";
      connection = DriverManager.getConnection(url);
    }
    catch(Exception e){
      System.out.println("Error: "+ e.getMessage());

      connection = null;
    }
    return connection;
  }
}
