package empresa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositorioBinarioEmpresasTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void realizaOperacionesCrudYEvitaDuplicarCedulas() {
        RepositorioEmpresas repositorio = new RepositorioBinarioEmpresas(
                directorioTemporal.resolve("empresas.bin"));
        Empresa empresa = empresa("123", "Empresa inicial");

        assertTrue(repositorio.agregar(empresa));
        assertFalse(repositorio.agregar(empresa("123", "Duplicada")));
        assertEquals("Empresa inicial", repositorio.buscarPorCedula("123").getNombre());

        assertTrue(repositorio.actualizar(empresa("123", "Empresa actualizada")));
        assertEquals("Empresa actualizada", repositorio.buscarPorCedula("123").getNombre());
        assertFalse(repositorio.actualizar(empresa("999", "Inexistente")));

        assertTrue(repositorio.eliminarPorCedula("123"));
        assertNull(repositorio.buscarPorCedula("123"));
        assertFalse(repositorio.eliminarPorCedula("123"));
    }

    @Test
    void conservaLosRegistrosAlReabrirElArchivo() {
        Path archivo = directorioTemporal.resolve("empresas.bin");
        RepositorioEmpresas repositorio = new RepositorioBinarioEmpresas(archivo);
        repositorio.agregar(empresa("123", "Empresa guardada"));

        RepositorioEmpresas reabierto = new RepositorioBinarioEmpresas(archivo);

        assertEquals(1, reabierto.obtenerTodas().size());
        assertEquals("Empresa guardada", reabierto.buscarPorCedula("123").getNombre());
    }

    @Test
    void entregaUnaListaNoModificable() {
        RepositorioEmpresas repositorio = new RepositorioBinarioEmpresas(
                directorioTemporal.resolve("empresas.bin"));
        repositorio.agregar(empresa("123", "Empresa"));
        List<Empresa> empresas = repositorio.obtenerTodas();

        assertThrows(UnsupportedOperationException.class, () -> empresas.clear());
        assertNotNull(repositorio.buscarPorCedula("123"));
    }

    @Test
    void noInterpretaUnArchivoDanadoComoUnaListaVacia() throws IOException {
        Path archivo = directorioTemporal.resolve("empresas.bin");
        Files.write(archivo, new byte[]{1, 2, 3, 4});

        assertThrows(IllegalStateException.class, () -> new RepositorioBinarioEmpresas(archivo));
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
