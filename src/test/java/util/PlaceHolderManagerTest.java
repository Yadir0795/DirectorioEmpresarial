package util;

import javax.swing.JTextField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlaceHolderManagerTest {

    @Test
    void devuelveVacioCuandoElCampoMuestraElPlaceholder() {
        JTextField campo = new JTextField();
        PlaceHolderManager manager = new PlaceHolderManager();
        manager.registrar(campo, "Escribe un valor");

        assertEquals("", manager.obtenerValor(campo));
    }

    @Test
    void devuelveElTextoDelUsuarioSinEspaciosLaterales() {
        JTextField campo = new JTextField("  dato  ");
        PlaceHolderManager manager = new PlaceHolderManager();
        manager.registrar(campo, "Escribe un valor");

        assertEquals("dato", manager.obtenerValor(campo));
    }
}
