/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Exercicis_Condicionals;

import java.util.Scanner;
import javax.sound.midi.SoundbankResource;

/**
 *
 * @author mfl2786
 */
public class EX_13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double importCanvi, canviTotal = 0.0;
        int opcioCanvi;
        String monedaCanvi = "";
        
        boolean canviOK = true;
        
        final double EURO_DOLAR = 1.12;
        final double EURO_YUAN = 7.51;
        final double EURO_LIBRA = 0.85;
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Introdueix import a canviar: ");
        importCanvi = lector.nextDouble();
        
        //construim el menu
        
        System.out.println("1-Dolar");
        System.out.println("2-Yuan");
        System.out.println("3-Libra");
        
        System.out.print("Opcio: ");
        
        opcioCanvi = lector.nextInt();
        
        switch(opcioCanvi){
            case 1:
                monedaCanvi = "Dolar";
                canviTotal = importCanvi * EURO_DOLAR;
                break;
            case 2:
                monedaCanvi = "Yuan";
                canviTotal = importCanvi * EURO_YUAN;
                break;
            case 3:
                monedaCanvi = "Libra";
                canviTotal = importCanvi * EURO_LIBRA;
                break;
            default:
                canviOK = false;
                break;
            }
        
        if(canviOK == true)
            {
                System.out.println("EUR: " + importCanvi);
                System.out.println(monedaCanvi + ": " + canviTotal);
            }
        else
            {
                System.out.println("Ho sentim pero el canvi no es correcte.");
            }
    }
    
}
