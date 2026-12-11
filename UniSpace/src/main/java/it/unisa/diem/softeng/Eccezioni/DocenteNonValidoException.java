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
/**
 * @class DocenteNonValidoException
 * @brief Segnala dati del docente non validi, e-mail non univoca o criterio di ricerca non valido.
 */
public class DocenteNonValidoException extends Exception {

    /**
     * @brief Costruisce l'eccezione con un messaggio descrittivo.
     * @param message Dettaglio dell'errore.
     */
    public DocenteNonValidoException(String message) {
        super(message);
    }
}