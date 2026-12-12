package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla validazione dei dati di un account (nome utente e password).
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see ValidazioneException
 * @see DF-18.1
 * @see DF-18.2
 * @see DF-18.3
 * @see NFC-5
 * @see NFC-6
 * @author miriam
 */
public class AccountNonValidoException extends ValidazioneException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public AccountNonValidoException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public AccountNonValidoException(String msg)
    {
        super(msg);
    }
}
