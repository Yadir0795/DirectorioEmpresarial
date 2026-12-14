package empresa;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Implementación local del repositorio de empresas sobre SQLite. */
public class RepositorioSQLiteEmpresas implements RepositorioEmpresas {

    private static final String SELECT_COLUMNAS =
            "SELECT cedula, nombre, telefono1, telefono2, correo, "
            + "contrasena_correo, contrasena_gti, contrasena_atv, contrasena_planilla ";

    private final String urlConexion;

    public RepositorioSQLiteEmpresas(Path archivoBaseDatos) {
        Path ruta = Objects.requireNonNull(archivoBaseDatos, "archivoBaseDatos").toAbsolutePath();
        try {
            Files.createDirectories(ruta.getParent());
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo crear el directorio de la base de datos: " + ruta, e);
        }
        this.urlConexion = "jdbc:sqlite:" + ruta;
        inicializarEsquema();
    }

    @Override
    public List<Empresa> obtenerTodas() {
        String sql = SELECT_COLUMNAS + "FROM empresa ORDER BY rowid";
        try (Connection conexion = conectar();
             Statement consulta = conexion.createStatement();
             ResultSet resultados = consulta.executeQuery(sql)) {
            List<Empresa> empresas = new ArrayList<>();
            while (resultados.next()) {
                empresas.add(mapear(resultados));
            }
            return Collections.unmodifiableList(empresas);
        } catch (SQLException e) {
            throw errorPersistencia("consultar las empresas", e);
        }
    }

    @Override
    public Empresa buscarPorCedula(String cedula) {
        String sql = SELECT_COLUMNAS + "FROM empresa WHERE cedula = ?";
        try (Connection conexion = conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {
            consulta.setString(1, cedula);
            try (ResultSet resultado = consulta.executeQuery()) {
                return resultado.next() ? mapear(resultado) : null;
            }
        } catch (SQLException e) {
            throw errorPersistencia("buscar una empresa", e);
        }
    }

    @Override
    public boolean agregar(Empresa empresa) {
        Objects.requireNonNull(empresa, "empresa");
        String sql = "INSERT INTO empresa (cedula, nombre, telefono1, telefono2, correo, "
                + "contrasena_correo, contrasena_gti, contrasena_atv, contrasena_planilla) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = conectar();
             PreparedStatement insercion = conexion.prepareStatement(sql)) {
            asignarCampos(insercion, empresa);
            insercion.executeUpdate();
            return true;
        } catch (SQLException e) {
            if (e.getErrorCode() == 19 && buscarPorCedula(empresa.getCedula()) != null) {
                return false;
            }
            throw errorPersistencia("agregar una empresa", e);
        }
    }

    @Override
    public boolean actualizar(Empresa empresa) {
        Objects.requireNonNull(empresa, "empresa");
        String sql = "UPDATE empresa SET nombre = ?, telefono1 = ?, telefono2 = ?, correo = ?, "
                + "contrasena_correo = ?, contrasena_gti = ?, contrasena_atv = ?, "
                + "contrasena_planilla = ? WHERE cedula = ?";
        try (Connection conexion = conectar();
             PreparedStatement actualizacion = conexion.prepareStatement(sql)) {
            actualizacion.setString(1, empresa.getNombre());
            actualizacion.setString(2, empresa.getTelefono1());
            actualizacion.setString(3, empresa.getTelefono2());
            actualizacion.setString(4, empresa.getCorreo());
            actualizacion.setString(5, empresa.getContraseñaCorreo());
            actualizacion.setString(6, empresa.getContraseñaGTI());
            actualizacion.setString(7, empresa.getContraseñaATV());
            actualizacion.setString(8, empresa.getContraseñaPlanilla());
            actualizacion.setString(9, empresa.getCedula());
            return actualizacion.executeUpdate() == 1;
        } catch (SQLException e) {
            throw errorPersistencia("actualizar una empresa", e);
        }
    }

    @Override
    public boolean eliminarPorCedula(String cedula) {
        String sql = "DELETE FROM empresa WHERE cedula = ?";
        try (Connection conexion = conectar();
             PreparedStatement eliminacion = conexion.prepareStatement(sql)) {
            eliminacion.setString(1, cedula);
            return eliminacion.executeUpdate() == 1;
        } catch (SQLException e) {
            throw errorPersistencia("eliminar una empresa", e);
        }
    }

    private void inicializarEsquema() {
        String sql = "CREATE TABLE IF NOT EXISTS empresa ("
                + "cedula TEXT PRIMARY KEY NOT NULL, "
                + "nombre TEXT NOT NULL, "
                + "telefono1 TEXT NOT NULL DEFAULT '', "
                + "telefono2 TEXT NOT NULL DEFAULT '', "
                + "correo TEXT NOT NULL DEFAULT '', "
                + "contrasena_correo TEXT NOT NULL DEFAULT '', "
                + "contrasena_gti TEXT NOT NULL DEFAULT '', "
                + "contrasena_atv TEXT NOT NULL DEFAULT '', "
                + "contrasena_planilla TEXT NOT NULL DEFAULT ''"
                + ")";
        try (Connection conexion = conectar(); Statement sentencia = conexion.createStatement()) {
            sentencia.execute(sql);
        } catch (SQLException e) {
            throw errorPersistencia("inicializar el esquema SQLite", e);
        }
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(urlConexion);
    }

    private void asignarCampos(PreparedStatement sentencia, Empresa empresa) throws SQLException {
        sentencia.setString(1, empresa.getCedula());
        sentencia.setString(2, empresa.getNombre());
        sentencia.setString(3, empresa.getTelefono1());
        sentencia.setString(4, empresa.getTelefono2());
        sentencia.setString(5, empresa.getCorreo());
        sentencia.setString(6, empresa.getContraseñaCorreo());
        sentencia.setString(7, empresa.getContraseñaGTI());
        sentencia.setString(8, empresa.getContraseñaATV());
        sentencia.setString(9, empresa.getContraseñaPlanilla());
    }

    private Empresa mapear(ResultSet resultado) throws SQLException {
        return new Empresa(
                resultado.getString("nombre"),
                resultado.getString("cedula"),
                resultado.getString("telefono1"),
                resultado.getString("telefono2"),
                resultado.getString("correo"),
                resultado.getString("contrasena_correo"),
                resultado.getString("contrasena_gti"),
                resultado.getString("contrasena_atv"),
                resultado.getString("contrasena_planilla"));
    }

    private IllegalStateException errorPersistencia(String operacion, SQLException causa) {
        return new IllegalStateException("No se pudo " + operacion + " en la base de datos SQLite.", causa);
    }
}
