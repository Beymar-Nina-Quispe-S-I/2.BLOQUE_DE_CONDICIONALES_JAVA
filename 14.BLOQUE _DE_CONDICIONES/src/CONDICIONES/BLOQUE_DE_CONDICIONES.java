/* ESTRUCCTURA DE UNA CONDICIONAL EN JAVA 

if(CONDICION){
    INSTRUCCION DE VERDAD 
}else{
    INSTRUCCION DE FALSO 
}

 */
package CONDICIONES;

import java.util.Scanner;

public class BLOQUE_DE_CONDICIONES {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("CONTROL DE EDAD PARA LA DISCO");
        int edad;
        
        System.out.print("Ingrese la edad: ");
        edad = entrada.nextInt();
        
        if(edad >= 18){
            System.out.println("Entra a la discoteca con normalidad.");
        }else{
            System.out.println("Eres menor de edad.");
        }
        
    }
    
}
