package it.unisa.diem.softeng.Esterno;

import it.unisa.diem.softeng.CriterioOrdinamento;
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
        if (emailNorm == null || emailNorm.isEmpty() || !emailNorm.contains("@")) {
            throw new DocenteNonValidoException("L'e-mail istituzionale non è valida.");
        }
    }

    /**
     * @brief Aggiunge un nuovo docente all'archivio (IF-2.1).
     * @param d Oggetto Docente da inserire nella mappa.
     * @throws DocenteNonValidoException Se i dati non sono validi o l'e-mail è già presente.
     */
    public void aggiungiDocente(Docente d) throws DocenteNonValidoException {
        validaDocente(d);

        String chiave = normalizzaEmail(d.getEmail());
        if (docente.containsKey(chiave)) {
            throw new DocenteNonValidoException("Esiste già un docente con e-mail: " + d.getEmail());
        }

        d.setNome(d.getNome().trim());
        d.setCognome(d.getCognome().trim());
        d.setEmail(d.getEmail().trim());
        docente.put(chiave, d);
    }

    /**
     * @brief Modifica i dati di un docente esistente, aggiornando anche la chiave in caso di cambio e-mail (IF-2.2, A-4).
     * @param vecchiaEmail E-mail istituzionale attuale del docente (chiave corrente nella mappa).
     * @param nuoviDati Oggetto Docente contenente i dati aggiornati.
     * @throws DocenteNonValidoException Se il docente non esiste, i dati non sono validi o la nuova e-mail è già in uso.
     */
    public void modificaDocente(String vecchiaEmail, Docente nuoviDati) throws DocenteNonValidoException {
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
        esistente.setNome(nuoviDati.getNome().trim());
        esistente.setCognome(nuoviDati.getCognome().trim());
        esistente.setEmail(nuoviDati.getEmail().trim());

        if (!vecchiaChiave.equals(nuovaChiave)) {
            docente.remove(vecchiaChiave);
            docente.put(nuovaChiave, esistente);
        }
    }

    /**
     * @brief Rimuove un docente dall'archivio tramite la sua e-mail istituzionale (IF-2.3, A-5).
     * @param email E-mail istituzionale del docente da rimuovere.
     * @throws DocenteNonValidoException Se l'e-mail non è presente in archivio.
     */
    public void rimuoviDocente(String email) throws DocenteNonValidoException {
        String chiave = normalizzaEmail(email);
        if (chiave == null || !docente.containsKey(chiave)) {
            throw new DocenteNonValidoException("Nessun docente trovato con e-mail: " + email);
        }
        docente.remove(chiave);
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
