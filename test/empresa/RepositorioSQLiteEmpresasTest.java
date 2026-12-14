package empresa;

import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositorioSQLiteEmpresasTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void realizaOperacionesCrudYConservaLosCamposDeLaEmpresa() {
        RepositorioEmpresas repositorio = new RepositorioSQLiteEmpresas(
                directorioTemporal.resolve("ruta con espacios").resolve("empresas.db"));
        Empresa empresa = empresa("123", "Empresa inicial");

        assertTrue(repositorio.agregar(empresa));
        assertFalse(repositorio.agregar(empresa("123", "Duplicada")));
        assertEquals("Contraseña correo", repositorio.buscarPorCedula("123").getContraseñaCorreo());

        assertTrue(repositorio.actualizar(empresa("123", "Empresa actualizada")));
        assertEquals("Empresa actualizada", repositorio.buscarPorCedula("123").getNombre());
        assertFalse(repositorio.actualizar(empresa("999", "Inexistente")));

        assertTrue(repositorio.eliminarPorCedula("123"));
        assertNull(repositorio.buscarPorCedula("123"));
        assertFalse(repositorio.eliminarPorCedula("123"));
    }

    @Test
    void conservaLosRegistrosAlReabrirLaBase() {
        Path archivo = directorioTemporal.resolve("empresas.db");
        RepositorioSQLiteEmpresas repositorio = new RepositorioSQLiteEmpresas(archivo);
        repositorio.agregar(empresa("123", "Empresa guardada"));

        RepositorioEmpresas reabierto = new RepositorioSQLiteEmpresas(archivo);

        assertEquals(1, reabierto.obtenerTodas().size());
        assertEquals("Empresa guardada", reabierto.buscarPorCedula("123").getNombre());
    }

    @Test
    void noPermiteModificarLaListaDevuelta() {
        RepositorioEmpresas repositorio = new RepositorioSQLiteEmpresas(
                directorioTemporal.resolve("empresas.db"));
        repositorio.agregar(empresa("123", "Empresa"));
        List<Empresa> empresas = repositorio.obtenerTodas();

        assertThrows(UnsupportedOperationException.class, empresas::clear);
        assertEquals(1, repositorio.obtenerTodas().size());
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "Contraseña correo", "", "", "");
    }
}
