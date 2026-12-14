package empresa;

import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class InicializadorAplicacionTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void importaElArchivoAnteriorAlDirectorioLocalDeDatosYNoLoReimporta() {
        Path archivoLegado = directorioTemporal.resolve("datosEmpresas.bin");
        Path archivoBaseDatos = directorioTemporal.resolve("datos").resolve("empresas.db");

        RepositorioEmpresas binario = new RepositorioBinarioEmpresas(archivoLegado);
        binario.agregar(empresa("123", "Empresa anterior"));

        ServicioEmpresas servicio = InicializadorAplicacion.crearServicioEmpresas(
                archivoLegado, archivoBaseDatos);
        assertEquals("Empresa anterior", servicio.buscarEmpresaPorCedula("123").getNombre());

        new RepositorioBinarioEmpresas(archivoLegado).agregar(empresa("456", "Registro posterior"));
        ServicioEmpresas servicioReiniciado = InicializadorAplicacion.crearServicioEmpresas(
                archivoLegado, archivoBaseDatos);

        assertEquals(1, servicioReiniciado.obtenerEmpresas().size());
        assertNull(servicioReiniciado.buscarEmpresaPorCedula("456"));
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
