package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Dati di configurazione non validi (DF-4, DF-16.1, IF-4.1 b).
 *
 * Esempi: data mancante, fine del periodo non successiva all'inizio, dominio non valido,
 * prenotazioni non passate che cadrebbero fuori dal nuovo periodo o in una festività.
 */
public class ConfigurazioneNonValidaException extends ValidazioneException {

    private static final long serialVersionUID = 1L;

    /** @brief Crea l'eccezione senza messaggio. */
    public ConfigurazioneNonValidaException() {
        super();
    }

    /**
     * @brief Crea l'eccezione con il messaggio da mostrare all'utente.
     * @param msg descrizione del vincolo violato, in italiano
     */
    public ConfigurazioneNonValidaException(String msg) {
        super(msg);
    }
}
