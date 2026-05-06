//ESTE EJERCICIO MUESTRA SI UN ESTUDIANTE APROBO O NO APROBO SU CLASE, PIDIDENDO DOS DATOS: SU NOMBRE Y SU NOTA.
import javax.swing.JOptionPane;
public class IFyELSE{
    public static void main(String [] args){
        String nombre = JOptionPane.showInputDialog(null,"Ingrese su nombre");//VARIABLE NOMBRE GUARDADA COMO CADENA
        String textonota = JOptionPane.showInputDialog(null,"Ingrese su nota");//VARIABLE NOTA GUARDADA COMO CADENA
        int nota = Integer.parseInt(textonota);//CONVERSION DE LA CADENA A ENTERO
        
        if(nota<60){  // ASIGANMOS QUE SI LA NOTA ES MENOR QUE 60 SALDRA REPROBADO
            JOptionPane.showMessageDialog(null, nombre + " Reprobado");
        }
        else{  //EN CAMBIO SI NO LOS ES SALDRA APROBADO
            JOptionPane.showMessageDialog(null, nombre +  " Aprobado");
        }
    }
}