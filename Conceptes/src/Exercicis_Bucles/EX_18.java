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
public class EX_18 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        int litresGirasol = 0, litresOliva = 0, litresAOVE = 0;
        final int preuGirasol = 3, preuOliva = 10, preuAOVE = 15;
        
        int totalLitres = 0, totalPreu = 0;
        
        int opcio;
        
        boolean exit = false;
        
        
        do{
        
            System.out.println("Opcions de compra: ");
            System.out.println("(1) Oli girasol -> " + preuGirasol + " /litre");
            System.out.println("(2) Oli oliva -> " + preuOliva + " /Litre");
            System.out.println("(3) Oli AOVE -> " + preuAOVE + " /Litre");
            System.out.println("(0) Sortir");
            
            opcio = lector.nextInt();
            
            switch (opcio) {
                case 0:
                    exit = true;
                    break;
                case 1:
                    System.out.println("Quants litres vols?");
                    litresGirasol += lector.nextInt();
                    break;
                case 2:
                    System.out.println("Quants litres vols?");
                    litresOliva += lector.nextInt();
                    break;
                case 3:
                    System.out.println("Quants litres vols?");
                    litresAOVE += lector.nextInt();
                    break;
                default:
                    throw new AssertionError();
            }
            
        }while(!exit);
        
            totalPreu = (litresGirasol * preuGirasol) + (litresOliva * preuOliva) + (litresAOVE * preuAOVE);
            totalLitres = (litresGirasol + litresOliva + litresAOVE);
            
            System.out.println("Total d'oli de girasol " + litresGirasol + " litres");
            System.out.println("Total d'oli d'oliva " + litresOliva + " litres");
            System.out.println("Total d'oli AOVE " + litresAOVE + " litres");
            System.out.println("TOTAL LITRES: " + totalLitres + " litres");
            System.out.println("PREU TOTAL: " + totalPreu + " E");

        
        
    }
    
}
