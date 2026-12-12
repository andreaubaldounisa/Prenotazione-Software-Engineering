package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione per violazioni dei vincoli di validazione dei dati. 
 * E' la superclasse delle eccezioni legate alla validazione dei dati delle entità gestite dall'applicazione.
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see PrenotazioneNonValidaException
 * @see AulaNonValidaException
 * @see DocenteNonValidoException
 * @see NFC-5
 * @see NFC-6
 * @author Andrea Ubaldo Buscetto
 */
public class ValidazioneException extends RuntimeException //Non controllata 
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public ValidazioneException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public ValidazioneException(String msg)
    {
        super(msg);
    }
}