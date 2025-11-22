package com.example;

import java.util.Scanner;

public class Natalidad {
    public static void Natalidad() {
        System.out.println("Natalidad");
        
         Scanner sc = new Scanner(System.in);
      int[] nacimientosHombre = new int[6];
      int[] nacimientosMujeres = new int[6];
      int totalMujeres = 0;
      int totalHombres = 0;
      double promedioM;
      double promedioH;

      /* ejercicio # 1 */

      // --- INGRESO DE DATOS PARA MUJERES ---
      System.out.println("REGISTRO DE NACIMIENTOS (Últimos 6 meses) mujeres");
      for (int i = 0; i < nacimientosMujeres.length; i++) {
         System.out.print("Ingrese la cantidad de nacimientos del mes" + (i + 1) + ": ");
         nacimientosMujeres[i] = sc.nextInt();
         totalMujeres += nacimientosMujeres[i];
      }
      /* System.out.println("total mujeres en el mes: " + totalMujeres); */


      // --- INGRESO DE DATOS PARA HOMBRES ---
      System.out.println("\nREGISTRO DE NACIMIENTOS (Últimos 6 meses) Hombres");
      for (int x = 0; x < nacimientosHombre.length; x++) {
         System.out.print("Ingrese la cantidad de nacimientos del mes " + (x + 1) + ": ");
         nacimientosHombre[x] = sc.nextInt();
         totalHombres += nacimientosHombre[x];
      }
      /* System.out.println("total hombres en el mes: " + totalHombres); */

      /* ejercicio #2 */
      while (true) {
         if (totalMujeres == totalHombres) {
            System.out.println("nacieron la misma cantidad");

         } else if (totalHombres > totalMujeres) {
            System.out.println("nacieron mas hombres");
         } else {
            System.out.println("nacieron mas mujeres");

         }
         ;

         break;

      }

      /* ejercicio # 3 */

      System.out.print("\nIngrese un mes entre enero y junio: ");
      sc.nextLine();
      String mes = sc.nextLine().toLowerCase();
      String[] meses = { "enero", "febrero", "marzo", "abril", "mayo", "junio" };

      switch (mes) {

         case "enero":
            System.out.println("Nacimientos en enero: " + "Hombres " + nacimientosHombre[0] + " Mujeres " + nacimientosMujeres[0]);

            break;

         case "febrero":
            System.out.println("Nacimientos en febrero: " + "Hombres " + nacimientosHombre[1] + " mujeres " + nacimientosMujeres[1]);

            break;

         case "marzo":
            System.out.println("Nacimientos en marzo: " + "Hombres " + nacimientosHombre[2] + " mujeres " + nacimientosMujeres[2]);

            break;

         case "abril":
            System.out.println("Nacimientos en abril: " + "Hombres " + nacimientosHombre[3] + " Mujeres:" + nacimientosMujeres[3]);

            break;

         case "mayo":
            System.out.println("Nacimientos en mayo: " + "Hombres " + nacimientosHombre[4] + " Mujeres:" + nacimientosMujeres[4]);

            break;

         case "junio":
            System.out.println("Nacimientos en junio: " + "Hombres " + nacimientosHombre[5] + " Mujeres:" + nacimientosMujeres[5]);

            break;

         default:
            System.out.println("Mes no válido");
            break;
      }

      // Calcular promedio # 4

      promedioM = totalMujeres / 6.0;
      promedioH = totalHombres / 6.0;

      // --- REPORTE ---
      //ejercicio #5

      System.out.println("\n----- REPORTE DE NACIMIENTOS -----");

      System.out.println("\nDatos ingresados:");
      System.out.println("Total de Hombres : " + totalHombres);
      System.out.println("Total de Mujeres : " + totalMujeres);

      System.out.println("Promedio semestral NACIMIENTOS HOMBRES: " + String.format("%.2f", promedioH));
      System.out.println("Promedio semestral NACIMIENTOS MUJERES: " + String.format("%.2f", promedioM));

   }
}
      


