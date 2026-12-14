package empresa;

import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GestorEmpresasMigracionTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void importaElArchivoAnteriorAlDirectorioLocalDeDatosYNoLoReimporta() {
        String userHomeOriginal = System.getProperty("user.home");
        String userDirOriginal = System.getProperty("user.dir");
        Path archivoLegado = directorioTemporal.resolve("datosEmpresas.bin");

        try {
            System.setProperty("user.home", directorioTemporal.toString());
            System.setProperty("user.dir", directorioTemporal.toString());

            RepositorioEmpresas binario = new RepositorioBinarioEmpresas(archivoLegado);
            binario.agregar(empresa("123", "Empresa anterior"));

            GestorEmpresas.inicializarGestor("datosEmpresas.bin");
            assertEquals("Empresa anterior", GestorEmpresas.buscarEmpresaPorCedula("123").getNombre());

            new RepositorioBinarioEmpresas(archivoLegado).agregar(empresa("456", "Registro posterior"));
            GestorEmpresas.inicializarGestor("datosEmpresas.bin");

            assertEquals(1, GestorEmpresas.obtenerEmpresas().size());
            assertNull(GestorEmpresas.buscarEmpresaPorCedula("456"));
        } finally {
            System.setProperty("user.home", userHomeOriginal);
            System.setProperty("user.dir", userDirOriginal);
        }
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
