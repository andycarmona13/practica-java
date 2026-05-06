//ESTE PROGRAMA MUESTRA UN MENU DE 4 OPCIONES UTILIZANDO UN CICLO "DO WHILE" Y UN "SWITCH", EL MENU SE REPETIRA HASTA QUE EL USUARIO ELIJA LA OPCION 4 PARA SALIR. LAS OPCIONES INCLUYEN: SALUDAR, CONTAR DEL 1 AL 10 CON UN CICLO "WHILE", VERIFICAR SI UN NUMERO ES PAR O IMPAR, Y DESPEDIRSE.
import javax.swing.JOptionPane;
public class TodosCombinados{
    public static void main(String []args){
        String txtopcion;
        int opcion;
        
        do{ //UTILIZAMOS UN DO WHILE PARA CREAR EL MENU Y QUE SE CIERRE HASTA QUE EL USUARIO LO DESEE.
             txtopcion = JOptionPane.showInputDialog(null,"ELIJA UNA OPCION DE EL MENU:\n1. SALUDAR\n2. CONTAR DEL 1 - 10\n3. VERIFICAR SI UN NUMERO ES PAR O IMPAR\n4. DESPEDIRSE.");
             opcion = Integer.parseInt(txtopcion);
             switch (opcion){ //CON EL SWITCH ASIGNAMOS LAS ACCIONES DEL MENU QUE CREAMOS 
                 case 1:
                     JOptionPane.showMessageDialog(null, "HOLA, QUE TAL?");
                    break;
                    
                 case 2:
                     int i=1;
                     while(i<=10){
                         JOptionPane.showMessageDialog(null, i);
                         i++;
                     }
                    break;
                    
                 case 3:
                     String txtnumero = JOptionPane.showInputDialog(null,"INGRESA UN NUMERO PARA VERIFICAR SI ES PAR O IMPAR");
                     int numero = Integer.parseInt(txtnumero);
                     if (numero % 2 == 0){
                         JOptionPane.showMessageDialog(null, "EL NUMERO ES PAR");
                     } else {
                         JOptionPane.showMessageDialog(null,"EL NUMERO ES IMPAR");
                     }
                     break;
                     
                 case 4:
                     JOptionPane.showMessageDialog(null, "HASTA LUEGO!");
                     break;
                     
                 default:
                     JOptionPane.showMessageDialog(null, "OPCION INVALIDA");
                     break;
             }
        } while (opcion != 4); //ASIGNAMOS QUE SE REPETIRA MIENTRAS QUE EL NUMERO NO SEA 4
        
    }
}