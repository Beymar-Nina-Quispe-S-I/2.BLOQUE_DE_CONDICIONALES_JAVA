/*

 */
package CONDICIONALES;

import java.util.Scanner;

public class CONDICIONALES_Ejercicio_dos {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num1, num2;
        
        System.out.print("Digite el numero uno: ");
        num1 = entrada.nextInt();
         System.out.print("Digite el numero dos: ");
         num2 = entrada.nextInt();
         
        System.out.println("MOSTANDO RESULTADOS.");
        if(num1 > num2)  {
            System.out.println("el mayor es: "+num1);
            
        }else if(num1 < num2){
            System.out.println("El menor es: "+num1);
        }
        else{
            System.out.println("Los numeros son iguales: "+num1+" = "+num2);
        }
        
    
    }
    
}
