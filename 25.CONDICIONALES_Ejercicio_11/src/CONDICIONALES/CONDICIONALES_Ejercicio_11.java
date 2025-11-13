package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_11 {

    public static void main(String[] args) {
       int num1, num2, suma, resta, divicion, multiplicacion;
       char opcion;
       num1 = Integer.parseInt(JOptionPane.showInputDialog(null, "1. Ingrese numero: "));
       num2 = Integer.parseInt(JOptionPane.showInputDialog(null, "2. Ingrese numero: "));
       opcion = JOptionPane.showInputDialog(null,"\nCALCULADORA\n S: Suma\n R: Resta\n D: Divicion\n M: Multiplicacion\n Ingrese opcion:").charAt(0);
       switch(opcion){
           case 's':
           case 'S':
               suma = num1 + num2;
               JOptionPane.showMessageDialog(null,"La suma es: "+suma);
               break;
           case 'r':
           case 'R':
               resta = num1 - num2;
               JOptionPane.showMessageDialog(null,"La resta es: "+resta);
               break;
           case 'D':
           case 'd':
               divicion = num1 / num2;
               JOptionPane.showMessageDialog(null,"La divicion es: "+divicion);
               break;
           case 'm':
           case 'M': 
               multiplicacion = num1 * num2;
               JOptionPane.showMessageDialog(null,"La multiplicacion es: "+multiplicacion);
               break;
           default :
               JOptionPane.showMessageDialog(null,"NO EXISTE ESA OPCION:");
       }
       
    }
    
}
