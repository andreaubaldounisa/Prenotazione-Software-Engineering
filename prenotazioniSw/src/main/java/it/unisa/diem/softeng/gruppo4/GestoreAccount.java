package it.unisa.diem.softeng.gruppo4;

import java.util.List;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * @brief Gestisce gli account, l'accesso e i privilegi (IF-0.1 .. IF-0.6).
 *
 * L'account connesso è osservabile: Main passa dal login alla home (e viceversa)
 * reagendo a accountCorrenteProperty().
 */
public class GestoreAccount {

    // regole sulla password (DF-18.1)
    private static final int LUNGHEZZA_MINIMA_PASSWORD = 7;
    private static final int CIFRE_MINIME_PASSWORD = 2;
    private static final String CARATTERI_SPECIALI_AMMESSI = "!\"^?/&\\$%£()[]{}";

    private final ObservableList<Account> elencoAccount;
    private final Archivio archivio;
    private final ReadOnlyObjectWrapper<Account> accountCorrente = new ReadOnlyObjectWrapper<>();

    /** @pre elencoIniziale e archivio non null */
    public GestoreAccount(List<Account> elencoIniziale, Archivio archivio) {
        this.elencoAccount = FXCollections.observableArrayList(elencoIniziale);
        this.archivio = archivio;
    }

    // ---- stato ----

    /** @return true se non esiste ancora nessun account (primo avvio, NFC-18) */
    public boolean isPrimoAvvio() {
        return elencoAccount.isEmpty();
    }

    /** @return l'account connesso, oppure null */
    public Account getAccountCorrente() {
        return accountCorrente.get();
    }

    public ReadOnlyObjectProperty<Account> accountCorrenteProperty() {
        return accountCorrente.getReadOnlyProperty();
    }

    public boolean isAmministratoreAutenticato() {
        Account corrente = accountCorrente.get();
        return corrente != null && corrente.isAmministratore();
    }

    /** @return l'elenco degli account, non modificabile dall'esterno (UC-25) */
    public ObservableList<Account> getElencoAccount() {
        return FXCollections.unmodifiableObservableList(elencoAccount);
    }

    // ---- operazioni ----

    /**
     * @brief Autentica un utente (UC-01).
     * @post se l'accesso riesce, getAccountCorrente() è l'account autenticato
     */
    public Account accedi(String nomeUtente, String password) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Disconnette l'utente (UC-28).
     * @post getAccountCorrente() == null
     */
    public void esci() {
        accountCorrente.set(null);
    }

    /**
     * @brief Registra un account (UC-02).
     * Il primo account è Amministratore (A-7); poi serve un amministratore connesso (NFC-24).
     */
    public Account registra(String nomeUtente, String password, String conferma) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Rimuove un Segretario (UC-26); mai l'Amministratore (DF-18.2). */
    public void rimuovi(Account account) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Ripristina la password di un Segretario (UC-27). */
    public void ripristinaPassword(Account account, String nuovaPassword) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se la password rispetta le regole di DF-18.1 */
    public static boolean isPasswordValida(String password) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
