package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla validazione dei dati di un'aula.
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see ValidazioneException
 * @see DF-7
 * @see DF-8
 * @see DF-9
 * @see DF-10
 * @see DF-11
 * @see NFC-5
 * @see NFC-6
 * @author Andrea Ubaldo Buscetto
 */
public class AulaNonValidaException extends ValidazioneException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public AulaNonValidaException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public AulaNonValidaException(String msg)
    {
        super(msg);
    }
}