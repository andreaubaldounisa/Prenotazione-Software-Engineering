package it.unisa.diem.softeng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Base64;
import org.junit.jupiter.api.Test;

/**
 * @brief Test di HashPassword (NFC-22).
 */
public class HashPasswordTest {

    /** @brief La password corretta è accettata, una che differisce per una maiuscola no. */
    @Test
    public void testVerificaPasswordCorrettaEdErrata() {
        String sale = HashPassword.generaSale();
        String hash = HashPassword.calcolaHash("segreta12!", sale);

        assertTrue(HashPassword.verifica("segreta12!", sale, hash));
        assertFalse(HashPassword.verifica("Segreta12!", sale, hash));
    }

    /** @brief Argomenti nulli o hash non in Base64 non sono verificati, senza eccezioni. */
    @Test
    public void testVerificaArgomentiNonValidi() {
        String sale = HashPassword.generaSale();
        String hash = HashPassword.calcolaHash("segreta12!", sale);

        assertFalse(HashPassword.verifica(null, sale, hash));
        assertFalse(HashPassword.verifica("segreta12!", null, hash));
        assertFalse(HashPassword.verifica("segreta12!", sale, null));
        assertFalse(HashPassword.verifica("segreta12!", sale, "non è base64!"));
    }

    /** @brief La stessa password con sali diversi produce hash diversi. */
    @Test
    public void testCalcolaHashConSaliDiversi() {
        String sale1 = HashPassword.generaSale();
        String sale2 = HashPassword.generaSale();

        assertNotEquals(sale1, sale2);
        assertNotEquals(HashPassword.calcolaHash("segreta12!", sale1), HashPassword.calcolaHash("segreta12!", sale2));
    }

    /** @brief Lo stesso input produce sempre lo stesso hash. */
    @Test
    public void testCalcolaHashDeterministico() {
        String sale = HashPassword.generaSale();

        assertEquals(HashPassword.calcolaHash("segreta12!", sale), HashPassword.calcolaHash("segreta12!", sale));
    }

    /** @brief Il sale è di 16 byte e l'hash di 256 bit. */
    @Test
    public void testGeneraSaleECalcolaHashLunghezze() {
        String sale = HashPassword.generaSale();

        assertEquals(16, Base64.getDecoder().decode(sale).length);
        assertEquals(32, Base64.getDecoder().decode(HashPassword.calcolaHash("x", sale)).length);
    }

    /** @brief La password in chiaro non compare nell'hash. */
    @Test
    public void testCalcolaHashNonContieneLaPassword() {
        String sale = HashPassword.generaSale();

        assertFalse(HashPassword.calcolaHash("segreta12!", sale).contains("segreta12!"));
    }

    /** @brief Password o sale nulli violano la precondizione. */
    @Test
    public void testCalcolaHashArgomentiNulli() {
        assertThrows(IllegalArgumentException.class, () -> HashPassword.calcolaHash(null, HashPassword.generaSale()));
        assertThrows(IllegalArgumentException.class, () -> HashPassword.calcolaHash("segreta12!", null));
    }
}
