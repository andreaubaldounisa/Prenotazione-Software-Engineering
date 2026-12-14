package it.unisa.diem.softeng.Esterno;

import it.unisa.diem.softeng.SupportoFile;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.AulaNonValidaException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import it.unisa.diem.softeng.Persistenza.RegistroPrenotazioni;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import java.io.File;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import it.unisa.diem.softeng.Eccezioni.AulaNonValidaException;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import java.io.BufferedWriter;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;



/**
 * @class ArchivioAule
 * @brief Gestisce la collezione in memoria e la persistenza su file locale delle aule (DF-17, NFC-14).
 *
 * Formato del file: numero N, poi per ogni aula codice, nome, edificio, piano, capienza.
 * Il registro delle prenotazioni si collega dopo la costruzione con collega(), perché per caricarsi
 * ha a sua volta bisogno delle aule.
 */
public class ArchivioAule {
    private static final int CAMPI = 5;

    private final List<Aula> aule = new ArrayList<>();
    private final File fileArchivio;
    private RegistroPrenotazioni registroPrenotazioni;

    /**
     * @param fileArchivio File principale dell'archivio delle aule.
     * @pre fileArchivio != null.
     */
    public ArchivioAule(File fileArchivio) {
        if (fileArchivio == null) {
            throw new IllegalArgumentException("Il file dell'archivio è obbligatorio.");
        }
        this.fileArchivio = fileArchivio;
    }

    /** @brief Collega il registro, necessario per modifiche, cancellazioni e disponibilità. */
    public void collega(RegistroPrenotazioni registro) {
        if (registro == null) {
            throw new IllegalArgumentException("Il registro è obbligatorio.");
        }
        this.registroPrenotazioni = registro;
    }


    /**
     * @brief Carica in memoria le aule dal file UTF-8, verificandone l'integrità (NFC-19, NFC-21).
     * @throws ArchivioException Se il file è illeggibile o non conforme.
     */
    public void caricaDaFile() throws ArchivioException {
        if (!fileArchivio.exists()) {
            return;
        }
        List<String> righe = SupportoFile.leggi(fileArchivio);
        List<Aula> lette = new ArrayList<>();
        try {
            int n = Integer.parseInt(righe.get(0).trim());
            if (n < 0 || righe.size() != 1L + (long) n * CAMPI) {
                throw nonConforme(null);
            }
            for (int i = 0; i < n; i++) {
                int b = 1 + i * CAMPI;
                Aula a = new Aula(righe.get(b), righe.get(b + 1), righe.get(b + 2),
                        Integer.parseInt(righe.get(b + 3).trim()), Integer.parseInt(righe.get(b + 4).trim()));
                validaDatiAula(a);
                if (lette.contains(a)) {
                    throw nonConforme(null);
                }
                lette.add(a);
            }
        } catch (NumberFormatException | IndexOutOfBoundsException | ValidazioneException e) {
            throw nonConforme(e);
        }
        aule.clear();
        aule.addAll(lette);
    }

    /**
     * @brief Salva in modo atomico l'elenco delle aule (NFC-16, NFC-17, NFC-20, NFC-21).
     * @throws ArchivioException Se la scrittura su disco fallisce.
     */
    public void salvaSuFile() throws ArchivioException {
        List<String> righe = new ArrayList<>();
        righe.add(String.valueOf(aule.size()));
        for (Aula a : aule) {
            righe.add(a.getCodice());
            righe.add(a.getNome());
            righe.add(a.getEdificio());
            righe.add(String.valueOf(a.getPiano()));
            righe.add(String.valueOf(a.getCapienza()));
        }
        SupportoFile.scriviInSicurezza(fileArchivio, righe);
    }

    /**
     * @brief Valida e aggiunge una nuova aula (IF-1.1, NFC-16).
     * @throws ValidazioneException Se i campi violano i vincoli DF-8..DF-11 o il codice è già usato.
     * @throws ArchivioException Se il salvataggio fallisce; l'elenco resta invariato (NFC-17).
     */
    public void aggiungiAula(Aula aula) throws ValidazioneException, ArchivioException {
        validaDatiAula(aula);
        if (esisteCodice(aula.getCodice())) {
            throw new AulaNonValidaException("Esiste già un'aula con codice " + aula.getCodice() + ".");
        }
        aule.add(aula);
        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            aule.remove(aula);
            throw e;
        }
    }

    /**
     * @brief Modifica un'aula; il cambio di codice si propaga alle sue prenotazioni (IF-1.2, A-4).
     * @throws ValidazioneException Se l'aula non esiste, i valori non sono validi o il codice è già usato.
     * @throws ArchivioException Se il salvataggio fallisce; i dati restano invariati.
     */
    public void modificaAula(String codiceOriginale, Aula aulaAggiornata) throws ValidazioneException, ArchivioException {
        Aula esistente = richiedi(codiceOriginale);
        validaDatiAula(aulaAggiornata);
        Aula omonima = cercaPerCodice(aulaAggiornata.getCodice());
        if (omonima != null && omonima != esistente) {
            throw new AulaNonValidaException("Esiste già un'aula con codice " + aulaAggiornata.getCodice() + ".");
        }
        Aula precedente = new Aula(esistente.getCodice(), esistente.getNome(), esistente.getEdificio(),
                esistente.getPiano(), esistente.getCapienza());
        copia(aulaAggiornata, esistente); // l'istanza è condivisa con le prenotazioni
        try {
            salvaSuFile();
            if (registroPrenotazioni != null) {
                //registroPrenotazioni.salvaRiferimentiAggiornati();
            }
        } catch (ArchivioException e) {
            copia(precedente, esistente);
            salvaSuFile();
            throw e;
        }
    }

    /**
     * @brief Rimuove un'aula senza prenotazioni future o in corso, con le sue prenotazioni passate (IF-1.3, A-5).
     * @throws ValidazioneException Se l'aula non esiste o ha prenotazioni attive (DF-12).
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void rimuoviAula(String codice) throws ValidazioneException, ArchivioException {
        Aula aula = richiedi(codice);
        if (registroPrenotazioni != null && registroPrenotazioni.haPrenotazioniAttivePerAula(aula)) {
            throw new AulaNonValidaException("Impossibile cancellare l'aula: ha prenotazioni future o in corso.");
        }
        int posizione = aule.indexOf(aula);
        aule.remove(posizione);
        try {
            salvaSuFile();
            if (registroPrenotazioni != null) {
                registroPrenotazioni.rimuoviPrenotazioniPerAula(aula);
            }
        } catch (ArchivioException e) {
            aule.add(posizione, aula);
            salvaSuFile();
            throw e;
        }
    }

    /** @return elenco non modificabile delle aule (IF-1.4) */
    public List<Aula> getTutteLeAule() {
        return Collections.unmodifiableList(aule);
    }

    /** @return l'aula con quel codice, ignorando maiuscole e spazi esterni (A-2), oppure null */
    public Aula cercaPerCodice(String codice) {
        if (codice == null) {
            return null;
        }
        for (Aula a : aule) {
            if (a.getCodice().equalsIgnoreCase(codice.trim())) {
                return a;
            }
        }
        return null;
    }

    /**
     * @brief Filtra le aule secondo il criterio (IF-1.5, A-2).
     * @throws ValidazioneException Se il valore di ricerca non è valido.
     */
    public List<Aula> cercaAule(CriterioRicercaAule criterio, String valore) throws ValidazioneException {
        if (criterio == null || valore == null || valore.trim().isEmpty()) {
            throw new AulaNonValidaException("Indicare il criterio e il valore da cercare.");
        }
        String testo = valore.trim();
        int minimo = 0;
        if (criterio == CriterioRicercaAule.CAPIENZA_MINIMA) {
            try {
                minimo = Integer.parseInt(testo);
            } catch (NumberFormatException e) {
                throw new AulaNonValidaException("La capienza deve essere un numero intero.");
            }
        }
        List<Aula> trovate = new ArrayList<>();
        for (Aula a : aule) {
            boolean corrisponde;
            switch (criterio) {
                case NOME:
                    corrisponde = a.getNome().equalsIgnoreCase(testo);
                    break;
                case CODICE:
                    corrisponde = a.getCodice().equalsIgnoreCase(testo);
                    break;
                default:
                    corrisponde = a.getCapienza() >= minimo;
            }
            if (corrisponde) {
                trovate.add(a);
            }
        }
        return trovate;
    }

    /**
     * @brief Aule libere nella data e fascia indicate (IF-1.6, NFC-2).
     * @throws ValidazioneException Se data o fascia non sono valide (DF-15.2, DF-15.3).
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException {
        if (data == null || data.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new AulaNonValidaException("Indicare un giorno dal lunedì al sabato.");
        }
        if (oraInizio == null || oraFine == null || !oraFine.isAfter(oraInizio)) {
            throw new AulaNonValidaException("L'ora di fine deve essere successiva all'ora di inizio.");
        }
        FasciaOraria fascia = new FasciaOraria(oraInizio, oraFine);
        List<Aula> libere = new ArrayList<>(aule);
        if (registroPrenotazioni != null) {
            for (Prenotazione p : registroPrenotazioni.getElencoPrenotazioniOrdinate()) {
                if (p.getFasciaOraria().siSovrappone(fascia) && p.getDateOccorrenze().contains(data)) {
                    libere.remove(p.getAula());
                }
            }
        }
        return libere;
    }

    /** @return true se il codice è già presente (A-2) */
    public boolean esisteCodice(String codice) {
        return cercaPerCodice(codice) != null;
    }

    private Aula richiedi(String codice) throws AulaNonValidaException {
        Aula aula = cercaPerCodice(codice);
        if (aula == null) {
            throw new AulaNonValidaException("Aula non trovata.");
        }
        return aula;
    }

    private static void copia(Aula da, Aula a) {
        a.setCodice(da.getCodice());
        a.setNome(da.getNome());
        a.setEdificio(da.getEdificio());
        a.setPiano(da.getPiano());
        a.setCapienza(da.getCapienza());
    }

    private ArchivioException nonConforme(Throwable causa) {
        return new ArchivioException("Il file " + fileArchivio.getPath() + " non è conforme al formato atteso.", causa);
    }

    private void validaDatiAula(Aula aula) throws ValidazioneException {
        if (aula == null) {
            throw new AulaNonValidaException("L'aula è obbligatoria.");
        }
        for (String campo : new String[] {aula.getCodice(), aula.getNome(), aula.getEdificio()}) {
            if (campo == null || campo.isEmpty() || campo.indexOf('\n') >= 0 || campo.indexOf('\r') >= 0) {
                throw new AulaNonValidaException("Codice, nome ed edificio sono obbligatori.");
            }
        }
        if (aula.getCapienza() < 1) {
            throw new AulaNonValidaException("La capienza deve essere almeno 1.");
        }
    }
}
