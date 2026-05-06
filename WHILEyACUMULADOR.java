//ESTE CODIGO SUMARA TODOS LOS NUMEROS DE UN USUARIO MIENTRAS NO INTRODUZCA EL NUMERO CERO, SE UTILIZO UN CICLO "WHILE".
import javax.swing.JOptionPane;
public class WHILEyACUMULADOR{
    public static void main(String []args){
        String txtnumero = JOptionPane.showInputDialog(null,"Ingrese un numero"); //INICIALIZADA COMO CADENA 
        int numero = Integer.parseInt(txtnumero); // CONVERTIDA A ENTERO
        int suma = 0; //SUMA INICIALIZADA EN CERO
        
        while ( numero != 0 ){// DECLARAMOS QUE SALDRA DEL WHILE HASTA QUE EL NUMERO SEA DIFERENTE A CERO POR ESO UTILIZAMOS EL "!".
            suma = suma + numero; //ASI GUARDAMOS LA SUMA DE LOS NUMEROS
            txtnumero = JOptionPane.showInputDialog("Ingrese otro numero"); //PEDIMOS DENTRO DEL WHILE QUE INGRESE MAS NUMEROS
            numero = Integer.parseInt(txtnumero);
        }
        JOptionPane.showMessageDialog(null, "La suma de los numeros es " + suma); //FUERA DEL WHILE MOSTRAMOS EL MENSAJE Y CONCATENAMOS LA VARIABLE SUMA
        }
    }
