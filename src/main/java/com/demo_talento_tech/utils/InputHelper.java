package com.demo_talento_tech.utils;

import com.demo_talento_tech.exception.NumeroNegativoException;
import com.demo_talento_tech.exception.TipoProductoInvalidoException;
import java.text.ParseException;
import java.util.Scanner;

public class InputHelper {

  public static void ejecutarConManejo(RunnableConExcepcion accion) {
    while (true) {
      try {
        accion.run();
        break;
      } catch (TipoProductoInvalidoException | NumeroNegativoException e) {
        System.out.println(e.getMessage());
      } catch (NumberFormatException e) {
        System.out.println("Formato numérico inválido.");
      } catch (ParseException e) {
        System.out.println("Formato de fecha inválido.");
      } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
      }
    }
  }

  public static boolean confimar(Scanner sc, String msg) {
    while (true) {
      System.out.print(msg + " (S/N): ");
      String respuesta = sc.nextLine().trim().toLowerCase();

      if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")
          || respuesta.equals("y") || respuesta.equals("yes")) {
        return true;
      } else if (respuesta.equals("n") || respuesta.equals("no")) {
        return false;
      } else {
        System.out.println("Por favor, ingrese 'S' para Sí o 'N' para No.");
      }
    }
  }
}
