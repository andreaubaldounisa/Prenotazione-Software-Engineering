package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Eccezioni.*;

/**
 * @brief Interfaccia generica per le operazioni fondamentali di persistenza (salvataggio e caricamento).
 * Favorisce la riutilizzabilità e l'inversione delle dipendenze (cfr. DF-17).
 * INTERFACCIA CONDIVISA: definita nel diagramma delle prenotazioni (package «Persistenza»).
 * Ogni area ha la propria implementazione su file: ArchivioPrenotazioniFile,
 * ArchivioAccountFile, ArchivioConfigurazioneFile, ...
 * Il Model non sa dove stanno i dati: dipende solo da questa interfaccia.
 * @param[in] T Tipo dei dati gestiti dall'archivio.
 * @see DF-17
 * @see NFC-16
 * @see NFC-17
 * @see NFC-19
 * @author Andrea Ubaldo Buscetto
 */
public interface Archivio<T>
{
    /**
     * @brief Salva persistentemente i dati ricevuti in input.
     * @param[in] dati Dati da memorizzare.
     * @pre dati != null.
     * @post In caso di successo i dati risultano salvati in modo persistente; in caso di errore l'archivio resta invariato e viene sollevata ArchivioException.
     * @throws ArchivioException In caso di errore durante il salvataggio.
     */
    void salva(T dati) throws ArchivioException;

    /**
     * @brief Carica e restituisce i dati precedentemente salvati.
     * @pre L'archivio è inizializzato e accessibile.
     * @post Restituisce i dati caricati; in caso di errore solleva ArchivioException.
     * @return Dati recuperati dall'archivio.
     * @throws ArchivioException se il file è illeggibile o non conforme al formato atteso (NFC-19).
     */
    T carica() throws ArchivioException;
}
