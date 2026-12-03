package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Calcolo e verifica dell'hash delle password (NFC-22).
 *
 * PBKDF2WithHmacSHA256, 10.000 iterazioni, sale casuale di 16 byte.
 */
public final class HashPassword {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERAZIONI = 10000;
    private static final int BYTE_SALE = 16;

    private HashPassword() {
    }

    /** @return un nuovo sale casuale in Base64 */
    public static String generaSale() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return l'hash della password con quel sale, in Base64 */
    public static String calcolaHash(String password, String sale) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se l'hash di password con quel sale coincide con hashAtteso */
    public static boolean verifica(String password, String sale, String hashAtteso) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
