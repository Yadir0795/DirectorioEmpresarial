package util;

import java.awt.Color;
import javax.swing.JTextField;

/**
 *
 * @author Sofia
 */
public class ManejoPlaceHolder {
    
     public static void limpiarPlaceHolder(JTextField field, String placeholder) {
        if (field.getText().trim().equalsIgnoreCase(placeholder)) {
            field.setText("");
            field.setForeground(Color.black);
        }
    }

    // Método para establecer el placeholder si el campo está vacío
    public static void establecerPlaceHolder(JTextField field, String placeholder) {
        if (field.getText().trim().isEmpty()) {
            field.setText(placeholder);
            field.setForeground(Color.gray);
        }
    }
}
