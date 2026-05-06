//ESTE EJERCICIO PEDIRA AL USUARIO INGRESAR UN NUMERO ENTRE EL 1 Y EL 10, SI NO LO HACE SE VOLVERA A SOLICITAR, AL FINALAR MOSTRARA EL NUMERO INGRESADO
import javax.swing.JOptionPane;
public class DOWHILEyVALIDACION{
    public static void main (String []args){
        String textonum; // DECLARAMOS LA CADENA DE TEXTO PARA QUE INGRESE EL NUMERO
        int num; // DECLARAMOS LA VARIABLE ENTERA PARA CONVERTIR EL TEXTO A ENTERO
        
        do{ 
            textonum = JOptionPane.showInputDialog(null, "IGRESA UN NUMERO DEL 1 - 10"); //PEDIMOS UN NUMERO
            num = Integer.parseInt(textonum); //CONVERTIMOS LA CADENA A ENTERO
        } while (num <1 || num > 10); //CONDICIONAMOS QUE SE REPETIRA MIENTRAS EL NUMERO SEA MENOR A 1 Y MAYOR A 10
        JOptionPane.showMessageDialog(null, "EL NUMERO INGRESADO ES " + num); //MOSTRAMOS EL MENSAJE CONCATENAMOS LA VARIAABLE NUM
    }
}