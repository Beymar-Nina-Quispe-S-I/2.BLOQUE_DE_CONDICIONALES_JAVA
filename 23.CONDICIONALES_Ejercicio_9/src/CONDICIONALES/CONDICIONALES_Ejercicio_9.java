package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_9 {

    public static void main(String[] args) {
       int dia, mes, anio;
       dia = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese dia: "));
       mes = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese mes: "));
       anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese anio: "));
       if(dia > 30){
           JOptionPane.showMessageDialog(null, "No existe ese dia: "+dia);
       }else if(mes > 12){
           JOptionPane.showMessageDialog(null, "No existe ese mes : "+mes);
       }else if(anio == 0){
           JOptionPane.showMessageDialog(null, "No existe ese año: "+anio);
       }else{
           JOptionPane.showMessageDialog(null, "Exixte esa fecha: "+dia+"/"+mes+"/"+anio);
       }
       
    }
    
}
