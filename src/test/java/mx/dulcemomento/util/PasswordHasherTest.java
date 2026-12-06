package mx.dulcemomento.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PasswordHasherTest {

    @Test
    void laContrasenaCorrectaSeVerifica() {
        String guardado = PasswordHasher.hash("helado-2026".toCharArray());
        assertTrue(PasswordHasher.verificar("helado-2026".toCharArray(), guardado));
    }

    @Test
    void unaContrasenaIncorrectaSeRechaza() {
        String guardado = PasswordHasher.hash("helado-2026".toCharArray());
        assertFalse(PasswordHasher.verificar("otra".toCharArray(), guardado));
    }

    @Test
    void nuncaSeGuardaEnTextoPlano() {
        String guardado = PasswordHasher.hash("helado-2026".toCharArray());
        assertFalse(guardado.contains("helado-2026"));
        assertTrue(guardado.startsWith("pbkdf2$"));
    }

    @Test
    void dosHashesDeLaMismaContrasenaSonDistintosPorLaSal() {
        assertNotEquals(PasswordHasher.hash("abc".toCharArray()), PasswordHasher.hash("abc".toCharArray()));
    }

    @Test
    void unFormatInvalidoSeRechazaSinLanzarError() {
        assertFalse(PasswordHasher.verificar("abc".toCharArray(), "texto-cualquiera"));
        assertFalse(PasswordHasher.verificar("abc".toCharArray(), null));
    }
}
