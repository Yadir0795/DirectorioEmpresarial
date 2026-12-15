package empresa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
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

        Path directorioRespaldos = archivoBaseDatos.getParent().resolve("respaldos");
        try (Stream<Path> archivos = Files.list(directorioRespaldos)) {
            List<Path> respaldos = archivos.filter(path -> path.getFileName().toString().endsWith(".sqlite"))
                    .collect(Collectors.toList());
            assertEquals(1, respaldos.size());
            RepositorioEmpresas estadoPrevio = new RepositorioSQLiteEmpresas(respaldos.get(0));
            assertEquals(1, estadoPrevio.obtenerTodas().size());
            assertNull(estadoPrevio.buscarPorCedula("456"));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
