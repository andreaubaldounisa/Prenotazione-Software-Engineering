package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata ad anomalie durante l'invio delle notifiche (IF-3.9, IS-1, NFC-25).
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see IF-3.9
 * @see IS-1
 * @see NFC-25
 * @see NFC-5
 * @see NFC-6
 * @author Andrea Ubaldo Buscetto
 */
public class NotificaException extends RuntimeException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public NotificaException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con messaggio di errore associato.
     */
    public NotificaException(String msg)
    {
        super(msg);
    }
}