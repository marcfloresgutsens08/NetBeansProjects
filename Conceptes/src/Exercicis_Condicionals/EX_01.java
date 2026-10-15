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
public class EX_01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Insereix la teva edat: ");
        
        int Edat = lector.nextInt();
        
        final double MajroiaEdat = 18.0;
               
        if( Edat >= MajroiaEdat )
        {
            System.out.println("Ets major d'edat");
        }
        else 
        {
            System.out.println("Ets menor");        
        }
        
        
        
        
        
        
        
    }
    
}
