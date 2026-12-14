package empresa;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
 *
 * @author Yadir
 */
public class GestorEmpresas {

    private static RepositorioEmpresas repositorio;

    // Inicializacion del archivo
    public static void inicializarGestor(String nombreArchivo) {
        Path archivoLegado = Path.of(System.getProperty("user.dir"), nombreArchivo);
        Path archivoBaseDatos = Path.of(
                System.getProperty("user.home"), ".directorio-empresarial", "empresas.db");
        RepositorioSQLiteEmpresas repositorioSQLite = new RepositorioSQLiteEmpresas(archivoBaseDatos);

        if (Files.exists(archivoLegado) && !repositorioSQLite.importacionBinariaRealizada()) {
            RepositorioEmpresas repositorioLegado = new RepositorioBinarioEmpresas(archivoLegado);
            repositorioSQLite.importarDatosLegados(repositorioLegado.obtenerTodas());
        }

        repositorio = repositorioSQLite;
    }

    // Agregar una nueva empresa
    public static boolean agregarEmpresa(Empresa empresa) {
        return obtenerRepositorio().agregar(empresa);
    }

    // Buscar una empresa por cédula
    public static boolean verificarEmpresaPorCedula(String cedula) {
        return buscarEmpresaPorCedula(cedula) != null;
    }

    // Buscar una empresa por cédula
    public static Empresa buscarEmpresaPorCedula(String cedula) {
        return obtenerRepositorio().buscarPorCedula(cedula);
    }

    // Modificar una empresa existente
    public static boolean modificarEmpresa(Empresa empresaModificada) {
        return obtenerRepositorio().actualizar(empresaModificada);
    }

    // Eliminar una empresa por cédula
    public static boolean eliminarEmpresa(String cedula) {
        return obtenerRepositorio().eliminarPorCedula(cedula);
    }

    // Obtener todas las empresas
    public static List<Empresa> obtenerEmpresas() {
        return obtenerRepositorio().obtenerTodas();
    }

    private static RepositorioEmpresas obtenerRepositorio() {
        if (repositorio == null) {
            throw new IllegalStateException("El gestor de empresas todavía no fue inicializado.");
        }
        return repositorio;
    }
}
