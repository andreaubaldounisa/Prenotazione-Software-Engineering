package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Dati di un account non validi (DF-18.1, DF-18.2, DF-18.3, UI-8).
 *
 * Esempi: nome utente vuoto o già usato, password non conforme o diversa dalla conferma,
 * tentativo di rimuovere l'amministratore o di ripristinarne la password.
 */
public class AccountNonValidoException extends ValidazioneException {

    private static final long serialVersionUID = 1L;

    /** @brief Crea l'eccezione senza messaggio. */
    public AccountNonValidoException() {
        super();
    }

    /**
     * @brief Crea l'eccezione con il messaggio da mostrare all'utente.
     * @param msg descrizione del vincolo violato, in italiano
     */
    public AccountNonValidoException(String msg) {
        super(msg);
    }
}
