package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata ad anomalie durante le operazioni di persistenza e archivio (cfr. DF-17).
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see DF-17
 * @see NFC-17
 * @see NFC-19
 * @see NFC-5
 * @see NFC-6
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioException extends Exception //è un'eccezione controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public ArchivioException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public ArchivioException(String msg)
    {
        super(msg);
    }
    
    /**
     * @brief Costruttore che conserva l'errore originale.
     * @param[in] msg Messaggio per l'utente.
     * @param[in] causa Eccezione che ha provocato l'errore.
     */
    public ArchivioException(String msg, Throwable causa)
    {
        super(msg, causa);
    }
}