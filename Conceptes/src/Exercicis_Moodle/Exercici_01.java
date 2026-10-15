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
public class Exercici_01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner lector = new Scanner(System.in);
         
         System.out.println("0-Ibuprofeno");
         System.out.println("1-Xarelto");
         System.out.println("2-Amoxicilina");
         System.out.println("3-Fluoxetina");
         System.out.println("");
        
         System.out.println("Insereix num de medicament: ");
         int medicament = lector.nextInt();
         
         String tipusMed = "";
         
         System.out.println("Insereix Pes (Kg)");
         int pes = lector.nextInt();
         
         int miliGrams = 0;
         
        switch(medicament){
            
            case 0: 
                tipusMed = " de Paracetamol";
                if(pes < 70)
                    {
                        miliGrams = 500;
                    }
                else
                    {
                        miliGrams = 1000;
                    }
                break;
                
            case 1: 
                tipusMed = " de Xarelto";
                if(pes < 60)
                    {
                        miliGrams = 10;
                    }
                else
                    {
                        if(pes >= 60 && pes <= 80)
                            {
                                miliGrams = 15;
                            }
                        else
                            {
                                miliGrams = 20;
                            }     
                    }
                break;
                
            case 2:
                tipusMed = " d'Amoxicilina";
                if(pes < 65)
                    {
                        miliGrams = 500;
                    }
                else
                    {
                        miliGrams = 1000;
                    }
                break;
            
            case 3:    
                tipusMed = " de Fluoxetina";
                if(pes < 80)
                    {
                        miliGrams = 20;
                    }
                else
                    {
                        miliGrams = 40;       
                    }
                break;
                
            default:    
                System.out.println("No has introduit un medicament valid.");
                break;
        }
        
        
        System.out.println("Has de prendre una pastilla" + tipusMed + " de " + miliGrams + "mg");
        
        
    }
    
}
