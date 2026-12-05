package it.unisa.diem.softeng.gruppo4;

import java.io.File;
import java.util.List;

/**
 * @brief Salva e carica gli account su un file locale (DF-17, DF-18).
 *
 * Regole comuni a tutti i file dell'archivio:
 * - il file è nella cartella UniSpace della home dell'utente (NFC-14);
 * - lettura e scrittura in UTF-8 (NFC-21);
 * - la scrittura avviene su un file temporaneo che sostituisce l'originale solo se
 *   completata, così un errore non lascia file scritti a metà (NFC-17);
 * - prima di sovrascrivere si conserva la versione precedente con estensione .bak (NFC-20);
 * - si memorizzano solo nome utente, ruolo, sale e hash, mai la password in chiaro (NFC-22).
 *
 * Il controllo «tutti i file presenti o tutti assenti» (NFC-18, NFC-19) spetta a chi avvia
 * l'applicazione (Main), che vede tutti i file dell'archivio.
 */
public class ArchivioAccountFile implements Archivio<List<Account>> {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private final File fileArchivio;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param fileArchivio file degli account
     * @pre fileArchivio non null
     */
    public ArchivioAccountFile(File fileArchivio) {
        this.fileArchivio = fileArchivio;
    }

    // ==================================================================
    // INPUT / OUTPUT
    // ==================================================================

    /**
     * @brief Sovrascrive il file con l'elenco completo degli account.
     * @param dati elenco degli account
     * @throws ArchivioException se la scrittura fallisce; il file resta nella versione precedente (NFC-17)
     */
    @Override
    public void salva(List<Account> dati) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @return gli account salvati; lista vuota se il file non esiste (primo avvio, NFC-18)
     * @throws ArchivioException se il file è illeggibile o non conforme (NFC-19)
     */
    @Override
    public List<Account> carica() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
