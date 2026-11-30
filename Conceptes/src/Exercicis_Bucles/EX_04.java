/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Bucles;

import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class EX_04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int numeroFinal, contador = 1;
        
        Scanner lector = new Scanner(System.in);
        System.out.println("Introdueix un nomnre natural > 0: ");
        numeroFinal = lector.nextInt();
        
        System.out.println("Contant...");
        
        for(contador = 1; contador <= numeroFinal; contador++){
            System.out.println(contador);
        }
        
        
        
        
        
        
        
        
        
    }
    
}
