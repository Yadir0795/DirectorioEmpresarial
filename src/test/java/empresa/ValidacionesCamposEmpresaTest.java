package empresa;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidacionesCamposEmpresaTest {

    @Test
    void aceptaNombreConLetrasNumerosEspaciosYPunto() {
        assertTrue(ValidacionesCamposEmpresa.validarNombre("Empresa 123 S.A."));
    }

    @Test
    void aceptaLetrasEspanolasConTildesYEnie() {
        assertTrue(ValidacionesCamposEmpresa.validarNombre("Compañía Café S.A."));
        assertTrue(ValidacionesCamposEmpresa.validarNombre("Año 2026"));
    }

    @Test
    void sigueRechazandoSimbolosFueraDelFormatoPermitido() {
        assertFalse(ValidacionesCamposEmpresa.validarNombre("ACME & Asociados"));
        assertFalse(ValidacionesCamposEmpresa.validarNombre("Empresa-123"));
    }

    @Test
    void rechazaNombreVacio() {
        assertFalse(ValidacionesCamposEmpresa.validarNombre(""));
        assertFalse(ValidacionesCamposEmpresa.validarNombre("   "));
        assertFalse(ValidacionesCamposEmpresa.validarNombre(null));
    }

    @Test
    void aceptaCedulaNumerica() {
        assertTrue(ValidacionesCamposEmpresa.validarCedula("123456789"));
    }

    @Test
    void rechazaCedulaVaciaONoNumerica() {
        assertFalse(ValidacionesCamposEmpresa.validarCedula(""));
        assertFalse(ValidacionesCamposEmpresa.validarCedula("   "));
        assertFalse(ValidacionesCamposEmpresa.validarCedula("123A"));
    }

    @Test
    void permiteCorreoOpcionalOVerificaSuFormato() {
        assertTrue(ValidacionesCamposEmpresa.validarCorreo(""));
        assertTrue(ValidacionesCamposEmpresa.validarCorreo("   "));
        assertTrue(ValidacionesCamposEmpresa.validarCorreo(null));
        assertTrue(ValidacionesCamposEmpresa.validarCorreo("contacto@example.com"));
        assertFalse(ValidacionesCamposEmpresa.validarCorreo("correo-invalido"));
    }

    @Test
    void validaLosDatosPrincipalesEnConjunto() {
        assertTrue(ValidacionesCamposEmpresa.validarDatos(
                "Empresa 123 S.A.", "123456789", "contacto@example.com"));
        assertFalse(ValidacionesCamposEmpresa.validarDatos(
                "Empresa 123 S.A.", "123456789", "correo-invalido"));
    }
}
