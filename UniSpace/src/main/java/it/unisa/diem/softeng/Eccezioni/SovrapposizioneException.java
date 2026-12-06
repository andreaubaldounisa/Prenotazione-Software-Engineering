package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla presenza di una sovrapposizione tra prenotazioni (NFC-2 e NFC-3).
 * @see NFC-2
 * @see NFC-3
 * @see A-6
 * @author Andrea Ubaldo Buscetto
 */
public class SovrapposizioneException extends RuntimeException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public SovrapposizioneException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con messaggio di errore associato.
     */
    public SovrapposizioneException(String msg)
    {
        super(msg);
    }
}