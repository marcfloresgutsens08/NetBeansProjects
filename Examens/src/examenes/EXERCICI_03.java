/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenes;

import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class EXERCICI_03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         Scanner lector = new Scanner(System.in); //Inserim Scanner per tal que l'usuari pugui introduir dades manualment.
         
         double preuJocs = 20.00; //definim el preu base dels jocs, tots valen igual i utilitzarem un double per tenir decimals i poder fer operacions mes precises.
         
         System.out.println("Quants jocs vols? ");
         int numJocs = lector.nextInt(); 
         
         System.out.println("Ets soci? ");// mini menu per determinar si es soci o no.
            System.out.println(" 1 - SI ");   
            System.out.println(" 2 - NO ");
            
         int soci = lector.nextInt(); 
         
         
         double preuFinal = 0;
         
         switch(soci){ //creem un switch per poder especificar que fer en cada un dels dos casos, si es soci o si no.
             case 1: 
                 if(numJocs <= 1)
                    {
                        preuFinal = 20; //establim el preu final en base a la quantitat de llibres dins de cada cas.
                    }
                 else
                    {
                     if(numJocs == 2)
                        {
                            preuFinal = preuJocs + preuJocs * 0.85; //calculem el preu final a partir de variables previament establertes.
                        }
                     else
                        {
                            preuFinal = preuJocs * numJocs * 0.95;
                        }
                    }
                 break;
             case 2:
                 preuFinal = preuJocs * numJocs;
                 break;
         }
         
         double preuBase = numJocs * preuJocs; 
         double estalviSoci = preuBase - preuFinal; 
                 
         System.out.println("Preu base sense descompte: " + preuBase); //printem les frases finals demanades.
         System.out.println("Import estalviat per ser soci: " + estalviSoci);
         System.out.println("Preu final: " + preuFinal);
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
