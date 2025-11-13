package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIOANLES_Ejercicio_14 {

    public static void main(String[] args) {
       int kg, mg = 0,  g = 0, opcion;
       float lb = 0, oz = 0;
       kg =Integer.parseInt(JOptionPane.showInputDialog("Ingrese KIloGramos (kg): "));
       opcion =Integer.parseInt(JOptionPane.showInputDialog("CONVERSIONES DE PESO DE KG.\n 1. A Gramos.\n 2. A Libras \n 3. A MiliGramos"
               + "\n 4. A Onzas.\n Ingrese una opcion: "));
       switch(opcion){
           case 1:
               g = kg * 1000;
               JOptionPane.showMessageDialog(null,"La conversion de "+kg+"(kg) a gramos es: "+g);
               break;
           case 2: 
               lb = kg / 0.453592f;
               JOptionPane.showMessageDialog(null,"La conversion de "+kg+"(kg) a libras es: "+lb);
               break;
           case 3:
               mg = kg * 1000000;
               JOptionPane.showMessageDialog(null,"La conversion de "+kg+"(kg) a miligramos es: "+mg);
               break;
           case 4:
               oz = kg / 0.0283495f;
               JOptionPane.showMessageDialog(null,"La conversion de "+kg+"(kg) a onzas es: "+oz);
               break;
           default :
               JOptionPane.showMessageDialog(null,"Error de opcion...");
               break;
       }
       
    }
    
}
