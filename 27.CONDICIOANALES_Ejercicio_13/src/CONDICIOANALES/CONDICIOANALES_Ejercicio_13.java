package CONDICIOANALES;

import javax.swing.JOptionPane;

public class CONDICIOANALES_Ejercicio_13 {

    public static void main(String[] args) {
        int opcion, retirar, ingresar, total = 0;
        final int saldoIni = 1000;
        opcion = Integer.parseInt(JOptionPane.showInputDialog("OPCIONES CAJERO.\n1: Ingresar dinero."
                + "\n2: Retirar dinero. \n3: Salir.\nIngrese Opcion:"));
        switch(opcion){
            case 1: 
                ingresar = Integer.parseInt(JOptionPane.showInputDialog("CAJERO.\n1Ingrese cantidad a aumentar: "));
                total = saldoIni + ingresar;
                JOptionPane.showMessageDialog(null, "El total que esta en su cuenta es: "+total);
                break;
            case 2: 
                retirar = Integer.parseInt(JOptionPane.showInputDialog("CAJERO.\n1Ingrese cantidad a retirar: "));
                if(saldoIni > retirar){
                    total = saldoIni - retirar;
                }else{
                    JOptionPane.showMessageDialog(null, "Saldo insuficiente... ");
                }
                JOptionPane.showMessageDialog(null, "El total que esta en su cuenta es: "+total);
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Saliendo...");
                break;
            default :
                JOptionPane.showMessageDialog(null, "ERROR! No existe esa opcion.");
                break;
        }
    }
    
}
