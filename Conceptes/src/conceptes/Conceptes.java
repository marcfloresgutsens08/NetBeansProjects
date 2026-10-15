    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conceptes;

/**
 *
 * @author mfl2786
 */
public class Conceptes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // tipus nom = valor;
        
        // int = 32 bits (-2147483648 al 2147483647) para establecer variables
        
        // double = 64 bits ( de +/- 4,9x10^-324 a +/- 1.7x10^308) para numeros con decimales o numeros muy grandes y que tengan algun decimal
        
        // float = para numeros con decimales 
        
        // char = variable con una sola letra o caracter 
        
        // and (&&) 
        
        // not (!)
        
        // or (||)
        
        // boolean = almacena valores true or false
        
        // final = el valor no es modificable sino definitiu i sol ser en majus
        
        // if(/*condicio*/){println} ---> executo codi (per a condicionals)
        
        // else (es el sinò i sol anar amb l' if 
        
        // Scanner, poder llegit dades d'algun sistema. es fa amb aixo: import java.util.Scanner; al package i aixo:  Scanner lector = new Scanner(System.in); al main. 
        // Per limitar el que introdueix l'usuari, poses el nextInt, que esta dins del Scanner. 
        // EXEMPLE del Scanner:
            // Scanner lector = new Scanner(System.in);
            //int dia = lector.nextInt();
        
        // Switch es per posar multiples valors de determinada variable (Switch(variable)); i per casa cas poses: caseX: ...
        // break = para de executar i surt del switch
        // default = tot allo quye no sigui un valor previament especificats, fes: x
        // EXEMPLE del Switch i el break:  
            //switch(dia){        
            //case 1: 
                //System.out.println("Dilluns");
                //break;
            //case 2: 
                //System.out.println("Dimarts");
                //break;
            //default:     
                //System.out.println("El numero que has introduit no correspon a cap dia de la setmana");
                //break;
         
                
        // while = sempre que es doni aquest cas, fes...  
        // EXEMPLE del while
        // while(edatIntroduida < edatOK){
             //System.out.println("No pots entra amb aquesta edat");
             //System.out.println("Siusplau indica la teva edat: ");
             //edatIntroduida = Lector.nextInt();
         //}
       
         
         // do = fes TAL. podem posar un while despres per afegir un bucle.
         // EXEMPLE amb el do:
         // do{
             //executem 1r aquesta part del codi
             //System.out.println("Digues la teva edat: ");
             //edatIntroduida = Lector.nextInt();
             
         // }while(edatIntroduida < edatOK);
         
         
         // for(inicial;condicio que ens fa seguir;actualitzacio de la variable){}
         // EXEMPLE amb el for: 
         //int n = 0;
         //for(int i = n; i <= n + 5; i++){
            //System.out.println(i);
         //}
                
        
        
        char pie = 'z';
        double golesGeneral = 5;
        double partidosJugados = 3;
        double promedioGolPartido;

                
        promedioGolPartido = golesGeneral / partidosJugados;
        
        System.out.println("Pie del jugador: " + pie);
        System.out.println("Goles en general: " + golesGeneral);
        System.out.println("Promedio goles: " + promedioGolPartido);
    }
    
}
