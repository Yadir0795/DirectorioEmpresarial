package main;

import gui.PantallaPrincipal;
import empresa.InicializadorAplicacion;
import empresa.ServicioEmpresas;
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
        ServicioEmpresas servicioEmpresas;
        try {
            servicioEmpresas = InicializadorAplicacion.crearServicioEmpresas();
        } catch (RuntimeException error) {
            SwingUtilities.invokeLater(() -> javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "No se pudo inicializar el almacenamiento de empresas: " + error.getMessage(),
                    "Error de almacenamiento",
                    javax.swing.JOptionPane.ERROR_MESSAGE));
            return;
        }

        SwingUtilities.invokeLater(() -> {
            PantallaPrincipal pantallaPrincipal = new PantallaPrincipal(servicioEmpresas);
            pantallaPrincipal.setLocationRelativeTo(null);
            pantallaPrincipal.setVisible(true);
        });
        
    }

}
