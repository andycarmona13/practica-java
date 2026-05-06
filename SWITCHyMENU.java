//ESTE CODIGO MUESTRA UN MENU CON SWITCH,UTILIZANDO UNA VARIABLE PARA GUARDAR LA OPCION A ELEGIR.
import javax.swing.JOptionPane;
public class SWITCHyMENU{
    public static void main(String []args){
        String textoopcion = JOptionPane.showInputDialog(null, "Elija una Opcion\n1. Saludar\n2. Despedirse\n3. Mostrar tu nombre");//CREAMOS UNA VENTANA DE TEXTO PARA GUARDAR LA OPCION A ELEGIR.
        int opcion = Integer.parseInt(textoopcion); //CONVERTIMOS LA CADENA A ENTERO.
        
        switch(opcion){  //UTILIZAMOS LA VARIABLE OPCION
            case 1: // EN CASO DE ELEGIR 1
            JOptionPane.showMessageDialog(null,"Hola, Bienvenido");
            break; //SALDRA DEL SWITCH
            
            case 2: //EN CASO DE ELEGIR 2
            JOptionPane.showMessageDialog(null,"Nos vemos luego");
            break; //SALDRA DEL SWTCH
            
            case 3: //EN CASO DE ELEGIR 3
            JOptionPane.showMessageDialog(null,"Mi nombre es Andy");
            break;//SALDRA DEL SWTICH
            
            default: //SI NINGUNA ES CORRECTA
            JOptionPane.showMessageDialog(null,"Opcion Invalida");
            break; //SALDRA DEL SWITCH
        }
    }
}