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
        int winsPropies = 0;
        int winsMaquina = 0;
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
                    break;
                case 2 :
                    nom = "Paper";
                    break;
                case 3 :
                    nom = "Tisores";
                    break;
            }
            
            if(seleccionatPropi == seleccionatMaquina){
            
                System.out.println("La maquina ha escollit " + nom + ". Empat!");
            
            }else if(seleccionatPropi == PEDRA && seleccionatMaquina == PAPER){
                
                System.out.println("La maquina ha escollit " + nom + ". Punt de la Maquina!");
                winsMaquina ++ ;
                
            }else if(seleccionatPropi == PAPER && seleccionatMaquina == TISORES){
                
                System.out.println("La maquina ha escollit " + nom + ". Punt de la Maquina!");
                winsMaquina ++ ;
                
            }else if(seleccionatPropi == TISORES && seleccionatMaquina == PEDRA){
            
                System.out.println("La maquina ha escollit " + nom + ". Punt de la Maquina!");
                winsMaquina ++ ;
                
            }else{
            
                System.out.println("La maquina ha escollit " + nom + ". Punt teu!");
                winsPropies ++ ;
                
            }
            
            if(winsMaquina == 3){
            
                exit = true;
                System.out.println("Fi de la partida, has perdut.");
            }else if(winsPropies == 3){
            
                exit = true;
                System.out.println("Fi de la partida, has guanyat!!!");
                
            }
        
        }while (exit == false);
    }
}
