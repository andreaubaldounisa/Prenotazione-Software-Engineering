package it.unisa.diem.softeng;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * @brief Calcolo e verifica dell'hash delle password (NFC-22).
 *
 * PBKDF2WithHmacSHA256 (incluso in Java 8), 10.000 iterazioni, chiave di 256 bit,
 * sale casuale di 16 byte generato con SecureRandom, diverso per ogni account.
 */
public final class HashPassword {

    // ==================================================================
    // PARAMETRI DELL'ALGORITMO (NFC-22)
    // ==================================================================

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERAZIONI = 10000;
    private static final int BYTE_SALE = 16;
    private static final int BIT_CHIAVE = 256;

    // un solo generatore per tutta l'applicazione: SecureRandom è thread-safe
    private static final SecureRandom GENERATORE = new SecureRandom();

    // classe di utilità: non si istanzia
    private HashPassword() {
    }

    // ==================================================================
    // OPERAZIONI
    // ==================================================================

    /** @return un nuovo sale casuale di 16 byte generato con SecureRandom, in Base64 */
    public static String generaSale() {
        byte[] sale = new byte[BYTE_SALE];
        GENERATORE.nextBytes(sale);
        return Base64.getEncoder().encodeToString(sale);
    }

    /**
     * @param password password in chiaro
     * @param sale sale in Base64
     * @return l'hash della password con quel sale, in Base64
     * @pre password e sale non null; sale in Base64 valido
     * @throws IllegalArgumentException se una precondizione è violata
     */
    public static String calcolaHash(String password, String sale) {
        if (password == null || sale == null) {
            throw new IllegalArgumentException("Password e sale sono obbligatori");
        }
        // decode lancia IllegalArgumentException se il sale non è in Base64
        PBEKeySpec specifica = new PBEKeySpec(password.toCharArray(),
                Base64.getDecoder().decode(sale), ITERAZIONI, BIT_CHIAVE);
        try {
            byte[] hash = SecretKeyFactory.getInstance(ALGORITMO).generateSecret(specifica).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            // l'algoritmo è garantito da ogni JRE a partire da Java 8
            throw new IllegalStateException("Algoritmo " + ALGORITMO + " non disponibile", e);
        } finally {
            specifica.clearPassword();
        }
    }

    /**
     * @brief Confronta gli hash con MessageDigest.isEqual, che impiega lo stesso tempo
     * qualunque sia il punto in cui differiscono.
     * @param password password in chiaro da verificare
     * @param sale sale dell'account, in Base64
     * @param hashAtteso hash memorizzato, in Base64
     * @return true se l'hash di password con quel sale coincide con hashAtteso;
     *         false se non coincide, se un argomento è null o se sale e hash non sono in Base64
     */
    public static boolean verifica(String password, String sale, String hashAtteso) {
        if (password == null || sale == null || hashAtteso == null) {
            return false;
        }
        try {
            byte[] calcolato = Base64.getDecoder().decode(calcolaHash(password, sale));
            return MessageDigest.isEqual(calcolato, Base64.getDecoder().decode(hashAtteso));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
