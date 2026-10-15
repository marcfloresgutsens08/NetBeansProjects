/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Moodle;

import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class Exercici_02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Introdueix numero d'entrades: ");
        int numEntrades = lector.nextInt();
        
        final double preu = 20;
        double descompte;
        
        if(numEntrades == 1)
            {
                descompte = preu;
            }
        else
            {
                if(numEntrades == 2)
                    {
                        descompte = preu + (preu * 0.9);
                    }
                else 
                    {
                        descompte = preu * 0.95 *numEntrades;
                    } 
            }
        
        System.out.println("Has comprat " + numEntrades + " entrades"  );
        System.out.println("Preu base = " + preu * numEntrades);
        System.out.println("Preu total =" + descompte * 1.21 );
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
