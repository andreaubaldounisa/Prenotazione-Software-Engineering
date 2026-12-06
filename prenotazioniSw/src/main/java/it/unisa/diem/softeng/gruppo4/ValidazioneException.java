package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Eccezione base per i dati che non rispettano i vincoli dei requisiti (UI-2).
 *
 * CLASSE CONDIVISA: definita nel diagramma delle prenotazioni (package «Eccezioni»).
 * Le sottoclassi specializzano l'entità coinvolta: prenotazione, aula, docente,
 * account, configurazione. Il messaggio è in italiano e privo di dettagli tecnici
 * (NFC-5, NFC-6): il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 */
public class ValidazioneException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** @brief Crea l'eccezione senza messaggio. */
    public ValidazioneException() {
        super();
    }

    /**
     * @brief Crea l'eccezione con il messaggio da mostrare all'utente.
     * @param msg descrizione del vincolo violato, in italiano
     */
    public ValidazioneException(String msg) {
        super(msg);
    }
}
