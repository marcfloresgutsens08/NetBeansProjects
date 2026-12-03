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
public class Caixa_forta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
            Scanner lector = new Scanner(System.in);
            
            int numeroIntents = 3;
            final int codiCorrecte = 1234;
            int codi;
            boolean exit = false;
            
            do{
                System.out.print("Introdueix el codi d'acces: ");
                
                try{
                    codi = lector.nextInt();
                    numeroIntents --;
            
                    if(codi == codiCorrecte){
                        exit = true;
                        System.out.println("Codi correcte, benvingut");
                    }else if(numeroIntents > 0){
                        System.out.println("Codi incorrecte, queden " + numeroIntents + " intents. ");
                    }else{    
                        System.out.println("T'has quedat sense intents.");
                            exit = true;
                    }
                }catch(Exception e){
                    System.out.println("Has d'intdoruir un nombre enter. ");
                    lector.next();
                }
                
            }while(exit == false);
        
    }
    
}
