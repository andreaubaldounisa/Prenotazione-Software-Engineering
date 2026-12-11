/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Esterno;

import it.unisa.diem.softeng.CriterioOrdinamento;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @brief Archivio per la memorizzazione dei docenti
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioDocenti {

    /** @brief Mappa dei docenti indicizzati per e-mail istituzionale. */
    private final Map<String, it.unisa.diem.softeng.Esterno.Docente> docente = new HashMap<>();

    /**
     * @brief Aggiunge un nuovo docente all'archivio (IF-2.1).
     * @param d Oggetto Docente da inserire nella mappa.
     */
    public void aggiungiDocente(it.unisa.diem.softeng.Esterno.Docente d) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Modifica i dati di un docente esistente, aggiornando anche la chiave in caso di cambio e-mail (IF-2.2, A-4).
     * @param vecchiaEmail E-mail istituzionale attuale del docente (chiave corrente nella mappa).
     * @param nuoviDati Oggetto Docente contenente i dati aggiornati.
     */
    public void modificaDocente(String vecchiaEmail, it.unisa.diem.softeng.Esterno.Docente nuoviDati) {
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
    public List<it.unisa.diem.softeng.Esterno.Docente> getListaDocenti(CriterioOrdinamento criterio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca tutti i docenti il cui cognome corrisponde al valore indicato (IF-2.5, A-2).
     * @param cognome Cognome da ricercare (confronto case-insensitive senza spazi esterni).
     * @return Lista dei docenti che corrispondono al cognome cercato.
     */
    public List<it.unisa.diem.softeng.Esterno.Docente> cercaPerCognome(String cognome) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Cerca un docente tramite la sua e-mail istituzionale (IF-2.5, A-2).
     * @param email E-mail istituzionale da ricercare (chiave della mappa).
     * @return Il docente corrispondente, oppure null se non presente in archivio.
     */
    public it.unisa.diem.softeng.Esterno.Docente cercaPerEmail(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
