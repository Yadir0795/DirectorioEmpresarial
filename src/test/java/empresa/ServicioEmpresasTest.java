package empresa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ServicioEmpresasTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void coordinaOperacionesDeAltaConsultaEdicionYEliminacion() {
        ServicioEmpresas servicio = new ServicioEmpresas(
                new RepositorioSQLiteEmpresas(directorioTemporal.resolve("empresas.db")));
        Empresa inicial = empresa("123", "Empresa inicial");

        assertTrue(servicio.agregarEmpresa(inicial));
        assertFalse(servicio.agregarEmpresa(empresa("123", "Duplicada")));
        assertTrue(servicio.verificarEmpresaPorCedula("123"));
        assertEquals("Empresa inicial", servicio.buscarEmpresaPorCedula("123").getNombre());

        assertTrue(servicio.modificarEmpresa(empresa("123", "Empresa actualizada")));
        assertEquals("Empresa actualizada", servicio.obtenerEmpresas().get(0).getNombre());
        assertFalse(servicio.modificarEmpresa(empresa("999", "Inexistente")));

        assertTrue(servicio.eliminarEmpresa("123"));
        assertFalse(servicio.verificarEmpresaPorCedula("123"));
        assertNull(servicio.buscarEmpresaPorCedula("123"));
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
