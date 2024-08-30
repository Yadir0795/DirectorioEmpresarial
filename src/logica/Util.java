/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.awt.Color;

/**
 *
 * @author Yadir
 */
public class Util {

    //validar el nombre de la empresa 
    public static boolean validarNombre(String nombreEmpresa) {
        if (nombreEmpresa.matches("^[a-zA-Z0-9 ]*$") && !nombreEmpresa.isEmpty() && !nombreEmpresa.trim().equalsIgnoreCase("Escribe el nombre de la empresa nueva")) {
        return true;
    }

        return false;
    }
    
    //validar el nombre de la empresa 
    public static boolean validarCedula (String cedulaEmpresa){
        if (cedulaEmpresa.matches("^[0-9]*$")&& !cedulaEmpresa.isEmpty()&& cedulaEmpresa == "Escribe la cedula") {
            return true;    
        }
        return false;
        
    }
         
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
