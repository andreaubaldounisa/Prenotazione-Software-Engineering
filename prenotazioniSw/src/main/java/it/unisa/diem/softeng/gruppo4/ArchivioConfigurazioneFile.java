package it.unisa.diem.softeng.gruppo4;

import java.io.File;

/**
 * @brief Salva e carica la configurazione su un file locale (DF-16, DF-17).
 *
 * Valgono le regole comuni dei file dell'archivio descritte in ArchivioAccountFile
 * (NFC-14, NFC-17, NFC-20, NFC-21). Per ricostruire la configurazione usa i metodi
 * imposta*() di Configurazione, visibili nel package: per questo la classe deve stare
 * nello stesso package di Configurazione.
 */
public class ArchivioConfigurazioneFile implements Archivio<Configurazione> {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private final File fileArchivio;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param fileArchivio file della configurazione
     * @pre fileArchivio non null
     */
    public ArchivioConfigurazioneFile(File fileArchivio) {
        this.fileArchivio = fileArchivio;
    }

    // ==================================================================
    // INPUT / OUTPUT
    // ==================================================================

    /**
     * @brief Sovrascrive il file con periodo, festività e dominio.
     * @param dati configurazione da salvare
     * @throws ArchivioException se la scrittura fallisce; il file resta nella versione precedente (NFC-17)
     */
    @Override
    public void salva(Configurazione dati) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @return la configurazione salvata; se il file non esiste, una configurazione con
     *         periodo e dominio non impostati (primo avvio, NFC-18)
     * @throws ArchivioException se il file è illeggibile o non conforme (NFC-19)
     */
    @Override
    public Configurazione carica() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
