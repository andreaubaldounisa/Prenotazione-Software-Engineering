package it.unisa.diem.softeng.Controller;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Notifica.*;
import it.unisa.diem.softeng.Persistenza.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.PrenotazioneView.*;
import it.unisa.diem.softeng.PrenotazioneView.PrenotazioneView.RigaPrenotazione;
import it.unisa.diem.softeng.CriterioOrdinamento;
import it.unisa.diem.softeng.Dialoghi;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import javafx.beans.binding.Bindings;

/**
 * @brief Controller della vista per l'inserimento e la modifica di una prenotazione.
 * Gestisce il popolamento dei campi, i binding di validazione UI, la creazione/modifica
 * delle prenotazioni sul RegistroPrenotazioni e l'invio della ricevuta (cfr. IF-3.1 - IF-3.3, UI-1, UI-4, DF-14).
 * @invariant view != null && model != null && aule != null && docenti != null && notificatore != null && onSalvato != null
 * @see IF-3.1
 * @see IF-3.2
 * @see IF-3.3
 * @see IF-3.9
 * @see DF-14
 * @see NFC-25
 * @see NFC-26
 * @see UI-1
 * @see UI-4
 * @author Andrea Ubaldo Buscetto
 */
public class FormPrenotazioneController
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private FormPrenotazioneView view;
    private RegistroPrenotazioni model;
    private ArchivioAule aule;
    private ArchivioDocenti docenti;
    private Notificatore notificatore;
    private Runnable onSalvato;

    /**
     * @brief Riferimento alla prenotazione originale in caso di modifica (è null quando si è in modalità inserimento).
     */
    private Prenotazione daModificare;

    /**
     * @brief Costruttore con parametri.
     * @param[in] view Vista di FormPrenotazioneView.
     * @param[in] model Archivio delle prenotazioni.
     * @param[in] aule Archivio delle aule.
     * @param[in] docenti Archivio dei docenti.
     * @param[in] notificatore Per l'invio delle ricevute.
     * @param[in] onSalvato .
     * @pre view != null && model != null && aule != null && docenti != null && notificatore != null && onSalvato != null.
     * @post L'istanza è inizializzata, i campi sono popolati e i binding sono attivi.
     */
    public FormPrenotazioneController(FormPrenotazioneView view, RegistroPrenotazioni model, ArchivioAule aule, ArchivioDocenti docenti, Notificatore notificatore, Runnable onSalvato)
    {
        if (view == null || model == null || aule == null || docenti == null || onSalvato == null || notificatore == null)
            throw new IllegalArgumentException("Gli argomenti non possono essere null.");
        
        this.view = view;
        this.model = model;
        this.aule = aule;
        this.docenti = docenti;
        this.notificatore = notificatore;
        this.onSalvato = onSalvato; //Codice da eseguire (Runnable) al momento del salvataggio (aggiorna la tabella)
        
        startBindings();
        setBehaviors();
    }

    /*
    ===========================================
    Configurazione binding:
    ===========================================
    */
    /**
     * @brief Collega le property della view ad altre proprietà.
     * Attiva dpDataTermine solo se è selezionata la ricorrenza (UI-1) e mantiene btSalva
     * disabilitato fin quando i campi obbligatori non sono compilati (DF-14).
     * @pre view != null && aule != null && docenti != null.
     * @post I controlli del form sono popolati e vincolati alle property.
     */
    private void startBindings()
    {
        view.setAule(aule.getTutteLeAule());
        view.setDocenti(docenti.getListaDocenti(CriterioOrdinamento.COGNOME));

        //La data di termine serve solo per le serie
        view.dpDataTermineSetDisableProperty(view.getRbRicorrenteSelectedProperty().not());

        //Salva è disabilitato finché mancano dei campi obbligatori
        view.btSalvaSetDisableProperty(Bindings.createBooleanBinding(() -> view.getCbAulaValueProperty().get() == null
                || view.getCbDocenteValueProperty().get() == null || view.getCbTipoAttivitaValueProperty().get() == null
                || view.getTfDenominazioneTextProperty().get() == null || view.getTfDenominazioneTextProperty().get().isEmpty()                || view.getDpDataInizioValueProperty().get() == null
                || (view.getRbRicorrenteSelectedProperty().get()  && view.getDpDataTermineValueProperty().get() == null)
                || view.getTfOraInizioTextProperty().get() == null || view.getTfOraInizioTextProperty().get().isEmpty()
                || view.getTfOraFineTextProperty().get() == null || view.getTfOraFineTextProperty().get().isEmpty(),
                view.getCbAulaValueProperty(), view.getCbDocenteValueProperty(), view.getCbTipoAttivitaValueProperty(),
                view.getTfDenominazioneTextProperty(), view.getDpDataInizioValueProperty(),
                view.getDpDataTermineValueProperty(), view.getRbRicorrenteSelectedProperty(),
                view.getTfOraInizioTextProperty(), view.getTfOraFineTextProperty()));
    }

    /**
     * @brief Imposta i comportamenti dei pulsanti Salva e Annulla della view.
     * @pre view != null.
     * @post Sono associati gli handler adatti per i pulsanti di salvataggio ed annullamento dell'operazione.
     */
    private void setBehaviors()
    {
        view.btSalvaSetOnAction(e -> onSalva());
        view.btAnnullaSetOnAction(e -> view.chiudi());
    }

    /*
    =============================================
    Metodi di utilità:
    =============================================
    */
    /**
     * @brief Precompila i campi del form (UI-4, IF-3.3).
     * Blocca la tipologia della prenotazione (singola/ricorrente) e, per una serie già iniziata,
     * impedisce la modifica della data di inizio.
     * @param[in] riga Riga della tabella corrispondente alla prenotazione da modificare.
     * @pre riga != null && riga.getPrenotazione() != null && view != null.
     * @post daModificare è valorizzato, i campi del form sono precompilati e i campi non modificabili sono bloccati.
     */
    public void avviaModifica(RigaPrenotazione riga)
    {
        if (riga == null || riga.getPrenotazione() == null) throw new IllegalArgumentException("La riga deve essere valorizzata!");
        daModificare = riga.getPrenotazione();

        //Imposta i campi del form
        view.getRbRicorrenteSelectedProperty().set(daModificare.isRicorrente());
        view.getCbAulaValueProperty().set(daModificare.getAula());
        view.getCbDocenteValueProperty().set(daModificare.getDocente());
        view.getCbTipoAttivitaValueProperty().set(daModificare.getTipoAttivita());
        view.getTfDenominazioneTextProperty().set(daModificare.getDenominazioneAttivita());
        view.getDpDataInizioValueProperty().set(daModificare.getDataInizio());
        view.getTfOraInizioTextProperty().set(daModificare.getFasciaOraria().getOraInizio().toString());
        view.getTfOraFineTextProperty().set(daModificare.getFasciaOraria().getOraFine().toString());
        if (daModificare.isRicorrente()) //Compila la data di termine solo se la prenotazione è ricorrente
        {
            view.getDpDataTermineValueProperty().set(((PrenotazioneRicorrente) daModificare).getDataTermine());
        }
        boolean serieIniziata = daModificare.isRicorrente() &&
                daModificare.getStato(Clock.systemDefaultZone()) != StatoPrenotazione.FUTURA;
        view.setCampiModificabili(false, !serieIniziata); //La data di inizio è modificabile solo se la prenotazione è ricorrente
            //e non iniziata
    }

    /**
     * @brief Legge le property della view e costruisce un'istanza di PrenotazioneSingola o PrenotazioneRicorrente.
     * @pre view != null.
     * @post Lo stato della view non viene modificato.
     * @return Nuova istanza di Prenotazione configurata con i valori inseriti nel modulo.
     */
    private Prenotazione costruisciPrenotazione()
    {
        FasciaOraria fascia = new FasciaOraria(LocalTime.parse(view.getTfOraInizioTextProperty().get()),
                LocalTime.parse(view.getTfOraFineTextProperty().get()));
        Aula aula = view.getCbAulaValueProperty().get();
        Docente docente = view.getCbDocenteValueProperty().get();
        TipoAttivita tipo = view.getCbTipoAttivitaValueProperty().get();
        String denominazione = view.getTfDenominazioneTextProperty().get();
        LocalDate inizio = view.getDpDataInizioValueProperty().get();

        if (view.getRbRicorrenteSelectedProperty().get())
        {
            return new PrenotazioneRicorrente(aula, docente, tipo, denominazione, fascia, inizio,
                    view.getDpDataTermineValueProperty().get());
        }
        return new PrenotazioneSingola(aula, docente, tipo, denominazione, fascia, inizio);
    }

    /**
     * @brief Avvia l'invio in background della ricevuta al docente (NFC-26).
     * In caso di fallimento (NotificaException), l'operazione in memoria/archivio resta salvata e viene mostrato un avviso all'utente (NFC-25).
     * @param[in] p Prenotazione oggetto della ricevuta.
     * @param[in] messaggio Testo del messaggio da includere nella ricevuta.
     * @pre p != null && messaggio != null && notificatore != null.
     * @post L'invio della ricevuta viene eseguito su un thread secondario.
     */
    private void inviaRicevuta(Prenotazione p, String messaggio)
    {
        try
        {
            notificatore.inviaRicevuta(p, messaggio);
        }
        catch(NotificaException ex)
        {
            Dialoghi.mostraInfo("Si è verificato un errore con le notifiche!");
        }
    }

    /*
    ===========================================
    Gestori degli eventi dei pulsanti:
    ===========================================
    */
    /**
     * @brief Gestisce il salvataggio della nuova prenotazione o della modifica effettuata (IF-3.1, IF-3.2, IF-3.3).
     * @pre view != null && model != null && onSalvato != null.
     * @post Se l'operazione ha successo, la prenotazione è salvata nel model, onSalvato viene eseguito e la vista viene chiusa.
     */
    private void onSalva()
    {
        Prenotazione nuova;

        try
        {
            nuova = costruisciPrenotazione();
        }
        catch (DateTimeParseException ex)
        {
            Dialoghi.mostraErrore("Le ore vanno scritte nel formato hh:mm (es. 09:00).");
            return;
        }
        catch (IllegalArgumentException ex)
        {
            Dialoghi.mostraErrore("Controllare i dati: l'ora di fine deve seguire quella di inizio e, "
                    + "per le serie, la data di termine quella di inizio.");
            return;
        }

        String messaggio;
        try
        {
            if (daModificare == null)
            {
                model.aggiungiPrenotazione(nuova);
                messaggio = "La prenotazione è stata registrata.";
            }
            else
            {
                model.modifica(nuova, daModificare);
                messaggio = "La prenotazione è stata modificata.";
            }
        }
        catch (ValidazioneException | SovrapposizioneException | PrenotazionePassataException | ArchivioException ex)
        {
            Dialoghi.mostraErrore(ex.getMessage());
            return;
        }
        catch (RuntimeException ex)
        {
            Dialoghi.mostraErrore("Operazione non riuscita. Riprova.");
            return;
        }

        onSalvato.run();
        Dialoghi.mostraInfo(messaggio);
        view.chiudi();

        inviaRicevuta(nuova, messaggio);
    }
}
