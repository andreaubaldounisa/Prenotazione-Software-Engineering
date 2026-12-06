package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Salvataggio e caricamento persistente di un insieme di dati (DF-17).
 *
 * INTERFACCIA CONDIVISA: definita nel diagramma delle prenotazioni (package «Persistenza»).
 * Ogni area ha la propria implementazione su file: ArchivioPrenotazioniFile,
 * ArchivioAccountFile, ArchivioConfigurazioneFile, ...
 * Il Model non sa dove stanno i dati: dipende solo da questa interfaccia.
 *
 * @param <T> tipo dei dati salvati (es. List<Account>, Configurazione)
 */
public interface Archivio<T> {

    /**
     * @brief Sovrascrive i dati salvati.
     * @param dati dati da salvare
     * @throws ArchivioException se la scrittura fallisce; il file resta nella versione precedente (NFC-17)
     */
    void salva(T dati);

    /**
     * @return i dati salvati
     * @throws ArchivioException se il file è illeggibile o non conforme al formato atteso (NFC-19)
     */
    T carica();
}
