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
public class EX_02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Insereix primer numero: ");
        double numero = lector.nextInt();
        
        System.out.println("Insereix segon numero: ");
        double numero2 = lector.nextInt();
        
        double suma = numero + numero2;
        System.out.println("Suma -> " + numero + " + " + numero2 + " = " + suma );
        
        double resta = numero - numero2;
        System.out.println("Resta -> " + numero + " - " + numero2 + " = " + resta);
        
        double multiplicacio = numero * numero2;
        System.out.println("Multiplicacio -> " + numero + " * " + numero2 + " = " + multiplicacio);
        
        double divisio = numero / numero2;
        System.out.println("Divisio -> " + numero + " / " + numero2 + " = " + divisio);
        
        
        
        
        
        
        
        
        
    }
    
}
