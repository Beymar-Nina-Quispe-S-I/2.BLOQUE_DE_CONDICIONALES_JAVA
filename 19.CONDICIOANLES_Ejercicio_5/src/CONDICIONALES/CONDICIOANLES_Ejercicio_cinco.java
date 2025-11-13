/*EJERCICIO 5: UN OBRERO NECESITA CALCULAR SU SALARIO SEMANAL EL CUAL SE OBTIENE DE LA SIGUIENTE MANERA 
O SI TRABAJA 40 HOARAS  O MENOS SE LE PAGA 16 POR HORA.
O SI TRABAJA MAS DE 40 HORAS SE LE PAGA 16$ POR CADA UNA DE LA PRIMERAS 40 HOARAS Y 20 $POR CADA HOAR EXTRA
 */
package CONDICIONALES;

import javax.swing.JOptionPane;

public class CONDICIOANLES_Ejercicio_cinco {
    
    public static void main(String[] args) {
        /*DATO DECLARADOS PARA JAVA*/
        int tex, total, sm, ht, he = 20, sh = 16,maxh = 40;
        ht = Integer.parseInt(JOptionPane.showInputDialog("Ingresa hoaras trabajadas: "));
        /*CONDICIONALES*/
        if(ht > maxh){
            total = sh * ht;    
        }
        else {
            total = sh * maxh;
            tex = (ht - maxh) * he;
            total += tex;  
        }
        /*MOSTRAMOS DATOS SALIDA */
        JOptionPane.showMessageDialog(null, "Total se lo corto: "+total);
    }
}
