/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_16_numero_mayor;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class EVA1_16_NUMERO_MAYOR {

    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
        double N1;
        double N2;
           System.out.println("Introduse tu primer numero: ");
        N1 = input.nextDouble();
           System.out.println("Introduse tu segundo numero: ");
        N2 = input.nextDouble();
        
        
        
        
         if(N1 > N2){
            
            System.out.println("EL NUMERO MAYOR ES EL PRIMER NUMERO");
        }else{
            System.out.println("EL NUMERO MAYOR ES EL SEGUNDO NUMERO");
            }
    }
}
