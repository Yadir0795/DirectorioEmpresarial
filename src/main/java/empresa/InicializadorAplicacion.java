package empresa;

import java.nio.file.Files;
import java.nio.file.Path;

/** Construye los servicios de la aplicación e importa los datos legados si existen. */
public final class InicializadorAplicacion {

    private InicializadorAplicacion() {
    }

    public static ServicioEmpresas crearServicioEmpresas() {
        Path archivoLegado = Path.of(System.getProperty("user.dir"), "datosEmpresas.bin");
        Path archivoBaseDatos = Path.of(
                System.getProperty("user.home"), ".directorio-empresarial", "empresas.db");
        return crearServicioEmpresas(archivoLegado, archivoBaseDatos);
    }

    static ServicioEmpresas crearServicioEmpresas(Path archivoLegado, Path archivoBaseDatos) {
        new RespaldosSQLite(archivoBaseDatos).crearRespaldoDiarioSiCorresponde();
        RepositorioSQLiteEmpresas repositorioSQLite = new RepositorioSQLiteEmpresas(archivoBaseDatos);

        if (Files.exists(archivoLegado) && !repositorioSQLite.importacionBinariaRealizada()) {
            RepositorioEmpresas repositorioLegado = new RepositorioBinarioEmpresas(archivoLegado);
            repositorioSQLite.importarDatosLegados(repositorioLegado.obtenerTodas());
        }

        return new ServicioEmpresas(repositorioSQLite);
    }
}
