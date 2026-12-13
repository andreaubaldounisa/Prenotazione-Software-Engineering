package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.AccessoNegatoException;
import it.unisa.diem.softeng.Eccezioni.AccountNonValidoException;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Persistenza.Archivio;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

/**
 * @brief Gestisce gli account, l'accesso e i privilegi (IF-0.1 .. IF-0.6).
 *
 * L'account connesso è osservabile: Main passa dal login alla home (e viceversa)
 * reagendo a accountCorrenteProperty().
 *
 * Regole comuni a tutte le operazioni:
 * - i nomi utente si confrontano ignorando maiuscole/minuscole e spazi esterni (A-2);
 * - le funzioni riservate controllano il ruolo dell'utente connesso anche se invocate
 *   direttamente, non solo tramite l'interfaccia (NFC-24);
 * - ogni modifica è salvata con l'archivio prima di restituire il controllo (NFC-16);
 *   se il salvataggio fallisce l'elenco torna com'era e si propaga ArchivioException (NFC-17).
 */
public class GestoreAccount {

    // ==================================================================
    // REGOLE SULLA PASSWORD (DF-18.1)
    // ==================================================================

    private static final int LUNGHEZZA_MINIMA_PASSWORD = 7;
    private static final int CIFRE_MINIME_PASSWORD = 2;
    private static final int SPECIALI_MINIMI_PASSWORD = 1;
    private static final String CARATTERI_SPECIALI_AMMESSI = "!\"^?/&\\$%£()[]{}";

    // messaggio generico per l'accesso fallito: non dice quale dato è errato (UC-01 3a)
    private static final String CREDENZIALI_ERRATE = "Nome utente o password errati";

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // tutti gli account registrati (DF-18)
    private final ObservableList<Account> elencoAccount;
    // vista dell'elenco per la tabella: contiene gli account solo se è connesso l'amministratore (NFC-24)
    private final FilteredList<Account> elencoVisibile;
    // persistenza degli account (DF-17)
    private final Archivio<List<Account>> archivio;
    // account autenticato, null se nessuno (osservato da Main per cambiare scena)
    private final ReadOnlyObjectWrapper<Account> accountCorrente = new ReadOnlyObjectWrapper<>();

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @brief Crea il gestore con gli account letti dall'archivio.
     * @param elencoIniziale account caricati (vuoto al primo avvio, NFC-18)
     * @param archivio archivio su cui salvare le modifiche
     * @pre elencoIniziale e archivio non null
     * @throws IllegalArgumentException se una precondizione è violata
     */
    public GestoreAccount(List<Account> elencoIniziale, Archivio<List<Account>> archivio) {
        if (elencoIniziale == null || archivio == null) {
            throw new IllegalArgumentException("Elenco iniziale e archivio sono obbligatori");
        }
        this.elencoAccount = FXCollections.observableArrayList(elencoIniziale);
        this.elencoVisibile = new FilteredList<>(elencoAccount, account -> false);
        this.archivio = archivio;
    }

    // ==================================================================
    // STATO
    // ==================================================================

    /** @return true se non esiste ancora nessun account (primo avvio, NFC-18) */
    public boolean isPrimoAvvio() {
        return elencoAccount.isEmpty();
    }

    /** @return l'account connesso, oppure null */
    public Account getAccountCorrente() {
        return accountCorrente.get();
    }

    /** @return la proprietà, in sola lettura, dell'account connesso (null se nessuno) */
    public ReadOnlyObjectProperty<Account> accountCorrenteProperty() {
        return accountCorrente.getReadOnlyProperty();
    }

    /** @return true se l'account connesso è il Segretario Amministratore */
    public boolean isAmministratoreAutenticato() {
        Account corrente = accountCorrente.get();
        return corrente != null && corrente.isAmministratore();
    }

    /**
     * @brief Elenco degli account per la tabella (UC-25).
     *
     * La lista è sempre la stessa e si aggiorna da sola: il Controller la collega una volta
     * sola in bindings(). Contiene gli account solo mentre è connesso l'amministratore,
     * quindi la funzione riservata resta protetta anche se invocata direttamente (NFC-24).
     * @return l'elenco degli account, non modificabile dall'esterno; vuoto se non è connesso l'amministratore
     */
    public ObservableList<Account> getElencoAccount() {
        return FXCollections.unmodifiableObservableList(elencoVisibile);
    }

    // ==================================================================
    // OPERAZIONI: ACCESSO E DISCONNESSIONE
    // ==================================================================

    /**
     * @brief Autentica un utente (UC-01).
     * @param nomeUtente nome utente digitato (A-2)
     * @param password password in chiaro digitata
     * @return l'account autenticato
     * @throws AccessoNegatoException con il messaggio generico «Nome utente o password errati»
     *         se l'account non esiste o la password non corrisponde (UC-01 3a)
     * @post se l'accesso riesce, getAccountCorrente() è l'account restituito;
     *       altrimenti l'account corrente non cambia
     */
    public Account accedi(String nomeUtente, String password) {
        Account account = cerca(nomeUtente);
        if (account == null || !HashPassword.verifica(password, account.getSale(), account.getHashPassword())) {
            throw new AccessoNegatoException(CREDENZIALI_ERRATE);
        }
        impostaAccountCorrente(account);
        return account;
    }

    /**
     * @brief Disconnette l'utente (UC-28).
     * @post getAccountCorrente() == null
     */
    public void esci() {
        impostaAccountCorrente(null);
    }

    // ==================================================================
    // OPERAZIONI: GESTIONE DEGLI ACCOUNT
    // ==================================================================

    /**
     * @brief Registra un account (UC-02).
     *
     * Il primo account è Amministratore (A-7); poi serve un amministratore connesso (NFC-24)
     * e il nuovo account ha ruolo Segretario (DF-18.2). Non autentica il nuovo account.
     * @param nomeUtente nome utente; è memorizzato senza spazi esterni
     * @param password password in chiaro
     * @param conferma password ripetuta (UI-8)
     * @return l'account creato
     * @throws AccessoNegatoException se non è il primo avvio e l'utente connesso non è amministratore (NFC-24)
     * @throws AccountNonValidoException se il nome utente è vuoto o la password non rispetta DF-18.1,
     *         se password e conferma differiscono (UI-8) o se il nome utente è già usato (DF-18.3)
     * @throws ArchivioException se il salvataggio fallisce; l'elenco resta invariato (NFC-17)
     * @post l'account è nell'elenco e salvato; ruolo SEGRETARIO_AMMINISTRATORE se era il primo, altrimenti SEGRETARIO
     */
    public Account registra(String nomeUtente, String password, String conferma) throws ArchivioException {
        boolean primoAvvio = isPrimoAvvio();
        if (!primoAvvio && !isAmministratoreAutenticato()) {
            throw new AccessoNegatoException("Solo il Segretario Amministratore può creare nuovi account");
        }
        if (nomeUtente == null || nomeUtente.trim().isEmpty()) {
            throw new AccountNonValidoException("Il nome utente non può essere vuoto");
        }
        String nome = nomeUtente.trim();
        // un a capo romperebbe il file degli account, che ha un dato per riga (NFC-19)
        if (nome.indexOf('\n') >= 0 || nome.indexOf('\r') >= 0) {
            throw new AccountNonValidoException("Il nome utente non può contenere a capo");
        }
        if (!isPasswordValida(password)) {
            throw new AccountNonValidoException("La password deve avere almeno " + LUNGHEZZA_MINIMA_PASSWORD
                    + " caratteri, di cui almeno " + CIFRE_MINIME_PASSWORD + " cifre e almeno "
                    + SPECIALI_MINIMI_PASSWORD + " carattere speciale tra " + CARATTERI_SPECIALI_AMMESSI);
        }
        if (!password.equals(conferma)) {
            throw new AccountNonValidoException("La password e la conferma non coincidono");
        }
        if (cerca(nome) != null) {
            throw new AccountNonValidoException("Il nome utente «" + nome + "» è già usato");
        }

        String sale = HashPassword.generaSale();
        Ruolo ruolo = primoAvvio ? Ruolo.SEGRETARIO_AMMINISTRATORE : Ruolo.SEGRETARIO;
        Account nuovo = new Account(nome, ruolo, sale, HashPassword.calcolaHash(password, sale));

        // si salva una copia: l'elenco in memoria cambia solo se il salvataggio riesce (NFC-17)
        List<Account> candidato = new ArrayList<>(elencoAccount);
        candidato.add(nuovo);
        archivio.salva(candidato);
        elencoAccount.add(nuovo);
        return nuovo;
    }

    /**
     * @brief Rimuove un Segretario (UC-26); mai l'Amministratore (DF-18.2).
     * @param account account da rimuovere
     * @throws AccessoNegatoException se l'utente connesso non è amministratore (NFC-24)
     * @throws AccountNonValidoException se account è l'amministratore o non è presente nell'elenco
     * @throws ArchivioException se il salvataggio fallisce; l'elenco resta invariato (NFC-17)
     * @post account non è più nell'elenco e la modifica è salvata
     */
    public void rimuovi(Account account) throws ArchivioException {
        verificaAmministratore();
        verificaSegretarioPresente(account);

        List<Account> candidato = new ArrayList<>(elencoAccount);
        candidato.remove(account);
        archivio.salva(candidato);
        elencoAccount.remove(account);
    }

    /**
     * @brief Ripristina la password di un Segretario (UC-27).
     * @param account account con ruolo Segretario
     * @param nuovaPassword nuova password in chiaro
     * @throws AccessoNegatoException se l'utente connesso non è amministratore (NFC-24)
     * @throws AccountNonValidoException se account è l'amministratore o non è nell'elenco,
     *         o se la password non rispetta DF-18.1
     * @throws ArchivioException se il salvataggio fallisce; le credenziali precedenti sono ripristinate (NFC-17)
     * @post account ha un nuovo sale e l'hash della nuova password; nome utente e ruolo invariati
     */
    public void ripristinaPassword(Account account, String nuovaPassword) throws ArchivioException {
        verificaAmministratore();
        verificaSegretarioPresente(account);
        // il controllo economico precede il calcolo PBKDF2
        if (!isPasswordValida(nuovaPassword)) {
            throw new AccountNonValidoException("La nuova password non rispetta i requisiti: almeno "
                    + LUNGHEZZA_MINIMA_PASSWORD + " caratteri, " + CIFRE_MINIME_PASSWORD
                    + " cifre e un carattere speciale tra " + CARATTERI_SPECIALI_AMMESSI);
        }

        // l'Account è condiviso con la tabella: si aggiornano le credenziali e,
        // se il salvataggio fallisce, si rimettono quelle precedenti (NFC-17)
        String vecchioSale = account.getSale();
        String vecchioHash = account.getHashPassword();
        String nuovoSale = HashPassword.generaSale();
        account.impostaCredenziali(nuovoSale, HashPassword.calcolaHash(nuovaPassword, nuovoSale));
        try {
            archivio.salva(new ArrayList<>(elencoAccount));
        } catch (ArchivioException e) {
            account.impostaCredenziali(vecchioSale, vecchioHash);
            throw e;
        }
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    /**
     * @param password password da controllare, anche null
     * @return true se la password ha almeno 7 caratteri, di cui almeno 2 cifre e 1 carattere
     *         speciale tra quelli ammessi (DF-18.1); false se è null
     */
    public static boolean isPasswordValida(String password) {
        if (password == null || password.length() < LUNGHEZZA_MINIMA_PASSWORD) {
            return false;
        }
        int cifre = 0;
        int speciali = 0;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= '0' && c <= '9') {
                cifre++;
            } else if (CARATTERI_SPECIALI_AMMESSI.indexOf(c) >= 0) {
                speciali++;
            }
        }
        return cifre >= CIFRE_MINIME_PASSWORD && speciali >= SPECIALI_MINIMI_PASSWORD;
    }

    /**
     * @brief Descrive le regole della password (DF-18.1), da mostrare come suggerimento nella
     *        schermata di registrazione (UI-8).
     *
     * Il testo si compone dalle stesse costanti usate da isPasswordValida(), così la View non
     * ripete i valori (7 caratteri, 2 cifre, 1 carattere speciale).
     * @return il testo dei requisiti della password
     */
    public static String getRequisitiPassword() {
        return "Almeno " + LUNGHEZZA_MINIMA_PASSWORD + " caratteri, di cui almeno " + CIFRE_MINIME_PASSWORD
                + " cifre e " + SPECIALI_MINIMI_PASSWORD + " carattere speciale tra " + CARATTERI_SPECIALI_AMMESSI;
    }

    /**
     * @brief Cerca un account per nome utente secondo A-2 (trim e confronto senza maiuscole).
     * @return l'account trovato, oppure null (anche se nomeUtente è null)
     */
    private Account cerca(String nomeUtente) {
        if (nomeUtente == null) {
            return null;
        }
        String chiave = normalizza(nomeUtente);
        for (Account account : elencoAccount) {
            if (normalizza(account.getNomeUtente()).equals(chiave)) {
                return account;
            }
        }
        return null;
    }

    // regola A-2: senza spazi esterni e in minuscolo
    private static String normalizza(String testo) {
        return testo.trim().toLowerCase(Locale.ROOT);
    }

    // aggiorna l'account connesso e la visibilità dell'elenco (NFC-24)
    private void impostaAccountCorrente(Account account) {
        accountCorrente.set(account);
        final boolean amministratore = account != null && account.isAmministratore();
        elencoVisibile.setPredicate(a -> amministratore);
    }

    private void verificaAmministratore() {
        if (!isAmministratoreAutenticato()) {
            throw new AccessoNegatoException("Operazione riservata al Segretario Amministratore");
        }
    }

    private void verificaSegretarioPresente(Account account) {
        if (account == null || !elencoAccount.contains(account)) {
            throw new AccountNonValidoException("L'account indicato non è registrato");
        }
        if (account.isAmministratore()) {
            throw new AccountNonValidoException("L'operazione non è consentita sull'account del Segretario Amministratore");
        }
    }
}
