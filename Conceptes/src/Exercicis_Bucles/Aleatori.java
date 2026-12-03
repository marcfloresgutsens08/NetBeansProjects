/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Bucles;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class Aleatori {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Random rnd = new Random();
        Scanner Lector = new Scanner(System.in);
        
        final int numero = rnd.nextInt(100)+1;
        int numeroInsertat;
        int numeroIntents = 5;
        boolean exit = false;
        
        do{
        
            System.out.print("Insereix numero: ");
            numeroInsertat = Lector.nextInt();
            
            if(numeroInsertat <= numero){
            
                numeroIntents --;
                System.out.println("El numero que busques es mes gran, queden " + numeroIntents + " intents.");
                
            }else if(numeroInsertat >= numero){
            
                numeroIntents --;
                System.out.println("El numero que busques es mes petit, queden " + numeroIntents + " intents.");
                
            }else if(numeroInsertat == numero){
            
                exit = true;
                System.out.println("Correcte! Enhorabona.");
                
            }
                
        }while(exit = false || numeroIntents > 0);
        
        System.out.println("El numero era " + numero);
    }
}   

