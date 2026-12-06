package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione sollevata quando si tenta di modificare o cancellare prenotazioni già passate.
 * @see IF-3.3
 * @see IF-3.4
 * @see NFC-04
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazionePassataException extends RuntimeException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public PrenotazionePassataException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con messaggio di errore associato.
     */
    public PrenotazionePassataException(String msg)
    {
        super(msg);
    }
}