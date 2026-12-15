package empresa;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RespaldosSQLiteTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void creaCopiaIntegraYRestauraLosDatos() {
        Path base = directorioTemporal.resolve("datos").resolve("empresas.db");
        RepositorioSQLiteEmpresas repositorio = new RepositorioSQLiteEmpresas(base);
        repositorio.agregar(empresa("123", "Original"));
        RespaldosSQLite respaldos = new RespaldosSQLite(base);
        Path copia = respaldos.crearCopiaVerificada(directorioTemporal.resolve("copia.sqlite"));

        repositorio.actualizar(empresa("123", "Actualizada"));
        respaldos.restaurar(copia);

        assertEquals("Original", new RepositorioSQLiteEmpresas(base).buscarPorCedula("123").getNombre());
        assertTrue(Files.exists(directorioTemporal.resolve("datos").resolve("respaldos")));
    }

    @Test
    void noReemplazaLaBaseCuandoLaCopiaNoEsValida() throws Exception {
        Path base = directorioTemporal.resolve("empresas.db");
        RepositorioSQLiteEmpresas repositorio = new RepositorioSQLiteEmpresas(base);
        repositorio.agregar(empresa("123", "Conservar"));
        Path copiaInvalida = directorioTemporal.resolve("copia-invalida.sqlite");
        Files.writeString(copiaInvalida, "esto no es sqlite");

        assertThrows(IllegalStateException.class, () -> new RespaldosSQLite(base).restaurar(copiaInvalida));

        assertEquals("Conservar", new RepositorioSQLiteEmpresas(base).buscarPorCedula("123").getNombre());
    }

    @Test
    void creaComoMaximoUnRespaldoAutomaticoAlDia() {
        Path base = directorioTemporal.resolve("empresas.db");
        new RepositorioSQLiteEmpresas(base).agregar(empresa("123", "Empresa"));
        RespaldosSQLite respaldos = new RespaldosSQLite(base);

        Path primeraCopia = respaldos.crearRespaldoDiarioSiCorresponde();
        Path segundaCopia = respaldos.crearRespaldoDiarioSiCorresponde();

        assertTrue(Files.isRegularFile(primeraCopia));
        assertNull(segundaCopia);
    }

    @Test
    void restaurarConservaLaBaseAnteriorEnRespaldos() {
        Path base = directorioTemporal.resolve("empresas.db");
        RepositorioSQLiteEmpresas repositorio = new RepositorioSQLiteEmpresas(base);
        repositorio.agregar(empresa("123", "Actual"));
        Path copia = new RespaldosSQLite(base).crearCopiaVerificada(
                directorioTemporal.resolve("antigua.sqlite"));

        new RespaldosSQLite(base).restaurar(copia);

        Path directorioRespaldos = directorioTemporal.resolve("respaldos");
        assertTrue(Files.isDirectory(directorioRespaldos));
        try (java.util.stream.Stream<Path> archivos = Files.list(directorioRespaldos)) {
            assertEquals(1, archivos.filter(p -> p.getFileName().toString().startsWith("antes-restaurar-")).count());
        } catch (java.io.IOException e) {
            throw new AssertionError(e);
        }
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
