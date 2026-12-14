package it.unisa.diem.softeng.Esterno;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import it.unisa.diem.softeng.Persistenza.RegistroPrenotazioni;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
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
 * @brief Gestisce la collezione in memoria e la persistenza su file locale delle aule del dipartimento (DF-17, NFC-14).
 */
public class ArchivioAule {
    private static final String SEPARATORE = ";";
    /** @brief Elenco delle aule attualmente caricate in memoria (capacità minima 100 aule per NFC-10). */
    private List<Aula> aule;

    /** @brief File di archivio delle aule nella cartella home/UniSpace (NFC-14). */
    private File fileArchivio;

    /** @brief File di backup (.bak) conservato prima di ogni sovrascrittura (NFC-20). */
    private File fileBackup;

    /** @brief Riferimento al registro delle prenotazioni per i controlli di integrità e disponibilità (UC-13, IF-1.6). */
    private RegistroPrenotazioni registroPrenotazioni;

    /**
     * @brief Inizializza l'archivio delle aule collegandolo ai file di persistenza e al registro prenotazioni.
     * @param fileArchivio File principale dell'archivio delle aule.
     */
    public ArchivioAule(File fileArchivio) {
        this.aule = new ArrayList<>();
        this.fileArchivio = fileArchivio;
        this.fileBackup = new File(fileArchivio.getAbsolutePath() + ".bak");
    }
     /**
     * @brief Inizializza del registro prenotazioni.
     * @param registroPrenotazioni Riferimento al registro prenotazioni.
     */
    public void collega(RegistroPrenotazioni registroPrenotazioni) {
        this.registroPrenotazioni = registroPrenotazioni;
    }


    /**
     * @brief Carica in memoria le aule dal file locale codificato in UTF-8, verificandone l'integrità (NFC-19, NFC-21).
     * @throws ArchivioException Se il file è illeggibile o contiene dati non conformi.
     */
    public void caricaDaFile() throws ArchivioException {
        aule.clear();
        if (!fileArchivio.exists()) {
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(fileArchivio.toPath(), StandardCharsets.UTF_8)) {
            String riga;
            int numeroRiga = 0;
            while ((riga = reader.readLine()) != null) {
                numeroRiga++;
                if (riga.trim().isEmpty()) {
                    continue;
                }
                String[] campi = riga.split(SEPARATORE, -1);
                if (campi.length != 5) {
                    throw new ArchivioException("Formato archivio aule non valido alla riga " + numeroRiga + ".");
                }
                try {
                    String codice = campi[0].trim();
                    String nome = campi[1].trim();
                    String edificio = campi[2].trim();
                    int piano = Integer.parseInt(campi[3].trim());
                    int capienza = Integer.parseInt(campi[4].trim());
                    Aula aula = new Aula(codice, nome, edificio, piano, capienza);
                    validaDatiAula(aula);
                    if (esisteCodice(codice)) {
                        throw new ArchivioException("Codice aula duplicato nell'archivio: " + codice);
                    }
                    aule.add(aula);
                } catch (NumberFormatException | ValidazioneException e) {
                    throw new ArchivioException("Dati corrotti nell'archivio aule alla riga " + numeroRiga + ".");
                }
            }
        } catch (IOException e) {
            throw new ArchivioException("Impossibile leggere il file dell'archivio aule.");
        }
    }

    /**
     * @brief Salva in modo atomico l'elenco delle aule su file UTF-8 creando prima la copia .bak (NFC-16, NFC-17, NFC-20, NFC-21).
     * @throws ArchivioException Se la scrittura su disco fallisce, ripristinando lo stato precedente.
     */
    public void salvaSuFile() throws ArchivioException {
         File parent = fileArchivio.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new ArchivioException("Impossibile creare la cartella dell'archivio aule.");
        }
        File temp = new File(fileArchivio.getAbsolutePath() + ".tmp");
        try (BufferedWriter writer = Files.newBufferedWriter(temp.toPath(), StandardCharsets.UTF_8)) {
            for (Aula a : aule) {
                writer.write(a.getCodice() + SEPARATORE
                        + a.getNome() + SEPARATORE
                        + a.getEdificio() + SEPARATORE
                        + a.getPiano() + SEPARATORE
                        + a.getCapienza());
                writer.newLine();
            }
        } catch (IOException e) {
            temp.delete();
            throw new ArchivioException("Errore durante il salvataggio dell'archivio aule.");
        }

        try {
            if (fileArchivio.exists()) {
                Files.copy(fileArchivio.toPath(), fileBackup.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            Files.move(temp.toPath(), fileArchivio.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            temp.delete();
            throw new ArchivioException("Errore durante l'aggiornamento del file archivio aule.");
        }
    }

    /**
     * @brief Valida e aggiunge una nuova aula in archivio salvando immediatamente su disco (IF-1.1, NFC-16).
     * @param aula Oggetto Aula da registrare.
     * @throws ValidazioneException Se i campi obbligatori mancano o violano i vincoli DF-8, DF-9, DF-10, DF-11.
     * @throws ArchivioException Se il salvataggio su file non riesce (NFC-17).
     */
    public void aggiungiAula(Aula aula) throws ValidazioneException, ArchivioException {
                validaDatiAula(aula);
        if (esisteCodice(aula.getCodice())) {
            throw new AulaNonValidaException("Esiste già un'aula con il codice " + aula.getCodice() + ".");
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
     * @brief Modifica i dati di un'aula esistente propagando l'eventuale cambio di codice alle prenotazioni collegate (IF-1.2, A-4).
     * @param codiceOriginale Codice identificativo dell'aula prima della modifica.
     * @param aulaAggiornata Oggetto Aula contenente i nuovi valori.
     * @throws ValidazioneException Se i nuovi valori non sono validi o il nuovo codice è già in uso (DF-9).
     * @throws ArchivioException Se il salvataggio su file non riesce (NFC-17).
     */
    public void modificaAula(String codiceOriginale, Aula aulaAggiornata) throws ValidazioneException, ArchivioException {
                if (codiceOriginale == null || codiceOriginale.trim().isEmpty()) {
            throw new AulaNonValidaException("Codice originale dell'aula non valido.");
        }
        validaDatiAula(aulaAggiornata);

        int indice = trovaIndicePerCodice(codiceOriginale);
        if (indice == -1) {
            throw new AulaNonValidaException("Aula non trovata in archivio.");
        }

        boolean codiceCambiato = !codiceOriginale.trim().equalsIgnoreCase(aulaAggiornata.getCodice().trim());
        if (codiceCambiato && esisteCodice(aulaAggiornata.getCodice())) {
            throw new AulaNonValidaException("Il codice " + aulaAggiornata.getCodice() + " è già utilizzato da un'altra aula.");
        }

        Aula aulaEsistente = aule.get(indice);
        String vecchioCodice = aulaEsistente.getCodice();
        String vecchioNome = aulaEsistente.getNome();
        String vecchioEdificio = aulaEsistente.getEdificio();
        int vecchioPiano = aulaEsistente.getPiano();
        int vecchiaCapienza = aulaEsistente.getCapienza();

        aulaEsistente.setCodice(aulaAggiornata.getCodice());
        aulaEsistente.setNome(aulaAggiornata.getNome());
        aulaEsistente.setEdificio(aulaAggiornata.getEdificio());
        aulaEsistente.setPiano(aulaAggiornata.getPiano());
        aulaEsistente.setCapienza(aulaAggiornata.getCapienza());

        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            aulaEsistente.setCodice(vecchioCodice);
            aulaEsistente.setNome(vecchioNome);
            aulaEsistente.setEdificio(vecchioEdificio);
            aulaEsistente.setPiano(vecchioPiano);
            aulaEsistente.setCapienza(vecchiaCapienza);
            throw e;
        }
    }

    /**
     * @brief Verifica l'assenza di prenotazioni future o in corso (UC-13), rimuove l'aula e le eventuali prenotazioni passate (IF-1.3, A-5).
     * @param codice Codice identificativo dell'aula da cancellare.
     * @throws ValidazioneException Se esistono prenotazioni future o in corso associate all'aula (DF-12).
     * @throws ArchivioException Se il salvataggio su file non riesce (NFC-17).
     */
    public void rimuoviAula(String codice) throws ValidazioneException, ArchivioException {
        int indice = trovaIndicePerCodice(codice);
        if (indice == -1) {
            throw new AulaNonValidaException("Aula non trovata in archivio.");
        }
        Aula daRimuovere = aule.get(indice);

        if (registroPrenotazioni != null) {
            if (registroPrenotazioni.haPrenotazioniAttivePerAula(daRimuovere)) {
                throw new AulaNonValidaException("Impossibile eliminare l'aula: esistono prenotazioni future o in corso associate.");
            }
            registroPrenotazioni.rimuoviPrenotazioniPerAula(daRimuovere);
        }

        aule.remove(indice);
        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            aule.add(indice, daRimuovere);
            throw e;
        }
    }

    /**
     * @brief Restituisce l'elenco completo in sola lettura delle aule registrate in archivio (IF-1.4).
     * @return Lista non modificabile delle aule.
     */
    public List<Aula> getTutteLeAule() {
        return Collections.unmodifiableList(new ArrayList<>(aule));
    }

    /**
     * @brief Filtra le aule in base al criterio e al valore specificati (IF-1.5, A-2).
     * @param criterio Criterio di ricerca scelto (NOME, CODICE, CAPIENZA_MINIMA).
     * @param valore Valore testuale o numerico da confrontare.
     * @return Lista delle aule che soddisfano il criterio.
     * @throws ValidazioneException Se il valore di ricerca non è valido (es. capienza non numerica).
     */
    public List<Aula> cercaAule(CriterioRicercaAule criterio, String valore) throws ValidazioneException {
                if (criterio == null) {
            throw new AulaNonValidaException("Criterio di ricerca non specificato.");
        }
        String testo = valore == null ? "" : valore.trim();
        if (testo.isEmpty()) {
            return getTutteLeAule();
        }

        List<Aula> risultati = new ArrayList<>();
        switch (criterio) {
            case CODICE:
                String codiceCercato = testo.toLowerCase();
                for (Aula a : aule) {
                    if (a.getCodice().toLowerCase().contains(codiceCercato)) {
                        risultati.add(a);
                    }
                }
                break;
            case NOME:
                String nomeCercato = testo.toLowerCase();
                for (Aula a : aule) {
                    if (a.getNome().toLowerCase().contains(nomeCercato)) {
                        risultati.add(a);
                    }
                }
                break;
            case CAPIENZA_MINIMA:
                int capienzaMinima;
                try {
                    capienzaMinima = Integer.parseInt(testo);
                } catch (NumberFormatException e) {
                    throw new AulaNonValidaException("La capienza minima deve essere un numero intero.");
                }
                if (capienzaMinima < 1) {
                    throw new AulaNonValidaException("La capienza minima deve essere almeno 1.");
                }
                for (Aula a : aule) {
                    if (a.getCapienza() >= capienzaMinima) {
                        risultati.add(a);
                    }
                }
                break;
        }
        return risultati;
    }

    /**
     * @brief Restituisce le aule prive di prenotazioni sovrapposte nella data e fascia oraria indicate (IF-1.6, NFC-2).
     * @param data Data per la quale verificare la disponibilità (DF-15.2).
     * @param oraInizio Ora di inizio della fascia richiesta.
     * @param oraFine Ora di fine della fascia richiesta (successiva a oraInizio per DF-15.3).
     * @return Lista delle aule disponibili nell'intervallo richiesto.
     * @throws ValidazioneException Se data o fascia oraria violano DF-15.2, DF-15.3 o DF-19.
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException {
        if (data == null || oraInizio == null || oraFine == null) {
            throw new AulaNonValidaException("Inserisci data, ora di inizio e ora di fine.");
        }
        if (!oraFine.isAfter(oraInizio)) {
            throw new AulaNonValidaException("L'ora di fine deve essere successiva all'ora di inizio.");
        }

        Set<Aula> occupate = new HashSet<>();
        if (registroPrenotazioni != null) {
            List<Prenotazione> prenotazioni = registroPrenotazioni.getElencoPrenotazioniOrdinate();
            if (prenotazioni != null) {
                FasciaOraria richiesta = new FasciaOraria(oraInizio, oraFine);
                for (Prenotazione p : prenotazioni) {
                    if (p.getDateOccorrenze() != null
                            && p.getDateOccorrenze().contains(data)
                            && p.getFasciaOraria() != null
                            && p.getFasciaOraria().siSovrappone(richiesta)) {
                        occupate.add(p.getAula());
                    }
                }
            }
        }

        List<Aula> disponibili = new ArrayList<>();
        for (Aula a : aule) {
            if (!occupate.contains(a)) {
                disponibili.add(a);
            }
        }
        return disponibili;
    }

    /**
     * @brief Verifica che esista un'aula registrata con il codice specificato (case-insensitive, A-2).
     * @param codice Codice da ricercare.
     * @return true se il codice è già presente in archivio, false altrimenti.
     */
    public boolean esisteCodice(String codice) {
                return trovaIndicePerCodice(codice) != -1;
    }

    private int trovaIndicePerCodice(String codice) {
        if (codice == null) {
            return -1;
        }
        String norm = codice.trim();
        for (int i = 0; i < aule.size(); i++) {
            if (aule.get(i).getCodice().equalsIgnoreCase(norm)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * @brief Esegue la validazione formale dei campi di un'aula secondo i requisiti DF-8, DF-10 e DF-11.
     * @param aula Aula da validare.
     * @throws ValidazioneException Se almeno un campo viola i vincoli previsti.
     */
    private void validaDatiAula(Aula aula) throws ValidazioneException {
                if (aula == null) {
            throw new AulaNonValidaException("Dati aula mancanti.");
        }
        if (aula.getCodice() == null || aula.getCodice().trim().isEmpty()) {
            throw new AulaNonValidaException("Il codice identificativo dell'aula è obbligatorio.");
        }
        if (aula.getNome() == null || aula.getNome().trim().isEmpty()) {
            throw new AulaNonValidaException("Il nome dell'aula è obbligatorio.");
        }
        if (aula.getEdificio() == null || aula.getEdificio().trim().isEmpty()) {
            throw new AulaNonValidaException("L'edificio dell'aula è obbligatorio.");
        }
        if (aula.getCodice().contains(SEPARATORE)
                || aula.getNome().contains(SEPARATORE)
                || aula.getEdificio().contains(SEPARATORE)) {
            throw new AulaNonValidaException("I campi testuali non possono contenere il carattere ';'.");
        }
        if (aula.getCapienza() < 1) {
            throw new AulaNonValidaException("La capienza deve essere un numero intero maggiore o uguale a 1.");
        }
    }
    }
