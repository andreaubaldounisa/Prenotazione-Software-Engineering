package it.unisa.diem.softeng.gruppo4;

import java.util.Comparator;

/**
 * @brief Account di un segretario: nome utente, ruolo e credenziali (DF-18).
 *
 * La password in chiaro non è memorizzata: si conservano solo sale e hash (NFC-22).
 * Nome utente e ruolo non cambiano dopo la creazione. Le credenziali cambiano solo
 * tramite GestoreAccount: impostaCredenziali() è visibile soltanto nel package.
 */
public class Account {

    // ==================================================================
    // COSTANTI
    // ==================================================================

    /** @brief Ordine per nome utente che ignora maiuscole e minuscole (A-2); usato nell'elenco degli account (UC-25). */
    public static final Comparator<Account> PER_NOME_UTENTE = new Comparator<Account>() {
    @Override
    public int compare(Account a1, Account a2) {
        return a1.getNomeUtente().compareToIgnoreCase(a2.getNomeUtente());
    }
};

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // identità dell'account: non cambiano dopo la creazione
    private final String nomeUtente;
    private final Ruolo ruolo;

    // credenziali (NFC-22): sale e hash in Base64, mai la password in chiaro
    private String sale;
    private String hashPassword;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @brief Crea un account con credenziali già calcolate da HashPassword.
     * @param nomeUtente nome utente senza spazi esterni
     * @param ruolo ruolo dell'account
     * @param sale sale in Base64
     * @param hashPassword hash della password in Base64
     * @pre nomeUtente non vuoto; ruolo, sale e hashPassword non null
     */
    public Account(String nomeUtente, Ruolo ruolo, String sale, String hashPassword) {
        this.nomeUtente = nomeUtente;
        this.ruolo = ruolo;
        this.sale = sale;
        this.hashPassword = hashPassword;
    }

    // ==================================================================
    // GETTER
    // ==================================================================

    /** @return il nome utente */
    public String getNomeUtente() {
        return nomeUtente;
    }

    /** @return il ruolo dell'account */
    public Ruolo getRuolo() {
        return ruolo;
    }

    /** @return il sale della password, in Base64 */
    public String getSale() {
        return sale;
    }

    /** @return l'hash della password, in Base64 */
    public String getHashPassword() {
        return hashPassword;
    }

    // ==================================================================
    // SETTER (solo package)
    // ==================================================================

    /**
     * @brief Sostituisce le credenziali (ripristino password, UC-27).
     *
     * Visibile solo nel package: la chiama GestoreAccount dopo aver validato la password.
     * @param sale nuovo sale in Base64
     * @param hashPassword nuovo hash in Base64
     * @post getSale() == sale e getHashPassword() == hashPassword
     */
    void impostaCredenziali(String sale, String hashPassword) {
        this.sale = sale;
        this.hashPassword = hashPassword;
    }

    // ==================================================================
    // ALTRI METODI
    // ==================================================================

    /** @return true se il ruolo è Segretario Amministratore */
    public boolean isAmministratore() {
        return ruolo == Ruolo.SEGRETARIO_AMMINISTRATORE;
    }

    /** @return il nome utente */
    @Override
    public String toString() {
        return nomeUtente;
    }
}
