/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conceptes;

/**
 *
 * @author mfl2786
 */
public class Atracció {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        double altura = 1.2;
        final double ALÇADA_MINIMA = 1.4;
        boolean acompanyant = true;
        
        if( altura >= ALÇADA_MINIMA)
            {
                System.out.println("Passa-ho be!");
            }
        else
            {
               if(acompanyant == true) 
                   
               {
                   System.out.println("Passeu-ho be!");
               }
               else
               {
                   System.out.println("No pots passar fins que mesuris " + ALÇADA_MINIMA + " o portis un acompanyant");
               }
            }
        
        
        
        
        
    }
    
}
