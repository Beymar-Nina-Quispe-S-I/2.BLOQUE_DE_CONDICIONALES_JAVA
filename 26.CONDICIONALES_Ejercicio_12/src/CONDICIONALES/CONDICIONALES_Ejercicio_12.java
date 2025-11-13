package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_12 {

    public static void main(String[] args) {
       int  nota;
       nota = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su nota: "));
       if(nota < 0 && nota > 10){
           JOptionPane.showMessageDialog(null,"NO exste esa nota.\n Debe estar entre 0 - 10.");
       }
       switch(nota){
           case 1: 
           case 2:
               JOptionPane.showMessageDialog(null,"ESTUDIANTE SU NOTA ES: \nInsuficiente.");
               break;
           case 3: 
           case 4:
               JOptionPane.showMessageDialog(null,"ESTUDIANTE SU NOTA ES: \nSuficiente.");
               break;
           case 5:
           case 6:
               JOptionPane.showMessageDialog(null,"ESTUDIANTE SU NOTA ES: \nBien.");
               break;
           case 7:
           case 8:
               JOptionPane.showMessageDialog(null,"ESTUDIANTE SU NOTA ES: \nNotable.");
               break;
           case 9: 
           case 10:
               JOptionPane.showMessageDialog(null,"ESTUDIANTE SU NOTA ES: \nSobresaliente.");
               break;
           default :
               JOptionPane.showMessageDialog(null,"ESTUDIANTE ESA NOTA NO EXISTE.");
       }
    }
    
}
