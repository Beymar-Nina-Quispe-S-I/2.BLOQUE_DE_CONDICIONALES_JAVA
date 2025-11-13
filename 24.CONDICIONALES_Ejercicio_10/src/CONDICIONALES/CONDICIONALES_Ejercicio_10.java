package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_10 {

    public static void main(String[] args) {
       int diasMax, mesMax, mes, dia, anio;
       dia = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese dia: "));
       mes = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese mes: "));
       anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese anio: "));
       if(mes<1 || mes>30){
           JOptionPane.showMessageDialog(null, "Incorecto mes: ");
       }
       switch(mes){
           case 1:
           case 3:
           case 5:
           case 7:
           case 8:
           case 10:
           case 12:
               diasMax = 31;
               break;
           case 4:
           case 6:
           case 9:
           case 11:
               diasMax = 30;
           default: 
               diasMax = 28;
       }
       if(dia < 1 || dia > diasMax){
          JOptionPane.showMessageDialog(null, "Incorrecto dia: "+dia);
       }else if(anio == 0){
           JOptionPane.showMessageDialog(null, "Incorrecto anio:"+anio);
       }else{
           JOptionPane.showMessageDialog(null, "La fecha es correcta... \n FECHA: /"+dia+"/"+mes+"/"+anio);
       }
          
    }
    
}
