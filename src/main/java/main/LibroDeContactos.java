package main;

import gui.PantallaPrincipal;
import javax.swing.SwingUtilities;

/**
 *
 * @author Yadir
 */
public class LibroDeContactos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) { //llamada inicial 
        SwingUtilities.invokeLater(() -> {
            PantallaPrincipal pantallaPrincipal = new PantallaPrincipal();
            pantallaPrincipal.setLocationRelativeTo(null);
            pantallaPrincipal.setVisible(true);
        });
        
    }

}
