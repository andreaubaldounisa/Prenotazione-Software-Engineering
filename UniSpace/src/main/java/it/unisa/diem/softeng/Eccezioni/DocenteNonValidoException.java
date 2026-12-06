package it.unisa.diem.softeng.Eccezioni;

/**
 * @brief Eccezione legata alla validazione dei dati di un docente.
 * @see DF-1
 * @see DF-2
 * @see DF-3
 * @see DF-4
 * @see DF-5
 * @see DF-6
 * @author Andrea Ubaldo Buscetto
 */
public class DocenteNonValidoException extends ValidazioneException //Non controllata
{
    /**
     * @brief Costruttore dell'eccezione.
     * @pre Nessuna.
     * @post Crea un'istanza della classe senza messaggio descrittivo.
     */
    public DocenteNonValidoException()
    {
        super();
    }

    /**
     * @brief Costruttore con messaggio descrittivo.
     * @param[in] msg Messaggio di errore.
     * @pre Nessuna.
     * @post Crea un'istanza della classe con un messaggio di errore associato.
     */
    public DocenteNonValidoException(String msg)
    {
        super(msg);
    }
}