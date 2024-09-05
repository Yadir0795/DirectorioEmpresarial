
package logica;


import java.awt.Color;
import javax.swing.JTextField;


/**
 *
 * @author Yadir
 */
public class Util {

    //validar el nombre de la empresa 
    public static boolean validarNombre(String nombreEmpresa) {
        if (nombreEmpresa.matches("^[a-zA-Z0-9 .]*$") && !nombreEmpresa.isEmpty() && !nombreEmpresa.trim().equalsIgnoreCase("Escribe el nombre de la empresa nueva")) {
            
            return true;
        } 
        
        return false;
    }
    
    //validar la cedula de la empresa
    public static boolean validarCedula (String cedulaEmpresa){
        if (cedulaEmpresa.matches("^[0-9]*$")&& !cedulaEmpresa.isEmpty()&& !cedulaEmpresa.trim().equalsIgnoreCase("Escribe la cedula" )) {
           
            return true;    
        }
        
        return false;
    }
    
   public static boolean validarDatos (String nombreEmpresa, String cedulaEmpresa){
       
        if(!validarNombre(nombreEmpresa)){

            return false;
        }
        if(!validarCedula(cedulaEmpresa)){

            return false;
        }
        
       return true;  
   }

    // Método para limpiar el placeholder si coincide con el texto predeterminado
    public static void limpiarPlaceholder(JTextField field, String placeholder) {
        if (field.getText().trim().equalsIgnoreCase(placeholder)) {
            field.setText("");
            field.setForeground(Color.black);
        }
    }

    // Método para establecer el placeholder si el campo está vacío
    public static void establecerPlaceholder(JTextField field, String placeholder) {
        if (field.getText().trim().isEmpty()) {
            field.setText(placeholder);
            field.setForeground(Color.gray);
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
