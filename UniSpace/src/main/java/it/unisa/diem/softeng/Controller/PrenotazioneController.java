package it.unisa.diem.softeng.Controller;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Filtri.*;
import it.unisa.diem.softeng.Notifica.*;
import it.unisa.diem.softeng.Persistenza.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.PrenotazioneView.*;
import it.unisa.diem.softeng.PrenotazioneView.PrenotazioneView.RigaPrenotazione;
import it.unisa.diem.softeng.Dialoghi;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * @brief Controller per scena PrenotazioneView
 * @invariant view != null && model != null && aule != null && docenti != null && notificatore != null && righe != null
 * @see IF-3.4
 * @see IF-3.5
 * @see IF-3.6
 * @see IF-3.7
 * @see IF-3.8
 * @see IF-3.9
 * @see NFC-25
 * @see NFC-26
 * @see UI-10
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneController
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final PrenotazioneView view;
    private final RegistroPrenotazioni model;
    private final ArchivioAule aule;
    private final ArchivioDocenti docenti;
    private final Notificatore notificatore;

    /**
     * @brief Lista osservabile mostrata dalla tabella delle prenotazioni.
     */
    private final ObservableList<RigaPrenotazione> righe;

    /**
     * @brief Costruttore con parametri.
     * @param[in] view Vista principale delle prenotazioni.
     * @param[in] model Registro centrale delle prenotazioni.
     * @param[in] aule Archivio delle aule.
     * @param[in] docenti Archivio dei docenti.
     * @param[in] notificatore Per l'invio delle ricevute.
     * @pre view != null && model != null && aule != null && docenti != null && notificatore != null.
     * @post L'istanza è inizializzata con i riferimenti indicati, i binding sono attivi e la tabella è popolata con quanto contenuto nella lista osservabile.
     */
    public PrenotazioneController(PrenotazioneView view, RegistroPrenotazioni model, ArchivioAule aule, ArchivioDocenti docenti, Notificatore notificatore)
    {
        if (view == null || model == null || aule == null || docenti == null || notificatore == null) throw new 
            IllegalArgumentException("Gli argomenti non possono essere null.");
        
        this.view = view;
        this.model = model;
        this.aule = aule;
        this.docenti = docenti;
        this.notificatore = notificatore;
        this.righe = FXCollections.observableArrayList();

        this.view.setPrenotazioni(this.righe);
        startBindings();
        setBehaviors();
        aggiornaTabella();
    }

    /*
    ===========================================
    Configurazione binding ed eventi:
    ===========================================
    */
    /**
     * @brief Collega le property della view con altre proprietà.
     * @pre view != null && righe != null.
     * @post I binding sono configurati.
     */
    private void startBindings()
    {
        // Abilita Modifica e Rimuovi Prenotazione solo quando una riga è selezionata
        view.btModificaPrenotazioneSetDisableProperty(view.tabellaSelectedItemProperty().isNull());
        view.btRimuoviPrenotazioneSetDisableProperty(view.tabellaSelectedItemProperty().isNull());

        // Abilita Rimuovi Occorrenza solo se è selezionata una riga relativa a una prenotazione ricorrente
        view.btRimuoviOccorrenzaSetDisableProperty(Bindings.createBooleanBinding(() ->
        {
            RigaPrenotazione selezionata = view.getPrenotazioneSelezionata();
            return selezionata == null || selezionata.getPrenotazione() == null //???
                    || !selezionata.getPrenotazione().isRicorrente();
        },
                view.tabellaSelectedItemProperty()));
    }

    /**
     * @brief Imposta i comportamenti dei pulsanti della view.
     * @pre view != null.
     * @post Ogni pulsante della view ha associato l'handler adatto.
     */
    private void setBehaviors()
    {
        view.btNuovaPrenotazioneSetOnAction(e -> apriForm(null));
        view.btModificaPrenotazioneSetOnAction(e -> onModificaPrenotazione());
        view.btRimuoviPrenotazioneSetOnAction(e -> onRimuoviPrenotazione());
        view.btRimuoviOccorrenzaSetOnAction(e -> onRimuoviOccorrenza());
        view.btCercaSetOnAction(e -> onCerca());
        view.btResetSetOnAction(e -> onReset());
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Legge le prenotazioni ordinate dal model e aggiorna la lista osservabile della tabella.
     * @pre model != null && righe != null.
     * @post La lista osservabile contiene le righe aggiornate delle prenotazioni in ordine cronologico.
     */
    private void aggiornaTabella()
    {
        righe.setAll(costruisciRighe(model.getElencoPrenotazioniOrdinate()));
    }

    /**
     * @brief Costruisce, dalla lista delle prenotazioni, le corrispondenti righe per la tabella.
     * @param[in] prenotazioni Lista di prenotazioni da convertire.
     * @pre prenotazioni != null.
     * @post Lo stato del model non viene modificato.
     * @return Lista di RigaPrenotazione.
     */
    private List<RigaPrenotazione> costruisciRighe(List<Prenotazione> prenotazioni)
    {
        List<RigaPrenotazione> risultato = new ArrayList<>();
        for (Prenotazione p : prenotazioni)
        {
            for (LocalDate data : p.getDateOccorrenze()) risultato.add(new RigaPrenotazione(p, data));
        }
        //Ordine cronologico delle occorrenze (IF-3.6, UI-3)
        risultato.sort(Comparator.comparing(RigaPrenotazione::getDataOccorrenza)
                .thenComparing(r -> r.getPrenotazione().getFasciaOraria().getOraInizio()));
        return risultato;
    }

    /**
     * @brief Legge i campi di ricerca compilati nella view e costruisce il filtro corrispondente.
     * @pre view != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Filtro adatto alla ricerca richiesta dall'utente.
     */
    private Filtrabile costruisciFiltro()
    {
        List<Filtrabile> filtri = new ArrayList<>();

        String inizio = testo(view.getTfStartHourTextProperty().get());
        String fine = testo(view.getTfEndHourTextProperty().get());
        if (!inizio.isEmpty() || !fine.isEmpty())
        {
            filtri.add(new FiltroFasciaOraria(new FasciaOraria(LocalTime.parse(inizio), LocalTime.parse(fine))));
        }
        String codice = testo(view.getTfCodiceAulaTextProperty().get());
        if (!codice.isEmpty())
        {
            Aula aula = aule.cercaPerCodice(codice);
            filtri.add(aula == null ? p -> false : new FiltroAula(aula));
        }
        String email = testo(view.getTfEmailDocenteTextProperty().get());
        if (!email.isEmpty())
        {
            Docente docente = docenti.cercaPerEmail(email);
            filtri.add(docente == null ? p -> false : new FiltroDocente(docente));
        }
        TipoAttivita tipo = view.getCbTipoAttivitaValueProperty().get();
        if (tipo != null) filtri.add(new FiltroTipoAttivita(tipo));

        //Tutti i criteri compilati devono essere soddisfatti; la data si applica alle singole occorrenze
        return p -> filtri.stream().allMatch(f -> f.checkFilter(p));
    }

    /**
     * @brief Avvia l'invio in background della ricevuta al docente (NFC-26).
     * @param[in] p Prenotazione da notificare al docente.
     * @param[in] messaggio Messaggio da allegare alle prenotazione.
     * @pre p != null && messaggio != null && notificatore != null.
     * @post L'invio della ricevuta viene eseguito in background senza alterare i dati salvati.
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
    Handler:
    ===========================================
    */
    /**
     * @brief Gestisce la ricerca filtrata delle prenotazioni e aggiorna la tabella (IF-3.7, IF-3.8).
     * @pre view != null && model != null.
     * @post La tabella mostra le sole prenotazioni che soddisfano i filtri inseriti.
     */
    private void onCerca()
    {
        try
        {
            List<RigaPrenotazione> trovate = costruisciRighe(model.cerca(costruisciFiltro()));
            LocalDate data = view.getDatePickerValueProperty().get();
            if (data != null) trovate.removeIf(r -> !r.getDataOccorrenza().equals(data));
            righe.setAll(trovate);
        }
        catch (DateTimeParseException | IllegalArgumentException ex)
        {
            Dialoghi.mostraErrore("Fascia oraria non valida: inserire entrambe le ore nel formato hh:mm.");
        }
    }

    /**
     * @brief Ripristina i filtri di ricerca ai valori di default.
     * @pre view != null && model != null.
     * @post I campi filtro della view sono azzerati e la tabella mostra tutte le prenotazioni ordinate.
     */
    private void onReset()
    {
        view.getDatePickerValueProperty().set(null);
        view.getTfStartHourTextProperty().set("");
        view.getTfEndHourTextProperty().set("");
        view.getTfCodiceAulaTextProperty().set("");
        view.getTfEmailDocenteTextProperty().set("");
        view.getCbTipoAttivitaValueProperty().set(null);
        aggiornaTabella();
    }

    /**
     * @brief Apre la vista secondaria, precompilata, per la modifica della prenotazione selezionata (IF-3.3, UI-4).
     * @pre view != null && view.getPrenotazioneSelezionata() != null.
     * @post Viene aperta FormPrenotazioneView.
     */
    private void onModificaPrenotazione()
    {
        RigaPrenotazione riga = view.getPrenotazioneSelezionata();
        if (riga == null) return;
        if (riga.getPrenotazione().getStato(Clock.systemDefaultZone()) == StatoPrenotazione.PASSATA)
        {
            Dialoghi.mostraErrore("Impossibile modificare una prenotazione già passata.");
            return;
        }
        apriForm(riga);
    }

    /**
     * @brief Elimina la prenotazione singola o tutte le occorrenze non passate della serie selezionata (IF-3.5, UI-10).
     * Prima di procede è richiesta la conferma da parte dell'utente.
     * @pre view != null && model != null && view.getPrenotazioneSelezionata() != null.
     * @post Se l'utente conferma e l'operazione ha successo, la prenotazione (o le occorrenze non passate) viene rimossa da quelle registrate.
     */
    private void onRimuoviPrenotazione()
    {
        RigaPrenotazione riga = view.getPrenotazioneSelezionata();
        if (riga == null) return;
        Prenotazione p = riga.getPrenotazione();
        String riepilogo = p.isRicorrente()
                ? "Cancellare tutte le occorrenze future o in corso della serie?\n" + p
                : "Cancellare la prenotazione?\n" + p;
        if (!Dialoghi.chiediConferma(riepilogo)) return; //UI-10

        esegui(() -> {
            if (p.isRicorrente()) model.rimuoviOccorrenzeNonPassate((PrenotazioneRicorrente) p);
            else model.rimuoviPrenotazioneSingola((PrenotazioneSingola) p);
        }, p, "La prenotazione è stata cancellata.");
    }

    /**
     * @brief Elimina l'occorrenza selezionata (IF-3.4, UI-10).
     * Prima di procede è richiesta la conferma da parte dell'utente.
     * @pre view != null && model != null && view.getPrenotazioneSelezionata() != null.
     * @post Se l'utente conferma e l'operazione ha successo, l'occorrenza selezionata viene esclusa dalla serie.
     */
    private void onRimuoviOccorrenza()
    {
        RigaPrenotazione riga = view.getPrenotazioneSelezionata();
        if (riga == null || !riga.getPrenotazione().isRicorrente()) return;
        PrenotazioneRicorrente p = (PrenotazioneRicorrente) riga.getPrenotazione();
        if (!Dialoghi.chiediConferma("Cancellare l'occorrenza del " + riga.getData() + "?\n" + p)) return; //UI-10

        esegui(() -> model.rimuoviPrenotazioneOccorrenza(p, riga.getDataOccorrenza()),
                p, "L'occorrenza del " + riga.getData() + " è stata cancellata.");
    }

    /*
    ===========================================
    Supporto:
    ===========================================
    */
    private interface Operazione
    {
        void esegui() throws ArchivioException;
    }

    /** @brief Esegue una cancellazione, mostra l'esito (UI-2) e invia la ricevuta (IF-3.9). */
    private void esegui(Operazione operazione, Prenotazione p, String messaggio)
    {
        try
        {
            operazione.esegui(); //Usando l'interfaccia limitiamo la duplicazione del codice per le operazioni di rimozione prenotazione e occorrenza: devono fare le stesse operazioni dopo esegui
        }
        catch (ArchivioException | PrenotazionePassataException ex)
        {
            Dialoghi.mostraErrore(ex.getMessage());
            return;
        }
        catch (RuntimeException ex)
        {
            Dialoghi.mostraErrore("Operazione non riuscita. Riprova."); //NFC-6
            return;
        }
        
        aggiornaTabella();
        Dialoghi.mostraInfo(messaggio);
        inviaRicevuta(p, messaggio); //Invio della ricevuta dopo aver completato l'operazione
    }

    /** @brief Apre il modulo in una finestra modale; riga null per un nuovo inserimento. */
    private void apriForm(RigaPrenotazione riga)
    {
        FormPrenotazioneView form = new FormPrenotazioneView();
        FormPrenotazioneController controller =
                new FormPrenotazioneController(form, model, aule, docenti, notificatore, this::aggiornaTabella);
        if (riga != null) controller.avviaModifica(riga);

        Stage finestra = new Stage();
        finestra.setTitle(riga == null ? "Nuova prenotazione" : "Modifica prenotazione");
        finestra.initModality(Modality.APPLICATION_MODAL);
        finestra.setScene(new Scene(form.getRoot(), 1000, 600));
        finestra.showAndWait();
    }

    private static String testo(String s)
    {
        return s == null ? "" : s.trim();
    }
}
    