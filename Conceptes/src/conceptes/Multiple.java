/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conceptes;

import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class Multiple {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Entra el dia de la setmana: ");
        
        int dia = lector.nextInt();
        
       final int DILLUNS = 4;
       final int DIMARTS = 4;
       final int DIMECRES = 3;
       final int DIJOUS = 6;
       final int DIVENDRES = 6;
       
       
       String strEstudi = "Has d'estudiar -> ";
                
        switch(dia){        
            case 1: 
                System.out.println("Dilluns "+ strEstudi + DILLUNS);
                break;
            case 2: 
                System.out.println("Dimarts "+ strEstudi + DIMARTS);
                break;
            case 3: 
                System.out.println("Dimecres "+ strEstudi + DIMECRES);
                break;
            case 4: 
                System.out.println("Dijous "+ strEstudi + DIJOUS);
                break;
            case 5: 
                System.out.println("Divendres "+ strEstudi + DIVENDRES);
                break;
            case 6: 
            case 7: 
                System.out.println("Es cap de setmana, descansa!");
                break;
           
            default:     
                System.out.println("El numero introduit no correspon a cap dia de la setmana, torna a provar.");
                break;
                
                
                
        }   
        
    }
    
}
