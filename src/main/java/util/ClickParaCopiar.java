package util;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class ClickParaCopiar {

    /**
     * Activa el comportamiento de copiar al portapapeles al hacer click
     * en un JTextField no editable.
     *
     * @param field JTextField que se desea copiar al hacer click
     */
    public static void activar(JTextField field) {
        field.setEditable(false); // Asegurarse de que no se pueda editar
        field.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String texto = field.getText().trim();
                if (!texto.isEmpty()) { // Solo copiar si no está vacío
                    StringSelection seleccion = new StringSelection(texto);
                    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion, null);

                    // Siempre mostrar el mensaje
                    JOptionPane.showMessageDialog(null, "Texto copiado al portapapeles");
                }
            }
        });
    }
}
