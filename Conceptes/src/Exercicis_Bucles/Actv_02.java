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
public class Actv_02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in); 
        
        int notaTotal = 0, comptadorNotes = 0;
        int nota;

        for(int i = 0; i < 10; i++ ){
        
            System.out.print("Nota" + (i + 1) + ": " );
            nota = lector.nextInt();
            
            if(nota >= 0 && nota <= 10){
                notaTotal += nota;
                comptadorNotes++;
            }else{
                System.out.println("Valor invalid... Aquesta nota no comptara per a la mitja. ");
            }

        }
        
        double mitjana = (double) notaTotal / (double) comptadorNotes;
        System.out.println("MITJANA: " + mitjana );
        
    }
    
}
