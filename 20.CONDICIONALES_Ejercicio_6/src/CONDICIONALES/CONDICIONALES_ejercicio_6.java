/*EJERCICIO 6: HACER UN PROGRAMAM QUE OME DOS NUMEROS Y DIGA SI AMBOS SON PARES O IMPARES.
 */
package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_ejercicio_6 {

    public static void main(String[] args) {
    int num1, num2;
    
    num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese numero 1:"));
    num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese numero 2:"));
    
    if(num1%2 == 0 && num2%2 == 0){     
        JOptionPane.showMessageDialog(null, "los dos son pares : ");
    }
      else{
            JOptionPane.showMessageDialog(null, "los dos numeros son impares: ");
      }
    }
    
}
