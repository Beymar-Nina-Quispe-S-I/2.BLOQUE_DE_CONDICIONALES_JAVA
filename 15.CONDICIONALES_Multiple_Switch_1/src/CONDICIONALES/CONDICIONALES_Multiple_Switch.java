/*
LA ESTRUCTURA DE SWITCH EN JAVA ES: 
 switch(){
case 1: instruccion;
breack;
case 2: instruccion;
breack;
case 3: instruccion;
breack;
default: error;
breack;
}
 */
package CONDICIONALES;

import java.util.Scanner;

public class CONDICIONALES_Multiple_Switch {

    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);
       float num;
       
        System.out.println("Ingrese un dato: ");
        num = entrada.nextFloat();
        
        if(num%10==0){
            System.out.println("El multiplo de 10 entro al programa: ");
        }else{
            System.out.println("El numero no es multiplo de 10: ");
        }
        
    }
    
}
