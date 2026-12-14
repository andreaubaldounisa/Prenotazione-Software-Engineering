package it.unisa.diem.softeng.Esterno;

import it.unisa.diem.softeng.CriterioOrdinamento;
import it.unisa.diem.softeng.Configurazione;
import it.unisa.diem.softeng.SupportoFile;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import java.io.File;
import it.unisa.diem.softeng.Eccezioni.DocenteNonValidoException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * @brief Archivio per la memorizzazione e gestione dei docenti (BF-2).
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioDocenti {

    /** @brief Mappa dei docenti indicizzati per e-mail istituzionale normalizzata (DF-3). */
    private final Map<String, Docente> docente = new HashMap<>();

    /** @brief File di persistenza (DF-17); null per un archivio solo in memoria (test). */
    private final File file;
    /** @brief Configurazione per il controllo del dominio istituzionale (DF-5); può essere null. */
    private final Configurazione configurazione;

    /** @brief Crea un archivio solo in memoria. */
    public ArchivioDocenti() {
        this.file = null;
        this.configurazione = null;
    }

    /**
     * @brief Crea un archivio su file; i dati si leggono con caricaDaFile().
     * @param file File dei docenti.
     * @param configurazione Configurazione con il dominio istituzionale.
     * @pre file != null && configurazione != null.
     */
    public ArchivioDocenti(File file, Configurazione configurazione) {
        if (file == null || configurazione == null) {
            throw new IllegalArgumentException("File e configurazione sono obbligatori.");
        }
        this.file = file;
        this.configurazione = configurazione;
    }

    /**
     * @brief Carica i docenti dal file (formato: numero N, poi nome, cognome, e-mail per ognuno).
     * @throws ArchivioException Se il file è illeggibile o non conforme (NFC-19).
     */
    public void caricaDaFile() throws ArchivioException {
        if (file == null || !file.exists()) {
            return;
        }
        List<String> righe = SupportoFile.leggi(file);
        Map<String, Docente> letti = new HashMap<>();
        try {
            int n = Integer.parseInt(righe.get(0).trim());
            if (n < 0 || righe.size() != 1L + 3L * n) {
                throw new ArchivioException("Il file " + file.getPath() + " non è conforme al formato atteso.");
            }
            for (int i = 0; i < n; i++) {
                Docente d = new Docente(righe.get(1 + 3 * i), righe.get(2 + 3 * i), righe.get(3 + 3 * i));
                if (normalizzaEmail(d.getEmail()).isEmpty() || letti.put(normalizzaEmail(d.getEmail()), d) != null) {
                    throw new ArchivioException("Il file " + file.getPath() + " contiene e-mail vuote o ripetute.");
                }
            }
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            throw new ArchivioException("Il file " + file.getPath() + " non è conforme al formato atteso.", e);
        }
        docente.clear();
        docente.putAll(letti);
    }

    private void salvaSuFile() throws ArchivioException {
        if (file == null) {
            return;
        }
        List<String> righe = new ArrayList<>();
        righe.add(String.valueOf(docente.size()));
        for (Docente d : docente.values()) {
            righe.add(d.getNome());
            righe.add(d.getCognome());
            righe.add(d.getEmail());
        }
        SupportoFile.scriviInSicurezza(file, righe);
    }

    /**
     * @brief Normalizza l'e-mail rimuovendo spazi esterni e convertendo in minuscolo.
     * @param email E-mail da normalizzare.
     * @return E-mail normalizzata, oppure null se email è null.
     */
    private static String normalizzaEmail(String email) {
        if (email == null) {
            return null;
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }

    /**
     * @brief Normalizza una stringa per confronti e ordinamenti (trim e minuscolo).
     * @param testo Stringa da normalizzare.
     * @return Stringa normalizzata, oppure stringa vuota se null.
     */
    private static String normalizzaTesto(String testo) {
        if (testo == null) {
            return "";
        }
        return testo.trim().toLowerCase(Locale.ROOT);
    }

    /**
     * @brief Valida i campi obbligatori e la validità minima dell'e-mail di un docente.
     * @param d Oggetto Docente da validare.
     * @throws DocenteNonValidoException Se il docente è null o mancano/sono non validi nome, cognome o e-mail.
     */
    private void validaDocente(Docente d) throws DocenteNonValidoException {
        if (d == null) {
            throw new DocenteNonValidoException("Il docente non può essere null.");
        }
        if (normalizzaTesto(d.getNome()).isEmpty()) {
            throw new DocenteNonValidoException("Il nome del docente è obbligatorio.");
        }
        if (normalizzaTesto(d.getCognome()).isEmpty()) {
            throw new DocenteNonValidoException("Il cognome del docente è obbligatorio.");
        }
        String emailNorm = normalizzaEmail(d.getEmail());
        int chiocciola = emailNorm == null ? -1 : emailNorm.indexOf('@');
        if (chiocciola <= 0 || chiocciola != emailNorm.lastIndexOf('@') || emailNorm.contains(" ")
                || !Configurazione.isDominioValido(emailNorm.substring(chiocciola + 1))) {
            throw new DocenteNonValidoException("L'e-mail non è valida.");
        }
        if (configurazione != null && !configurazione.isEmailIstituzionale(emailNorm)) {
            throw new DocenteNonValidoException("L'e-mail non appartiene al dominio istituzionale.");
        }
        if ((d.getNome() + d.getCognome() + d.getEmail()).matches("(?s).*[\\r\\n].*")) {
            throw new DocenteNonValidoException("I dati del docente non possono contenere a capo.");
        }
    }

    /**
     * @brief Aggiunge un nuovo docente all'archivio (IF-2.1).
     * @param d Oggetto Docente da inserire nella mappa.
     * @throws DocenteNonValidoException Se i dati non sono validi o l'e-mail è già presente.
     */
    public void aggiungiDocente(Docente d) throws DocenteNonValidoException, ArchivioException {
        validaDocente(d);

        String chiave = normalizzaEmail(d.getEmail());
        if (docente.containsKey(chiave)) {
            throw new DocenteNonValidoException("Esiste già un docente con e-mail: " + d.getEmail());
        }

        d.setNome(d.getNome().trim());
        d.setCognome(d.getCognome().trim());
        d.setEmail(d.getEmail().trim());
        docente.put(chiave, d);
        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            docente.remove(chiave);
            throw e;
        }
    }

    /**
     * @brief Modifica i dati di un docente esistente, aggiornando anche la chiave in caso di cambio e-mail (IF-2.2, A-4).
     * @param vecchiaEmail E-mail istituzionale attuale del docente (chiave corrente nella mappa).
     * @param nuoviDati Oggetto Docente contenente i dati aggiornati.
     * @throws DocenteNonValidoException Se il docente non esiste, i dati non sono validi o la nuova e-mail è già in uso.
     */
    public void modificaDocente(String vecchiaEmail, Docente nuoviDati) throws DocenteNonValidoException, ArchivioException {
        String vecchiaChiave = normalizzaEmail(vecchiaEmail);
        if (vecchiaChiave == null || !docente.containsKey(vecchiaChiave)) {
            throw new DocenteNonValidoException("Docente non trovato con e-mail: " + vecchiaEmail);
        }

        validaDocente(nuoviDati);

        String nuovaChiave = normalizzaEmail(nuoviDati.getEmail());
        if (!vecchiaChiave.equals(nuovaChiave) && docente.containsKey(nuovaChiave)) {
            throw new DocenteNonValidoException("La nuova e-mail è già associata a un altro docente.");
        }

        Docente esistente = docente.get(vecchiaChiave);
        Docente precedente = new Docente(esistente.getNome(), esistente.getCognome(), esistente.getEmail());

        applicaDati(esistente, nuoviDati);
        if (!vecchiaChiave.equals(nuovaChiave)) {
            docente.remove(vecchiaChiave);
            docente.put(nuovaChiave, esistente);
        }

        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            if (!vecchiaChiave.equals(nuovaChiave)) {
                docente.remove(nuovaChiave);
                docente.put(vecchiaChiave, esistente);
            }
            applicaDati(esistente, precedente);
            throw e;
        }
    }

    private void applicaDati(Docente target, Docente sorgente) {
        target.setNome(sorgente.getNome().trim());
        target.setCognome(sorgente.getCognome().trim());
        target.setEmail(sorgente.getEmail().trim());
    }

    // modifica l'istanza condivisa con le prenotazioni (A-4) e riallinea la chiave
    private void aggiorna(Docente esistente, Docente dati) {
        docente.remove(normalizzaEmail(esistente.getEmail()));
        esistente.setNome(dati.getNome().trim());
        esistente.setCognome(dati.getCognome().trim());
        esistente.setEmail(dati.getEmail().trim());
        docente.put(normalizzaEmail(esistente.getEmail()), esistente);
    }

    /**
     * @brief Rimuove un docente dall'archivio tramite la sua e-mail istituzionale (IF-2.3, A-5).
     * @param email E-mail istituzionale del docente da rimuovere.
     * @throws DocenteNonValidoException Se l'e-mail non è presente in archivio.
     */
    public void rimuoviDocente(String email) throws DocenteNonValidoException, ArchivioException {
        String chiave = normalizzaEmail(email);
        if (chiave == null || !docente.containsKey(chiave)) {
            throw new DocenteNonValidoException("Nessun docente trovato con e-mail: " + email);
        }
        Docente rimosso = docente.remove(chiave);
        try {
            salvaSuFile();
        } catch (ArchivioException e) {
            docente.put(chiave, rimosso);
            throw e;
        }
    }

    /**
     * @brief Restituisce l'elenco completo dei docenti ordinato secondo il criterio specificato (IF-2.4).
     * @param criterio Criterio di ordinamento (COGNOME o NOME); se null, ordina per cognome.
     * @return Lista ordinata dei docenti presenti in archivio.
     */
    public List<Docente> getListaDocenti(CriterioOrdinamento criterio) {
        List<Docente> risultato = new ArrayList<>(docente.values());
        CriterioOrdinamento effettivo = (criterio == null) ? CriterioOrdinamento.COGNOME : criterio;

        Comparator<Docente> comparator;
        if (effettivo == CriterioOrdinamento.NOME) {
            comparator = Comparator
                    .comparing((Docente d) -> normalizzaTesto(d.getNome()))
                    .thenComparing(d -> normalizzaTesto(d.getCognome()))
                    .thenComparing(d -> normalizzaEmail(d.getEmail()));
        } else {
            comparator = Comparator
                    .comparing((Docente d) -> normalizzaTesto(d.getCognome()))
                    .thenComparing(d -> normalizzaTesto(d.getNome()))
                    .thenComparing(d -> normalizzaEmail(d.getEmail()));
        }

        risultato.sort(comparator);
        return risultato;
    }

    /**
     * @brief Cerca tutti i docenti il cui cognome corrisponde al valore indicato (IF-2.5, A-2).
     * @param cognome Cognome da ricercare (confronto case-insensitive senza spazi esterni).
     * @return Lista dei docenti che corrispondono al cognome cercato.
     */
    public List<Docente> cercaPerCognome(String cognome) {
        String target = normalizzaTesto(cognome);
        List<Docente> risultati = new ArrayList<>();
        if (target.isEmpty()) {
            return risultati;
        }
        for (Docente d : docente.values()) {
            if (normalizzaTesto(d.getCognome()).equals(target)) {
                risultati.add(d);
            }
        }
        return risultati;
    }

    /**
     * @brief Cerca un docente tramite la sua e-mail istituzionale (IF-2.5, A-2).
     * @param email E-mail istituzionale da ricercare (chiave della mappa).
     * @return Il docente corrispondente, oppure null se non presente in archivio.
     */
    public Docente cercaPerEmail(String email) {
        String chiave = normalizzaEmail(email);
        if (chiave == null) {
            return null;
        }
        return docente.get(chiave);
    }
}