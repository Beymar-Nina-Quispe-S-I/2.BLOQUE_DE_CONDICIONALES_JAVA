package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_7 {

    public static void main(String[] args) {
        int n1, n2, n3, may, men;
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero 1: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero 2: "));
        n3 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero 3: "));
        if(n1>n2 && n2>n3){
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n1+" "+n2+" "+n3);
        }else if(n1>n3 && n3>n2){
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n1+" "+n3+" "+n2);
        }else if(n2>n1 && n1>n3){
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n2+" "+n1+" "+n3);
        }else if(n2>n3 && n3>n1){
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n2+" "+n3+" "+n1);
        }else if(n3>n1 && n1>n2){
          
        }else if(n3>n1 && n1>n2){
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n3+" "+n1+" "+n2);
        }else{
            JOptionPane.showMessageDialog(null, "EL ORDEN DE MAYOR A MENOR\nEl oreden es: "+n3+" "+n2+" "+n1);
        }
        
    }
    
}
