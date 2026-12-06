package it.unisa.diem.softeng.gruppo4;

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

    // classe di utilità: non si istanzia
    private HashPassword() {
    }

    // ==================================================================
    // OPERAZIONI
    // ==================================================================

    /** @return un nuovo sale casuale di 16 byte generato con SecureRandom, in Base64 */
    public static String generaSale() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @param password password in chiaro
     * @param sale sale in Base64
     * @return l'hash della password con quel sale, in Base64
     */
    public static String calcolaHash(String password, String sale) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Confronta gli hash con MessageDigest.isEqual, che impiega lo stesso tempo
     * qualunque sia il punto in cui differiscono.
     * @param password password in chiaro da verificare
     * @param sale sale dell'account, in Base64
     * @param hashAtteso hash memorizzato, in Base64
     * @return true se l'hash di password con quel sale coincide con hashAtteso
     */
    public static boolean verifica(String password, String sale, String hashAtteso) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
