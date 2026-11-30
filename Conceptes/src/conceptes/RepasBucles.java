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
public class RepasBucles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        // Bucle que pregunti si vols seguir e el bucle o no
        // ha de comptar quants cops s'ha dit que si
        // en el moment que diu que no, surt del bucle i mostra quantes veguades s'ha dit que si.
        
        String resposta;
        boolean exit = false;
        int contador = 0;
        
        Scanner lector = new Scanner(System.in);
        
        do{
            
            System.out.println("Vols (seguir) al bucle o vols (sortir)? ");
            resposta = lector.next();
            
            if(resposta.equalsIgnoreCase("seguir"))
                {
                    System.out.println("Okay, ja decidiras sortir... ");
                    contador++;
                }
            else if (resposta.equalsIgnoreCase("sortir"))
                {
                    System.out.println("Sort fora del bucle... ");
                    exit = true;
                }
            
        }while(exit == false); 
        
            System.out.println("Has estat " + contador + " veguades dins del bucle. ");
    }
    
}
