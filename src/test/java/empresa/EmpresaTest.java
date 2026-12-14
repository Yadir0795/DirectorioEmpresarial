package empresa;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EmpresaTest {

    @Test
    void toStringNoIncluyeContrasenas() {
        Empresa empresa = new Empresa(
                "Acme", "123", "111", "222", "contacto@acme.test",
                "clave-correo", "clave-gti", "clave-atv", "clave-planilla");

        String representacion = empresa.toString();

        assertTrue(representacion.contains("Acme"));
        assertTrue(representacion.contains("123"));
        assertFalse(representacion.contains("clave-correo"));
        assertFalse(representacion.contains("clave-gti"));
        assertFalse(representacion.contains("clave-atv"));
        assertFalse(representacion.contains("clave-planilla"));
    }
}
