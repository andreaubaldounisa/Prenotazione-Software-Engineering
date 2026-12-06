package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla presenza di dati non validi in una prenotazione.
 * @see DF-14
 * @see DF-15
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneNonValidaException extends ValidazioneException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public PrenotazioneNonValidaException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public PrenotazioneNonValidaException(String msg)
    {
        super(msg);
    }
}