package empresa;

import java.util.List;
import java.util.Objects;

/** Coordina las operaciones de aplicación disponibles para las empresas. */
public class ServicioEmpresas {

    public enum ResultadoOperacion {
        COMPLETADA,
        DUPLICADA,
        DATOS_INVALIDOS,
        NO_ENCONTRADA
    }

    private final RepositorioEmpresas repositorio;

    public ServicioEmpresas(RepositorioEmpresas repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "repositorio");
    }

    public List<Empresa> obtenerEmpresas() {
        return repositorio.obtenerTodas();
    }

    public Empresa buscarEmpresaPorCedula(String cedula) {
        return repositorio.buscarPorCedula(texto(cedula).trim());
    }

    public boolean verificarEmpresaPorCedula(String cedula) {
        return buscarEmpresaPorCedula(cedula) != null;
    }

    public ResultadoOperacion agregarEmpresa(Empresa empresa) {
        Empresa empresaNormalizada = normalizar(empresa);
        if (!datosValidos(empresaNormalizada)) {
            return ResultadoOperacion.DATOS_INVALIDOS;
        }
        return repositorio.agregar(empresaNormalizada)
                ? ResultadoOperacion.COMPLETADA
                : ResultadoOperacion.DUPLICADA;
    }

    public ResultadoOperacion modificarEmpresa(Empresa empresa) {
        Empresa empresaNormalizada = normalizar(empresa);
        if (!datosValidos(empresaNormalizada)) {
            return ResultadoOperacion.DATOS_INVALIDOS;
        }
        return repositorio.actualizar(empresaNormalizada)
                ? ResultadoOperacion.COMPLETADA
                : ResultadoOperacion.NO_ENCONTRADA;
    }

    public ResultadoOperacion eliminarEmpresa(String cedula) {
        String cedulaNormalizada = texto(cedula).trim();
        if (!ValidacionesCamposEmpresa.validarCedula(cedulaNormalizada)) {
            return ResultadoOperacion.DATOS_INVALIDOS;
        }
        return repositorio.eliminarPorCedula(cedulaNormalizada)
                ? ResultadoOperacion.COMPLETADA
                : ResultadoOperacion.NO_ENCONTRADA;
    }

    private Empresa normalizar(Empresa empresa) {
        if (empresa == null) {
            return null;
        }
        return new Empresa(
                texto(empresa.getNombre()).trim(),
                texto(empresa.getCedula()).trim(),
                texto(empresa.getTelefono1()).trim(),
                texto(empresa.getTelefono2()).trim(),
                texto(empresa.getCorreo()).trim(),
                texto(empresa.getContraseñaCorreo()).trim(),
                texto(empresa.getContraseñaGTI()).trim(),
                texto(empresa.getContraseñaATV()).trim(),
                texto(empresa.getContraseñaPlanilla()).trim());
    }

    private String texto(String valor) {
        return valor == null ? "" : valor;
    }

    private boolean datosValidos(Empresa empresa) {
        return empresa != null
                && ValidacionesCamposEmpresa.validarDatos(
                        empresa.getNombre(), empresa.getCedula(), empresa.getCorreo());
    }
}
