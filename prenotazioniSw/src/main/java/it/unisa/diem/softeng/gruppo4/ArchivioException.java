package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Errore di lettura o di scrittura dei file dell'archivio (DF-17, NFC-17, NFC-19).
 *
 * CLASSE CONDIVISA: definita nel diagramma delle prenotazioni (package «Eccezioni»);
 * qui si aggiunge il costruttore con la causa, per conservare l'errore di I/O originale.
 * Il messaggio è adatto all'utente (NFC-6); i dettagli tecnici restano nella causa.
 * Chi riceve questa eccezione durante un salvataggio riporta i dati in memoria allo
 * stato precedente all'operazione (NFC-17).
 */
public class ArchivioException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** @brief Crea l'eccezione senza messaggio. */
    public ArchivioException() {
        super();
    }

    /**
     * @brief Crea l'eccezione con un messaggio per l'utente.
     * @param msg descrizione dell'errore, in italiano
     */
    public ArchivioException(String msg) {
        super(msg);
    }

    /**
     * @brief Crea l'eccezione conservando l'errore di I/O che l'ha causata.
     * @param msg descrizione dell'errore, in italiano
     * @param causa eccezione originale (es. IOException)
     */
    public ArchivioException(String msg, Throwable causa) {
        super(msg, causa);
    }
}
