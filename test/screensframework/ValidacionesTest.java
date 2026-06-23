package screensframework;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.HeadlessException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para {@link Validaciones}.
 *
 * La clase Validaciones notifica los rechazos mediante JOptionPane. Para poder
 * automatizar las pruebas sin diálogos bloqueantes, se ejecutan en modo headless
 * (java.awt.headless=true): cuando un método intenta mostrar el diálogo de
 * rechazo lanza HeadlessException, que aquí se interpreta como "entrada inválida"
 * (resultado false). Si el método retorna true, la entrada fue aceptada.
 */
@DisplayName("Validaciones - reglas de entrada del POS")
class ValidacionesTest {

    private final Validaciones v = new Validaciones();

    @BeforeAll
    static void headless() {
        System.setProperty("java.awt.headless", "true");
    }

    /** Devuelve true si el método aceptó la entrada; false si la rechazó. */
    private interface Regla { boolean run(); }

    private static boolean evaluar(Regla r) {
        try {
            return r.run();
        } catch (HeadlessException e) {
            return false;
        }
    }

    // ------- soloNumeros (defecto corregido: regex ^[0-9]*$) -------
    @Test
    @DisplayName("soloNumeros acepta solo dígitos")
    void soloNumeros_digitos() {
        assertTrue(evaluar(() -> v.soloNumeros("12345")));
    }

    @Test
    @DisplayName("soloNumeros rechaza dígitos con letras")
    void soloNumeros_conLetras() {
        assertFalse(evaluar(() -> v.soloNumeros("123A5")));
    }

    @Test
    @DisplayName("soloNumeros rechaza solo letras (regresión del bug)")
    void soloNumeros_soloLetras() {
        assertFalse(evaluar(() -> v.soloNumeros("ABCDE")));
    }

    @Test
    @DisplayName("soloNumeros acepta cadena vacía")
    void soloNumeros_vacio() {
        assertTrue(evaluar(() -> v.soloNumeros("")));
    }

    // ------- soloLetras -------
    @Test
    void soloLetras_ok() {
        assertTrue(evaluar(() -> v.soloLetras("Hola")));
    }

    @Test
    void soloLetras_conNumeros() {
        assertFalse(evaluar(() -> v.soloLetras("Hola1")));
    }

    // ------- validarVacios -------
    @Test
    void validarVacios_conTexto() {
        assertTrue(evaluar(() -> v.validarVacios("x", "CAMPO")));
    }

    @Test
    void validarVacios_vacio() {
        assertFalse(evaluar(() -> v.validarVacios("", "CAMPO")));
    }

    // ------- validarMaximo (min=2, max=20) -------
    @Test
    void validarMaximo_dentroDeRango() {
        assertTrue(evaluar(() -> v.validarMaximo("ab", "CAMPO", 20, 2)));
    }

    @Test
    void validarMaximo_porDebajoDelMinimo() {
        assertFalse(evaluar(() -> v.validarMaximo("a", "CAMPO", 20, 2)));
    }

    // ------- validarCorreo -------
    @Test
    void validarCorreo_valido() {
        assertTrue(evaluar(() -> v.validarCorreo("test@mail.com")));
    }

    @Test
    void validarCorreo_invalido() {
        assertFalse(evaluar(() -> v.validarCorreo("test@@mail")));
    }

    // ------- validaPassword -------
    @Test
    void validaPassword_iguales() {
        assertTrue(evaluar(() -> v.validaPassword("abc", "abc")));
    }

    @Test
    void validaPassword_distintas() {
        assertFalse(evaluar(() -> v.validaPassword("abc", "xyz")));
    }
}
