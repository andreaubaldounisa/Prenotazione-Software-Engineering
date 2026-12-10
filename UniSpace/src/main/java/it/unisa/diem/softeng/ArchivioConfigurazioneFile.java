package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Persistenza.Archivio;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Salva e carica la configurazione su un file locale (DF-16, DF-17).
 *
 * Valgono le regole comuni dei file dell'archivio descritte in ArchivioAccountFile
 * (NFC-14, NFC-17, NFC-20, NFC-21). Per ricostruire la configurazione usa i metodi
 * imposta*() di Configurazione, visibili nel package: per questo la classe deve stare
 * nello stesso package di Configurazione.
 *
 * Formato (date ISO aaaa-mm-gg; riga vuota per un valore non impostato):
 * riga 1 inizio del periodo, riga 2 fine del periodo, riga 3 dominio e-mail,
 * riga 4 numero N di festività, seguite da N righe con le festività.
 */
public class ArchivioConfigurazioneFile implements Archivio<Configurazione> {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private static final int RIGHE_FISSE = 4;

    private final File fileArchivio;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param fileArchivio file della configurazione
     * @pre fileArchivio non null
     * @throws IllegalArgumentException se fileArchivio è null
     */
    public ArchivioConfigurazioneFile(File fileArchivio) {
        if (fileArchivio == null) {
            throw new IllegalArgumentException("Il file dell'archivio è obbligatorio");
        }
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
    public void salva(Configurazione dati) throws ArchivioException {
        List<String> righe = new ArrayList<>();
        righe.add(testo(dati.getInizioPeriodo()));
        righe.add(testo(dati.getFinePeriodo()));
        righe.add(dati.getDominioEmail() == null ? "" : dati.getDominioEmail());
        righe.add(String.valueOf(dati.getFestivita().size()));
        for (LocalDate giorno : dati.getFestivita()) {
            righe.add(giorno.toString());
        }
        SupportoFile.scriviInSicurezza(fileArchivio, righe);
    }

    /**
     * @return la configurazione salvata; se il file non esiste, una configurazione con
     *         periodo e dominio non impostati (primo avvio, NFC-18)
     * @throws ArchivioException se il file è illeggibile o non conforme (NFC-19): date inesistenti,
     *         fine non successiva all'inizio (DF-16.1), un solo estremo del periodo, festività senza periodo,
     *         dominio non valido, righe mancanti o in eccesso
     */
    @Override
    public Configurazione carica() throws ArchivioException {
        Configurazione configurazione = new Configurazione();
        if (!fileArchivio.exists()) {
            return configurazione;
        }
        List<String> righe = SupportoFile.leggi(fileArchivio);
        if (righe.size() < RIGHE_FISSE) {
            throw SupportoFile.nonConforme(fileArchivio, "mancano delle righe");
        }
        LocalDate inizio = data(righe.get(0));
        LocalDate fine = data(righe.get(1));
        String dominio = righe.get(2).trim();
        int numero;
        try {
            numero = Integer.parseInt(righe.get(3).trim());
        } catch (NumberFormatException e) {
            throw SupportoFile.nonConforme(fileArchivio, "il numero di festività non è un intero");
        }
        if (numero < 0 || righe.size() != RIGHE_FISSE + numero) {
            throw SupportoFile.nonConforme(fileArchivio, "il numero di festività non corrisponde alle righe presenti");
        }
        List<LocalDate> festivita = new ArrayList<>();
        for (int i = 0; i < numero; i++) {
            LocalDate giorno = data(righe.get(RIGHE_FISSE + i));
            if (giorno == null) {
                throw SupportoFile.nonConforme(fileArchivio, "festività vuota alla riga " + (RIGHE_FISSE + i + 1));
            }
            festivita.add(giorno);
        }

        if ((inizio == null) != (fine == null)) {
            throw SupportoFile.nonConforme(fileArchivio, "il periodo deve avere sia l'inizio sia la fine");
        }
        if (inizio != null) {
            if (!fine.isAfter(inizio)) {
                throw SupportoFile.nonConforme(fileArchivio, "la fine del periodo non è successiva all'inizio");
            }
            configurazione.impostaPeriodo(inizio, fine, festivita);
        } else if (!festivita.isEmpty()) {
            throw SupportoFile.nonConforme(fileArchivio, "ci sono festività ma il periodo non è impostato");
        }
        if (!dominio.isEmpty()) {
            if (!Configurazione.isDominioValido(dominio)) {
                throw SupportoFile.nonConforme(fileArchivio, "dominio e-mail non valido «" + dominio + "»");
            }
            configurazione.impostaDominioEmail(dominio);
        }
        return configurazione;
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    private static String testo(LocalDate data) {
        return data == null ? "" : data.toString();
    }

    // LocalDate.parse usa il formato ISO in modalità rigorosa: rifiuta date come il 31 febbraio
    private LocalDate data(String riga) throws ArchivioException {
        String valore = riga.trim();
        if (valore.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(valore);
        } catch (DateTimeParseException e) {
            throw SupportoFile.nonConforme(fileArchivio, "data non valida «" + valore + "»");
        }
    }
}
