package examenes;

import java.util.Scanner; //Importem el Scanner del package per poder-lo fer servir.

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author mfl2786
 */
public class EXERCICI_02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in); //Inserim Scanner per tal que l'usuari pugui introduir dades manualment.
        
        System.out.println("Introdueix el tipus de subscripcio: "); //demanem tipus de subscripcio a l'usuari.
            System.out.println(" 1 - BASICA "); //creem petit menun amb les dues opcions de subscripcions.
            System.out.println(" 2 - PREMIUM ");     
        final int tipusSub = lector.nextInt(); 
        
        String sub = ""; //variable string que canviara depenent de la subsripcio i es printara al final.
        
        System.out.println("Introdueix els mesos que vols que duri la subscripcio: "); //demanem els messos desitjats a l'usuari.
        final int duradaSub = lector.nextInt();
        
        int preu = 0; //igualem a zero per evitar problemes amb el switch i aixi detectara que te un valor asignat. 
        
        switch(tipusSub){ //creem un switch per poder especificar que fer en cada un dels casos del tipus de subscripció.
            case 1: 
                sub = "basica ";
                if(duradaSub < 6) //especifiquem el preu depenent de la durada de la sub dintre del respectiu tipus de subscripció.
                    {
                    preu = 35;
                    }
                else
                    {
                    preu = 32;
                    }
                break;
            case 2: 
                sub = "premium ";
                if(duradaSub < 12)
                    {
                    preu = 47;
                    }
                else
                    {
                    preu = 43;
                    }
                break;
        }
        
        System.out.println("La " + sub + "amb " + duradaSub + " messos val " + preu*duradaSub + "€."); //printem la frase final demanada amb les dades pertinents.
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
