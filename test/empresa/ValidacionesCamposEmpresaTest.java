package empresa;

import javax.swing.JTextField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidacionesCamposEmpresaTest {

    private final JTextField correoField = new JTextField();

    @Test
    void aceptaNombreConLetrasNumerosEspaciosYPunto() {
        assertTrue(ValidacionesCamposEmpresa.validarNombre("Empresa 123 S.A."));
    }

    @Test
    void rechazaNombreVacio() {
        assertFalse(ValidacionesCamposEmpresa.validarNombre(""));
    }

    @Test
    void aceptaCedulaNumerica() {
        assertTrue(ValidacionesCamposEmpresa.validarCedula("123456789"));
    }

    @Test
    void rechazaCedulaVaciaONoNumerica() {
        assertFalse(ValidacionesCamposEmpresa.validarCedula(""));
        assertFalse(ValidacionesCamposEmpresa.validarCedula("123A"));
    }

    @Test
    void permiteCorreoOpcionalOVerificaSuFormato() {
        assertTrue(ValidacionesCamposEmpresa.validarCorreo(correoField, ""));
        assertTrue(ValidacionesCamposEmpresa.validarCorreo(correoField, "contacto@example.com"));
        assertFalse(ValidacionesCamposEmpresa.validarCorreo(correoField, "correo-invalido"));
    }

    @Test
    void validaLosDatosPrincipalesEnConjunto() {
        assertTrue(ValidacionesCamposEmpresa.validarDatos(
                "Empresa 123 S.A.", "123456789", correoField, "contacto@example.com"));
        assertFalse(ValidacionesCamposEmpresa.validarDatos(
                "Empresa 123 S.A.", "123456789", correoField, "correo-invalido"));
    }
}
