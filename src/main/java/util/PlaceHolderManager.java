package util;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JTextField;

public class PlaceHolderManager {

    private final Map<JTextField, String> placeholders = new HashMap<>();

    // Registrar un campo con su placeholder
    public void registrar(JTextField field, String placeholder) {
        placeholders.put(field, placeholder);
        // Establecer inicialmente el placeholder si el campo está vacío
        if (field.getText().trim().isEmpty()) {
            field.setText(placeholder);
            field.setForeground(Color.GRAY);
        }

        // Agregar listener para manejar el focus
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                actualizarPlaceholders(field);
            }
        });
    }

    /** Devuelve el valor introducido o una cadena vacía si aún se muestra el placeholder. */
    public String obtenerValor(JTextField field) {
        String valor = field.getText().trim();
        String placeholder = placeholders.get(field);
        if (placeholder != null && valor.equalsIgnoreCase(placeholder)) {
            return "";
        }
        return valor;
    }

    // Limpia el placeholder del campo que tiene foco y establece los de los demás
    private void actualizarPlaceholders(JTextField focusedField) {
        for (Map.Entry<JTextField, String> entry : placeholders.entrySet()) {
            JTextField field = entry.getKey();
            String placeholder = entry.getValue();

            if (field.equals(focusedField)) {
                // Limpiar placeholder si coincide con el texto actual
                if (field.getText().trim().equalsIgnoreCase(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            } else {
                // Establecer placeholder si está vacío
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(Color.GRAY);
                }
            }
        }
    }
}
