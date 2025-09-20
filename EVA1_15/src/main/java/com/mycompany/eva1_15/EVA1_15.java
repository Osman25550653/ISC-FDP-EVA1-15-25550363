/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_15;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_15 {

    public static void main(String[] args) {
         Scanner captu = new Scanner(System.in);
         double venta, montoPagar;
         System.out.println("El monto de la venta:");
         venta = captu.nextDouble();
         if(venta > 1000);{
             montoPagar = venta * 0.85;
         System.out.print("El monto a pagar es:");
         System.out.println(montoPagar);}
         
      
    }
}
