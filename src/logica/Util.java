package logica;

import java.awt.Color;
import javax.swing.JTextField;

/**
 *
 * @author Yadir
 */
public class Util {

    // Validar el nombre de la empresa 
    public static boolean validarNombre(String nombreEmpresa) {
        if (nombreEmpresa.matches("^[a-zA-Z0-9 .]*$") && !nombreEmpresa.isEmpty() && !nombreEmpresa.trim().equalsIgnoreCase("Escribe el nombre de la empresa nueva")) {
            return true;
        }
        return false;
    }

// Validar la cédula de la empresa
    public static boolean validarCedula(String cedulaEmpresa) {
        if (cedulaEmpresa.matches("^[0-9]*$") && !cedulaEmpresa.isEmpty() && !cedulaEmpresa.trim().equalsIgnoreCase("Escribe la cedula")) {
            return true;
        }
        return false;
    }

// Validar el correo de la empresa
    public static boolean validarCorreo(JTextField fieldCorreo, String correo) {
        if (correo.isEmpty() || correo.trim().equalsIgnoreCase("Escribe el correo de la empresa")) {
            //fieldCorreo.setText("Escribe el correo de la empresa");
            //fieldCorreo.setForeground(Color.gray); // No es campo obligatorio
            return true;
            
        } else if (!correo.matches("^[\\w.%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            //fieldCorreo.setText("Correo inválido. Por favor, ingresa un correo válido.");
            //fieldCorreo.setForeground(Color.red); // Correo inválido
            return false;
        }
        return true; // Correo válido
    }

    // Validar todos los datos 
    public static boolean validarDatos(String nombreEmpresa, String cedulaEmpresa, JTextField fieldCorreo, String correo) {
        if (!validarNombre(nombreEmpresa)) {
            return false;
        }
        if (!validarCedula(cedulaEmpresa)) {
            return false;
        }
        if (!validarCorreo(fieldCorreo, correo)) {
            return false; // Retornar false si el correo es inválido
        }
        return true; // Todos los datos son válidos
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
