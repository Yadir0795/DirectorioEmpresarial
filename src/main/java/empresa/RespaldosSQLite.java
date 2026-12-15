package empresa;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Stream;

/** Crea y restaura copias autocontenidas de una base SQLite local. */
public final class RespaldosSQLite {

    private static final int MAXIMO_RESPALDOS = 14;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    private final Path archivoBaseDatos;
    private final Path directorioRespaldos;

    public RespaldosSQLite(Path archivoBaseDatos) {
        this.archivoBaseDatos = Objects.requireNonNull(archivoBaseDatos, "archivoBaseDatos")
                .toAbsolutePath().normalize();
        this.directorioRespaldos = this.archivoBaseDatos.getParent().resolve("respaldos");
    }

    /**
     * Genera como máximo una copia por día y conserva las catorce más recientes.
     * Debe llamarse al iniciar la aplicación, antes de abrir ventanas.
     */
    public Path crearRespaldoDiarioSiCorresponde() {
        if (!Files.isRegularFile(archivoBaseDatos) || tamanoSeguro(archivoBaseDatos) == 0) {
            return null;
        }
        try {
            Files.createDirectories(directorioRespaldos);
            LocalDate hoy = LocalDate.now();
            try (Stream<Path> archivos = Files.list(directorioRespaldos)) {
                boolean yaExiste = archivos
                        .filter(Files::isRegularFile)
                        .map(path -> path.getFileName().toString())
                        .anyMatch(nombre -> nombre.startsWith("empresas-" + hoy.toString())
                                && nombre.endsWith(".sqlite"));
                if (yaExiste) {
                    return null;
                }
            }
            Path respaldo = crearCopiaVerificada(directorioRespaldos.resolve(
                    "empresas-" + hoy + "-" + LocalDateTime.now().format(FORMATO_FECHA) + ".sqlite"));
            depurarRespaldosAntiguos();
            return respaldo;
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo crear el directorio de respaldos.", e);
        }
    }

    /** Crea una copia consistente usando el mecanismo de respaldo de SQLite. */
    public Path crearCopiaVerificada(Path destino) {
        Path rutaDestino = Objects.requireNonNull(destino, "destino").toAbsolutePath().normalize();
        if (rutaDestino.equals(archivoBaseDatos)) {
            throw new IllegalArgumentException("El respaldo no puede reemplazar la base de datos activa.");
        }
        try {
            Files.createDirectories(rutaDestino.getParent());
            Files.deleteIfExists(rutaDestino);
            try (Connection conexion = conectar(archivoBaseDatos);
                 PreparedStatement respaldo = conexion.prepareStatement("VACUUM INTO ?")) {
                respaldo.setString(1, rutaDestino.toString());
                respaldo.execute();
            }
            verificarIntegridad(rutaDestino);
            return rutaDestino;
        } catch (SQLException | IOException | RuntimeException e) {
            try {
                Files.deleteIfExists(rutaDestino);
            } catch (IOException limpieza) {
                e.addSuppressed(limpieza);
            }
            throw new IllegalStateException("No se pudo crear una copia válida de la base de datos.", e);
        }
    }

    /**
     * Restaura una copia validada. Si ya hay una base, primero guarda una copia
     * de seguridad de su estado actual para permitir deshacer la restauración.
     */
    public void restaurar(Path archivoRespaldo) {
        Path origen = Objects.requireNonNull(archivoRespaldo, "archivoRespaldo").toAbsolutePath().normalize();
        if (origen.equals(archivoBaseDatos)) {
            throw new IllegalArgumentException("El archivo de respaldo debe ser distinto de la base activa.");
        }
        Path temporal = null;
        try {
            verificarIntegridad(origen);
            Files.createDirectories(archivoBaseDatos.getParent());
            if (Files.isRegularFile(archivoBaseDatos) && tamanoSeguro(archivoBaseDatos) > 0) {
                Files.createDirectories(directorioRespaldos);
                crearCopiaVerificada(directorioRespaldos.resolve(
                        "antes-restaurar-" + LocalDateTime.now().format(FORMATO_FECHA) + ".sqlite"));
            }
            temporal = Files.createTempFile(archivoBaseDatos.getParent(), "empresas-restauracion-", ".sqlite");
            Files.copy(origen, temporal, StandardCopyOption.REPLACE_EXISTING);
            verificarIntegridad(temporal);
            moverReemplazando(temporal, archivoBaseDatos);
        } catch (SQLException | IOException e) {
            throw new IllegalStateException("No se pudo restaurar la copia de seguridad.", e);
        } finally {
            if (temporal != null) {
                try {
                    Files.deleteIfExists(temporal);
                } catch (IOException ignored) {
                    // Un temporal sobrante no afecta a la base activa.
                }
            }
        }
    }

    private void depurarRespaldosAntiguos() throws IOException {
        try (Stream<Path> archivos = Files.list(directorioRespaldos)) {
            Path[] respaldos = archivos
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        String nombre = path.getFileName().toString();
                        return nombre.endsWith(".sqlite")
                                && (nombre.startsWith("empresas-") || nombre.startsWith("antes-restaurar-"));
                    })
                    .sorted(Comparator.comparingLong(RespaldosSQLite::ultimaModificacion).reversed())
                    .skip(MAXIMO_RESPALDOS)
                    .toArray(Path[]::new);
            for (Path respaldo : respaldos) {
                Files.deleteIfExists(respaldo);
            }
        }
    }

    private static void verificarIntegridad(Path archivo) throws SQLException {
        if (!Files.isRegularFile(archivo)) {
            throw new IllegalStateException("No existe el archivo de respaldo: " + archivo);
        }
        try (Connection conexion = conectar(archivo);
             Statement consulta = conexion.createStatement();
             ResultSet resultado = consulta.executeQuery("PRAGMA integrity_check")) {
            if (!resultado.next() || !"ok".equalsIgnoreCase(resultado.getString(1))) {
                throw new IllegalStateException("La copia SQLite no superó la comprobación de integridad: " + archivo);
            }
        }
    }

    private static Connection conectar(Path archivo) throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:" + archivo);
    }

    private static long tamanoSeguro(Path archivo) {
        try {
            return Files.size(archivo);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo consultar el tamaño de la base de datos.", e);
        }
    }

    private static long ultimaModificacion(Path archivo) {
        try {
            return Files.getLastModifiedTime(archivo).toMillis();
        } catch (IOException e) {
            return Long.MIN_VALUE;
        }
    }

    private static void moverReemplazando(Path origen, Path destino) throws IOException {
        try {
            Files.move(origen, destino, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(origen, destino, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
