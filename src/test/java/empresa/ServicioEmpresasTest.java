package empresa;

import static empresa.ServicioEmpresas.ResultadoOperacion.COMPLETADA;
import static empresa.ServicioEmpresas.ResultadoOperacion.DATOS_INVALIDOS;
import static empresa.ServicioEmpresas.ResultadoOperacion.DUPLICADA;
import static empresa.ServicioEmpresas.ResultadoOperacion.NO_ENCONTRADA;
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
        ServicioEmpresas servicio = crearServicio("empresas.db");
        Empresa inicial = empresa("123", "Empresa inicial");

        assertEquals(COMPLETADA, servicio.agregarEmpresa(inicial));
        assertEquals(DUPLICADA, servicio.agregarEmpresa(empresa("123", "Duplicada")));
        assertTrue(servicio.verificarEmpresaPorCedula("123"));
        assertEquals("Empresa inicial", servicio.buscarEmpresaPorCedula("123").getNombre());

        assertEquals(COMPLETADA, servicio.modificarEmpresa(empresa("123", "Empresa actualizada")));
        assertEquals("Empresa actualizada", servicio.obtenerEmpresas().get(0).getNombre());
        assertEquals(NO_ENCONTRADA, servicio.modificarEmpresa(empresa("999", "Inexistente")));

        assertEquals(COMPLETADA, servicio.eliminarEmpresa("123"));
        assertFalse(servicio.verificarEmpresaPorCedula("123"));
        assertNull(servicio.buscarEmpresaPorCedula("123"));
    }

    @Test
    void rechazaDatosInvalidosSinAlterarLosRegistros() {
        ServicioEmpresas servicio = crearServicio("empresas.db");

        assertEquals(DATOS_INVALIDOS, servicio.agregarEmpresa(empresa("123", "Nombre inválido!")));
        assertEquals(DATOS_INVALIDOS, servicio.agregarEmpresa(empresa("12A", "Empresa")));
        assertEquals(DATOS_INVALIDOS, servicio.agregarEmpresa(
                new Empresa("Empresa", "456", "", "", "correo-invalido", "", "", "", "")));
        assertEquals(DATOS_INVALIDOS, servicio.agregarEmpresa(null));
        assertTrue(servicio.obtenerEmpresas().isEmpty());

        assertEquals(COMPLETADA, servicio.agregarEmpresa(empresa("789", "Empresa válida")));
        assertEquals(DATOS_INVALIDOS, servicio.modificarEmpresa(empresa("789", "Nombre inválido!")));
        assertEquals(DATOS_INVALIDOS, servicio.eliminarEmpresa("78A"));
        assertEquals("Empresa válida", servicio.buscarEmpresaPorCedula("789").getNombre());
    }

    @Test
    void permiteCorreoOpcionalYNoConfundeRegistroInexistenteConDatosInvalidos() {
        ServicioEmpresas servicio = crearServicio("empresas.db");

        assertEquals(COMPLETADA, servicio.agregarEmpresa(
                new Empresa("Empresa", "123", "", "", "", "", "", "", "")));
        assertEquals(NO_ENCONTRADA, servicio.eliminarEmpresa("999"));
        assertEquals(1, servicio.obtenerEmpresas().size());
    }

    @Test
    void normalizaEspaciosAntesDeValidarYGuardar() {
        ServicioEmpresas servicio = crearServicio("empresas.db");
        Empresa conEspacios = new Empresa(
                " Empresa válida ", " 123 ", " 111 ", "", " ", " clave ", "", "", "");

        assertEquals(COMPLETADA, servicio.agregarEmpresa(conEspacios));

        Empresa guardada = servicio.buscarEmpresaPorCedula(" 123 ");
        assertEquals("Empresa válida", guardada.getNombre());
        assertEquals("111", guardada.getTelefono1());
        assertEquals("clave", guardada.getContraseñaCorreo());
    }

    private ServicioEmpresas crearServicio(String nombreArchivo) {
        return new ServicioEmpresas(new RepositorioSQLiteEmpresas(
                directorioTemporal.resolve(nombreArchivo)));
    }

    private Empresa empresa(String cedula, String nombre) {
        return new Empresa(nombre, cedula, "", "", "", "", "", "", "");
    }
}
