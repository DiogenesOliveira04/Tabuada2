/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tabuada;
import java.util.Scanner;

/**
 *
 * @author Plugify
 */
public class Tabuada {

    public static void main(String[] args) {
       
  
        Scanner scanner = new Scanner(System.in);
        
        // Solicitamos ao usuário que informe um número
        System.out.print("Informe um número para ver sua tabuada: ");
        int numero = scanner.nextInt();
        
        System.out.println("\nTabuada do " + numero + ":");
        
        // Percorremos os multiplicadores de 1 a 10
        for (int i = 1; i <= 10; i++) {
            // Calculamos e exibimos cada linha da tabuada
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
        
        scanner.close();
    }
}
    

