/*EJERCICIO 3: HACER UN RPOGRAMA  QUE LEA UN CARACTEER POR TECLADO Y COMPRUEBE
SI ES UNA LETRA MAYUSCULA
 */
package CONDICIONALES;

import java.util.Scanner;

public class CONDICIONALES_ejercicio_tres {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        char letra;
        
        System.out.println("Digite una palabra: ");
        letra = entrada.next().charAt(0);
        
        if(Character.isUpperCase(letra)){
            System.out.println("Es mayuscula la palabra");
        }
        else{
            System.out.println("Es minuscula la palabra");
        }
    }
    
}
