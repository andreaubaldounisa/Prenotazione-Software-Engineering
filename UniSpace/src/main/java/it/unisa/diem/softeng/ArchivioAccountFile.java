package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Persistenza.Archivio;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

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
 *
 * Formato: la prima riga contiene il numero N di account; seguono N gruppi di 4 righe
 * (nome utente, ruolo come nome della costante di Ruolo, sale, hash).
 */
public class ArchivioAccountFile implements Archivio<List<Account>> {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private static final int RIGHE_PER_ACCOUNT = 4;

    private final File fileArchivio;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param fileArchivio file degli account
     * @pre fileArchivio non null
     * @throws IllegalArgumentException se fileArchivio è null
     */
    public ArchivioAccountFile(File fileArchivio) {
        if (fileArchivio == null) {
            throw new IllegalArgumentException("Il file dell'archivio è obbligatorio");
        }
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
    public void salva(List<Account> dati) throws ArchivioException {
        List<String> righe = new ArrayList<>();
        righe.add(String.valueOf(dati.size()));
        for (Account account : dati) {
            righe.add(account.getNomeUtente());
            righe.add(account.getRuolo().name());
            righe.add(account.getSale());
            righe.add(account.getHashPassword());
        }
        SupportoFile.scriviInSicurezza(fileArchivio, righe);
    }

    /**
     * @return gli account salvati; lista vuota se il file non esiste (primo avvio, NFC-18)
     * @throws ArchivioException se il file è illeggibile o non conforme (NFC-19): numero di account
     *         non valido, righe mancanti o in eccesso, ruolo sconosciuto, campi vuoti, nomi duplicati
     */
    @Override
    public List<Account> carica() throws ArchivioException {
        List<Account> elenco = new ArrayList<>();
        if (!fileArchivio.exists()) {
            return elenco;
        }
        List<String> righe = SupportoFile.leggi(fileArchivio);
        if (righe.isEmpty()) {
            throw SupportoFile.nonConforme(fileArchivio, "il file è vuoto");
        }
        int numero;
        try {
            numero = Integer.parseInt(righe.get(0).trim());
        } catch (NumberFormatException e) {
            throw SupportoFile.nonConforme(fileArchivio, "la prima riga deve contenere il numero di account");
        }
        if (numero < 0) {
            throw SupportoFile.nonConforme(fileArchivio, "il numero di account è negativo");
        }
        long righeAttese = 1L + (long) numero * RIGHE_PER_ACCOUNT;
        if (righe.size() < righeAttese) {
            throw SupportoFile.nonConforme(fileArchivio, "i dati degli account sono incompleti");
        }
        if (righe.size() > righeAttese) {
            throw SupportoFile.nonConforme(fileArchivio, "ci sono righe in eccesso");
        }

        Set<String> nomiLetti = new HashSet<>();
        for (int i = 0; i < numero; i++) {
            int base = 1 + i * RIGHE_PER_ACCOUNT;
            String nome = righe.get(base).trim();
            Ruolo ruolo;
            try {
                ruolo = Ruolo.valueOf(righe.get(base + 1).trim());
            } catch (IllegalArgumentException e) {
                throw SupportoFile.nonConforme(fileArchivio, "ruolo sconosciuto «" + righe.get(base + 1) + "»");
            }
            Account account;
            try {
                account = new Account(nome, ruolo, righe.get(base + 2).trim(), righe.get(base + 3).trim());
            } catch (IllegalArgumentException e) {
                throw SupportoFile.nonConforme(fileArchivio, "l'account n. " + (i + 1) + " ha campi vuoti");
            }
            // DF-18.3 secondo A-2
            if (!nomiLetti.add(nome.toLowerCase(Locale.ROOT))) {
                throw SupportoFile.nonConforme(fileArchivio, "il nome utente «" + nome + "» è ripetuto");
            }
            elenco.add(account);
        }
        return elenco;
    }
}
