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
public class Pedra_Paper_Tisora {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
        Random rnd = new Random();
        Scanner Lector = new Scanner(System.in);
        
        int seleccionatPropi;
        int winsMaquina;
        int winsPropies;
        boolean exit = false;
        String nom = "";
        
        final int PEDRA = 1, PAPER = 2, TISORES = 3; 
        
        do{
            
            final int seleccionatMaquina = rnd.nextInt(3)+1;
            
            System.out.println("Escull: ");
            System.out.println("Pedra - 1");
            System.out.println("Paper - 2");
            System.out.println("Tisores - 3");
        
            seleccionatPropi = Lector.nextInt();
            
            switch(seleccionatMaquina){
            
                case 1 :
                    nom = "Pedra";
                
                case 2 :
                    nom = "Paper";
                
                case 3 :
                    nom = "Tisores";
            }
            
            if(seleccionatPropi == seleccionatMaquina){
            
                System.out.println("La maquina ha escollit " + nom + ". Empat!");
            
            }else if(seleccionatPropi == PEDRA && seleccionatMaquina == PAPER){
                
                System.out.println("La maquina ha escollit " + nom + ". Guanya la Maquina!");
                exit = true;
                
            }else if(seleccionatPropi == PAPER && seleccionatMaquina == TISORES){
                
                System.out.println("La maquina ha escollit " + nom + ". Guanya la Maquina!");
                exit = true;
                
            }else if(seleccionatPropi == TISORES && seleccionatMaquina == PEDRA){
            
                System.out.println("La maquina ha escollit " + nom + ". Guanya la Maquina!");
                exit = true;
                
            }else{
            
                System.out.println("La maquina ha escollit " + nom + ". Has guanyat!");
                exit = true;
                
            }
            
        
        }while (exit == false);
    }
}
