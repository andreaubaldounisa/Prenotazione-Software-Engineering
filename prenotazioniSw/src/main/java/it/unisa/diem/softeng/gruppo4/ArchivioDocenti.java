package it.unisa.diem.softeng.gruppo4;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @class ArchivioDocenti
 * @brief Gestisce l'archivio in memoria dei docenti del dipartimento (BF-2).
 *
 * I docenti sono indicizzati tramite la loro e-mail istituzionale normalizzata
 * per garantire l'unicità (DF-3, A-2) e l'accesso diretto.
 */
public class ArchivioDocenti {

    /** @brief Mappa dei docenti indicizzati per e-mail istituzionale. */
    private final Map<String, Docente> docente = new HashMap<>();

    /**
     * @brief Aggiunge un nuovo docente all'archivio (IF-2.1).
     * @param d Oggetto Docente da inserire nella mappa.
     */
    public void aggiungiDocente(Docente d) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Modifica i dati di un docente esistente, aggiornando anche la chiave in caso di cambio e-mail (IF-2.2, A-4).
     * @param vecchiaEmail E-mail istituzionale attuale del docente (chiave corrente nella mappa).
     * @param nuoviDati Oggetto Docente contenente i dati aggiornati.
     */
    public void modificaDocente(String vecchiaEmail, Docente nuoviDati) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Rimuove un docente dall'archivio tramite la sua e-mail istituzionale (IF-2.3, A-5).
     * @param email E-mail istituzionale del docente da rimuovere.
     */
    public void rimuoviDocente(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'elenco completo dei docenti ordinato secondo il criterio specificato (IF-2.4).
     * @param criterio Criterio di ordinamento (COGNOME o NOME); se null, ordina per cognome.
     * @return Lista ordinata dei docenti presenti in archivio.
     */
    public List<Docente> getListaDocenti(CriterioOrdinamento criterio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca tutti i docenti il cui cognome corrisponde al valore indicato (IF-2.5, A-2).
     * @param cognome Cognome da ricercare (confronto case-insensitive senza spazi esterni).
     * @return Lista dei docenti che corrispondono al cognome cercato.
     */
    public List<Docente> cercaPerCognome(String cognome) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca un docente tramite la sua e-mail istituzionale (IF-2.5, A-2).
     * @param email E-mail istituzionale da ricercare (chiave della mappa).
     * @return Il docente corrispondente, oppure null se non presente in archivio.
     */
    public Docente cercaPerEmail(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }
}