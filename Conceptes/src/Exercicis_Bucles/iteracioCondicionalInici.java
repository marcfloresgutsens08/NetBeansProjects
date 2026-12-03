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
public class IteracioCondicionalInici {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         int edatOK = 18;
         int edatIntroduida; 
         
         Scanner Lector = new Scanner(System.in);
         
         do{
             //executem 1r aquesta part del codi
             System.out.println("Digues la teva edat: ");
             edatIntroduida = Lector.nextInt();
             
         }while(edatIntroduida < edatOK);
        
        
        
        
        
        
        
        
    }
    
}
