/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import gui.PantallaNuevoContacto;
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
    
    //validar la Telefono 1
    public static boolean validarTel1 (String tel1){
        if (tel1.matches("^[0-9]*$")&& !tel1.isEmpty()&& !tel1.trim().equalsIgnoreCase("Digita el numero" )) {
           
            return true;    
        }
        
        return false;
    }
    
    //validar la Telefono 2
    public static boolean validarTel2 (String tel2){
        if (tel2.matches("^[0-9]*$")&& !tel2.isEmpty()&& !tel2.trim().equalsIgnoreCase("Digita el numero" )) {
           
            return true;    
        }
        
        return false;
    }
    
    public static boolean validarCorreo(String correo){
        if (correo.matches("^[\\w.%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")&& !correo.isEmpty()&& !correo.trim().equalsIgnoreCase("Escribe el correo de la empresa")) {
           
            return true;    
        }
        
        return false;
    }
    
    public static boolean validarContraseñaCorreo(String contraseñaCorreo){
        if (!contraseñaCorreo.isEmpty()&& !contraseñaCorreo.trim().equalsIgnoreCase("Contraseña correo")) {
           
            return true;    
        }
        
        return false;
    }
    
    public static boolean validarContraseñaGTI(String contraseñaGTI){
        if (!contraseñaGTI.isEmpty()&& !contraseñaGTI.trim().equalsIgnoreCase("Contraseña GTI")) {
           
            return true;    
        }
        
        return false;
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
