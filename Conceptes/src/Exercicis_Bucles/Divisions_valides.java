/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Bucles;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author mfl2786
 */
public class Divisions_valides {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        int numeroDivisions = 5;
        int numerador;
        int denominador;
        
        
        for(int i = 0; i < 5; i++){
            
            try{
                System.out.println("Introdueix el numerador: ");
                numerador = lector.nextInt();
            
                System.out.println("Introdueix el denominador: ");
                denominador = lector.nextInt();
                
                int res = numerador / denominador;
                
                System.out.println("Resultat = " + res);
                
            }catch(InputMismatchException e){
                
                System.out.println("Opcio no numerica");
                lector.next();
                i--;
            
            }catch(ArithmeticException e){
                
                System.out.println("Ep, estas intentant divir el resultat per 0 i no es pot. ");
                i--;
            }      
        
        }
        
    }
    
}
