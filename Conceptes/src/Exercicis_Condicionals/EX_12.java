/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Condicionals;

import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class EX_12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Introdueix el color del semafor: ");
        
        String color = lector.nextLine();
                
        
        switch(color){
            case "verd":
                System.out.println("Pots pasar");
                break;
            case "groc":
                System.out.println("Pasa amb precaució");
                break;
            case "vermell":
                System.out.println("No passis");
                break;
            default: 
                System.out.println("Error, introdueix verd, groc o vermell.");
            
        }
        
        
        
        
        
        
        
        
    }
    
}
