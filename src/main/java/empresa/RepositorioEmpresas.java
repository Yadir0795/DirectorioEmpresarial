package empresa;

import java.util.List;

/** Define las operaciones de almacenamiento disponibles para las empresas. */
public interface RepositorioEmpresas {

    List<Empresa> obtenerTodas();

    Empresa buscarPorCedula(String cedula);

    boolean agregar(Empresa empresa);

    boolean actualizar(Empresa empresa);

    boolean eliminarPorCedula(String cedula);
}
