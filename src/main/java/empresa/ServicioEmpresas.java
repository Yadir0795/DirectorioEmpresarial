package empresa;

import java.util.List;
import java.util.Objects;

/** Coordina las operaciones de aplicación disponibles para las empresas. */
public class ServicioEmpresas {

    private final RepositorioEmpresas repositorio;

    public ServicioEmpresas(RepositorioEmpresas repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "repositorio");
    }

    public List<Empresa> obtenerEmpresas() {
        return repositorio.obtenerTodas();
    }

    public Empresa buscarEmpresaPorCedula(String cedula) {
        return repositorio.buscarPorCedula(cedula);
    }

    public boolean verificarEmpresaPorCedula(String cedula) {
        return buscarEmpresaPorCedula(cedula) != null;
    }

    public boolean agregarEmpresa(Empresa empresa) {
        return repositorio.agregar(empresa);
    }

    public boolean modificarEmpresa(Empresa empresa) {
        return repositorio.actualizar(empresa);
    }

    public boolean eliminarEmpresa(String cedula) {
        return repositorio.eliminarPorCedula(cedula);
    }
}
