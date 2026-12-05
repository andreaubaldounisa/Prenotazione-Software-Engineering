package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Accesso rifiutato: credenziali errate (UC-01 3a) o privilegi insufficienti (NFC-24).
 *
 * Non è una ValidazioneException perché non dipende dai dati inseriti ma da chi
 * compie l'operazione. Per le credenziali errate il messaggio è generico e non indica
 * quale dato è sbagliato (IF-0.1).
 */
public class AccessoNegatoException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** @brief Crea l'eccezione senza messaggio. */
    public AccessoNegatoException() {
        super();
    }

    /**
     * @brief Crea l'eccezione con il messaggio da mostrare all'utente.
     * @param msg descrizione del rifiuto, in italiano
     */
    public AccessoNegatoException(String msg) {
        super(msg);
    }
}
