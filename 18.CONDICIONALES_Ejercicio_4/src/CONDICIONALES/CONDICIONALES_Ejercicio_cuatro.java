/*EJERCICIO 4: EN MEGAPLAZA  SE HACE UN 20% DDE DESCUENTO  A LOS CLIENTES CUYA 
COMPRA  SUPERE LOS 300$ ¿CUAL SERA LA CANTIDADA QUE PAGARA  UNA PERSONA POR SU COMPRA?
 */
package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIONALES_Ejercicio_cuatro {

    public static void main(String[] args) {
       int compra, descuento = 20, compraDescuento, total;
       
       compra = Integer.parseInt(JOptionPane.showInputDialog("Ingrese monto de compra: "));
       if(compra >= 300){
           compraDescuento = compra * descuento / 100;
           total = compra - compraDescuento;
       }else{
           total = compra;
       }
       JOptionPane.showMessageDialog(null,"\n El total de monto de compra es: "+total);

       
    }
    
}
