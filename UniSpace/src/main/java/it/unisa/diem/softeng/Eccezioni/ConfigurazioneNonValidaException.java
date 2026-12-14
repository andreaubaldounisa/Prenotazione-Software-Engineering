package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla validazione dei dati della configurazione (periodo, festività, dominio e-mail).
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see ValidazioneException
 * @see DF-19
 * @see NFC-16
 * @see NFC-5
 * @see NFC-6
 * @author miriam
 */
public class ConfigurazioneNonValidaException extends ValidazioneException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public ConfigurazioneNonValidaException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public ConfigurazioneNonValidaException(String msg)
    {
        super(msg);
    }
}
