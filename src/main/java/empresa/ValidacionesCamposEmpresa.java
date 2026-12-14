package empresa;

/**
 *
 * @author Yadir
 */
public class ValidacionesCamposEmpresa {

    // Validar el nombre de la empresa 
    public static boolean validarNombre(String nombreEmpresa) {
        String valor = normalizar(nombreEmpresa);
        return !valor.isEmpty() && valor.matches("^[\\p{L}\\p{M}0-9 .]*$");
    }

// Validar la cédula de la empresa
    public static boolean validarCedula(String cedulaEmpresa) {
        String valor = normalizar(cedulaEmpresa);
        return !valor.isEmpty() && valor.matches("^[0-9]*$");
    }

// Validar el correo de la empresa
    public static boolean validarCorreo(String correo) {
        String valor = normalizar(correo);
        return valor.isEmpty() || valor.matches("^[\\w.%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    // Validar todos los datos 
    public static boolean validarDatos(String nombreEmpresa, String cedulaEmpresa, String correo) {
        return validarNombre(nombreEmpresa)
                && validarCedula(cedulaEmpresa)
                && validarCorreo(correo);
    }

    private static String normalizar(String valor) {
        return valor == null ? "" : valor.trim();
    }

}
