/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Persistenza.*;
import it.unisa.diem.softeng.Esterno.*;

/**
 *
 * @author Franc
 */
public class DocenteController {

    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

    private final DocenteView view;
    private final ArchivioDocenti archivioDocenti;
    private final ArchivioPrenotazioniFile archivioPrenotazioni;
    private final RegistroPrenotazioni registroPrenotazioni;
    private final Dialoghi dialoghi;

    private List<Docente> listaCorrente = new ArrayList<>();
    private CriterioOrdinamento criterioCorrente = CriterioOrdinamento.COGNOME;

    /**
     * @brief Costruisce il controller associando vista, archivi e dialoghi.
     * @param view Vista della gestione docenti.
     * @param archivioDocenti Archivio dei docenti.
     * @param archivioPrenotazioni Archivio delle prenotazioni per controlli di integrità.
     * @param registroPrenotazioni Registro delle prenotazioni.
     * @param dialoghi Gestore dei dialoghi utente.
     */
    public DocenteController(DocenteView view, ArchivioDocenti archivioDocenti, ArchivioPrenotazioniFile archivioPrenotazioni, RegistroPrenotazioni registroPrenotazioni, Dialoghi dialoghi) {
        this.view = view;
        this.archivioDocenti = archivioDocenti;
        this.archivioPrenotazioni = archivioPrenotazioni;
        this.registroPrenotazioni = registroPrenotazioni;
        this.dialoghi = dialoghi;
        this.view.setController(this);
        visualizzaListaDocenti();
    }

    /**
     * @brief UC-08: Aggiunge un nuovo docente tramite ArchivioDocenti e aggiorna la vista.
     * @param nome Nome del docente.
     * @param cognome Cognome del docente.
     * @param email E-mail istituzionale del docente.
     */
    public void aggiungiDocente(String nome, String cognome, String email) {
        try {
            Docente nuovoDocente = new Docente(nome, cognome, email);
            archivioDocenti.aggiungiDocente(nuovoDocente);
            view.aggiornaView();
            visualizzaListaDocenti();
            view.mostraStato("Docente aggiunto");
            Dialoghi.mostraInfo("Docente aggiunto");
        } catch (ValidazioneException | ArchivioException e) {
            view.mostraStato(e.getMessage());
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            view.mostraStato(MESSAGGIO_GENERICO);
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    /**
     * @brief UC-09: Modifica i dati di un docente e aggiorna automaticamente l'archivio prenotazioni se cambia l'e-mail.
     * @param vecchiaEmail E-mail istituzionale attuale del docente.
     * @param nuoviDati Oggetto contenente i dati aggiornati del docente.
     */
    public void modificaDocente(String vecchiaEmail, Docente nuoviDati) {
        try {
            archivioDocenti.modificaDocente(vecchiaEmail, nuoviDati);
            view.aggiornaView();
            visualizzaListaDocenti();
            view.mostraStato("Docente modificato");
            Dialoghi.mostraInfo("Docente modificato");
        } catch (ValidazioneException | ArchivioException e) {
            view.mostraStato(e.getMessage());
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            view.mostraStato(MESSAGGIO_GENERICO);
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    /**
     * @brief UC-10: Rimuove un docente previa conferma e controllo di integrità sulle prenotazioni.
     * @param docente Docente da rimuovere.
     */
    public void rimuoviDocente(Docente docente) {
        if (docente == null) {
            return;
        }
        boolean confermato = Dialoghi.chiediConferma("Eliminare il docente?");
        if (!confermato) {
            return;
        }

        try {
            if (registroPrenotazioni != null && registroPrenotazioni.haPrenotazioniAttivePerDocente(docente)) {
                throw new DocenteNonValidoException("Impossibile eliminare il docente: ha prenotazioni attive o future.");
            }
            archivioDocenti.rimuoviDocente(docente.getEmail());
            if (registroPrenotazioni != null) {
                registroPrenotazioni.rimuoviPrenotazioniPerDocente(docente);
            }
            view.aggiornaView();
            visualizzaListaDocenti();
            view.mostraStato("Docente rimosso");
            Dialoghi.mostraInfo("Docente rimosso");
        } catch (ValidazioneException | ArchivioException e) {
            view.mostraStato(e.getMessage());
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            view.mostraStato(MESSAGGIO_GENERICO);
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    /**
     * @brief UC-11: Recupera la lista docenti e aggiorna la vista (o segnala archivio vuoto).
     */
    public void visualizzaListaDocenti() {
        List<Docente> listaDocenti = archivioDocenti.getListaDocenti(criterioCorrente);
        this.listaCorrente = new ArrayList<>(listaDocenti);

        if (listaDocenti.isEmpty()) {
            view.mostraListaVuota();
            view.mostraStato("Nessun docente presente in archivio");
        } else {
            view.mostraListaDocenti(listaDocenti);
            view.mostraStato("Nuovo docente: l'e-mail deve essere univoca");
        }
    }

    /**
     * @brief UC-11: Ordina i docenti secondo il criterio indicato (COGNOME o NOME).
     * @param criterio Criterio di ordinamento.
     */
    public void ordinaDocenti(String criterio) {
        CriterioOrdinamento parsed = parseCriterio(criterio);
        List<Docente> listaOrdinata = ordinaPerCriterio(listaCorrente, parsed);
        this.criterioCorrente = parsed;
        view.aggiornaLista(listaOrdinata);
    }

    /**
     * @brief Ordina una lista di docenti in base al criterio specificato.
     * @param listaDocenti Lista da ordinare.
     * @param criterio Criterio di ordinamento.
     * @return Lista ordinata.
     */
    public List<Docente> ordinaPerCriterio(List<Docente> listaDocenti, CriterioOrdinamento criterio) {
        List<Docente> base = (listaDocenti == null || listaDocenti.isEmpty())
                ? archivioDocenti.getListaDocenti(criterio)
                : listaDocenti;
        List<Docente> copia = new ArrayList<>(base);
        CriterioOrdinamento effettivo = (criterio == null) ? CriterioOrdinamento.COGNOME : criterio;

        copia.sort((d1, d2) -> {
            if (effettivo == CriterioOrdinamento.NOME) {
                int cmpNome = normalizza(d1.getNome()).compareTo(normalizza(d2.getNome()));
                if (cmpNome != 0) {
                    return cmpNome;
                }
                return normalizza(d1.getCognome()).compareTo(normalizza(d2.getCognome()));
            } else {
                int cmpCognome = normalizza(d1.getCognome()).compareTo(normalizza(d2.getCognome()));
                if (cmpCognome != 0) {
                    return cmpCognome;
                }
                return normalizza(d1.getNome()).compareTo(normalizza(d2.getNome()));
            }
        });
        return copia;
    }

    /**
     * @brief UC-12: Cerca docenti per cognome o e-mail e mostra i risultati oppure l'errore.
     * @param criterio Criterio di ricerca (cognome o e-mail).
     */
    public void cercaDocenti(String criterio) {
        try {
            if (criterio == null || criterio.trim().isEmpty()) {
                throw new DocenteNonValidoException("Inserire un cognome o un'e-mail da cercare.");
            }

            String trimmed = criterio.trim();
            List<Docente> risultatiRicerca = new ArrayList<>();

            if (trimmed.contains("@")) {
                Docente trovato = archivioDocenti.cercaPerEmail(trimmed);
                if (trovato != null) {
                    risultatiRicerca.add(trovato);
                }
            } else {
                risultatiRicerca.addAll(archivioDocenti.cercaPerCognome(trimmed));
                Docente perEmail = archivioDocenti.cercaPerEmail(trimmed);
                if (perEmail != null && !risultatiRicerca.contains(perEmail)) {
                    risultatiRicerca.add(perEmail);
                }
            }

            if (risultatiRicerca.isEmpty()) {
                throw new DocenteNonValidoException("Nessun docente trovato per: " + trimmed);
            }

            view.mostraDocentiFiltrati(risultatiRicerca);
        } catch (DocenteNonValidoException e) {
            view.mostraStato(e.getMessage());
            Dialoghi.mostraErrore(e.getMessage());
        }
    }

    private static CriterioOrdinamento parseCriterio(String criterio) {
        if (criterio == null) {
            return CriterioOrdinamento.COGNOME;
        }
        String upper = criterio.trim().toUpperCase(Locale.ROOT);
        if ("NOME".equals(upper)) {
            return CriterioOrdinamento.NOME;
        }
        return CriterioOrdinamento.COGNOME;
    }

    private static String normalizza(String s) {
        return s == null ? "" : s.trim().toLowerCase(Locale.ROOT);
    }
}