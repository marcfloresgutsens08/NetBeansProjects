/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenes;

import java.util.Scanner; //Importem el Scanner del package per poder-lo fer servir.


/**
 *
 * @author mfl2786
 */
public class EXERCICI_01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner lector = new Scanner(System.in); //Inserim Scanner per tal que l'usuari pugui introduir dades manualment.
        
        System.out.println("Intorueix el teu any de naixement: "); //demanem la edat a l'usuari.
        int anyNeixement = lector.nextInt(); //creem la variable de l'any de naixement i la vinculem al scanner per tal que la introdueixi l'usuari. 
        
        String etapaEdu = ""; 
        
        if(anyNeixement >= 2022 && anyNeixement <= 2026) //condicionals que depenent de l'any introduit canvia el valor de la etapa educativa. 
            {
                etapaEdu = "infantil";
            }
        else if(anyNeixement >= 2017 && anyNeixement <= 2021) 
            {
                etapaEdu = "Primaria";
            }
        else if(anyNeixement >= 2012 && anyNeixement <= 2016) 
            {
                etapaEdu = "Secundaria";
            }
        else if(anyNeixement >= 2007 && anyNeixement <= 2011) 
            {
                etapaEdu = "Batxillerat";
            }
        else if(anyNeixement < 2007 && anyNeixement >= 0) 
            {
                etapaEdu = "Universitat";
            }
        else if(anyNeixement < 0) 
            {
            System.out.println("Edat no permesa."); //si l'any es negatiu, es printarà un missatge de que no esta permes.
            }
        
        if(anyNeixement >= 0) //printem la frase final nomes si l'any es positiu, ja que en cas de ser negatiu ja es printa la frase anterior.
            {
            System.out.println("T'has de matricular a " + etapaEdu); //indiquem el text demanat sobre el curs correspònent i afegim amb concatenacio la variable de etapa educativa que ha sigut previament programada amb el valor corresponent.
            }
        }
    }
    

