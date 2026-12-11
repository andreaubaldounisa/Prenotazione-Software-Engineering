package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Persistenza.Archivio;

/**
 * @brief Archivio per i test: tiene i dati in memoria e può simulare un errore di scrittura (NFC-17).
 *
 * @param <T> Tipo dei dati salvati.
 */
class ArchivioInMemoria<T> implements Archivio<T> {

    /** @brief Ultimi dati salvati con successo. */
    T salvato;
    /** @brief Numero di salvataggi riusciti. */
    int numeroSalvataggi;
    /** @brief Se true, salva() lancia ArchivioException senza modificare nulla. */
    boolean fallisce;

    @Override
    public void salva(T dati) throws ArchivioException {
        if (fallisce) {
            throw new ArchivioException("Errore simulato");
        }
        salvato = dati;
        numeroSalvataggi++;
    }

    @Override
    public T carica() {
        return salvato;
    }
}
