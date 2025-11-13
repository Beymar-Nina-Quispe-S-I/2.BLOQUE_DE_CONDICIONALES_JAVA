
package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_8 {

    public static void main(String[] args) {
        long numero ;
        numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese numero de 0 a 99999: "));
        if(numero < 10){
            JOptionPane.showMessageDialog(null, "El numero tiene 1 cifra: "+numero);
        }else if(numero < 100){
            JOptionPane.showMessageDialog(null, "El numero tiene 2 cifras: "+numero);
        }else if(numero < 1000){
            JOptionPane.showMessageDialog(null, "El numero tiene 3 cifras: "+numero);
        }else if(numero < 10000){
            JOptionPane.showMessageDialog(null, "El numero tiene 4 cifras: "+numero);
        }else{
            JOptionPane.showMessageDialog(null, "El numero tiene 5 cifras: "+numero);
        }
    }
    
}
