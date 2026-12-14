package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione sollevata quando le credenziali sono errate o l'utente connesso non ha i privilegi per l'operazione richiesta.
 * Il messaggio è in italiano e privo di dettagli tecnici: il Controller lo mostra così com'è con Dialoghi.mostraErrore().
 * @see NFC-24
 * @see NFC-5
 * @see NFC-6
 * @author miriam
 */
public class AccessoNegatoException extends RuntimeException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public AccessoNegatoException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public AccessoNegatoException(String msg)
    {
        super(msg);
    }
}
