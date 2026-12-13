package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ConfigurazioneNonValidaException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import it.unisa.diem.softeng.Notifica.ConfigurazioneMail;
import it.unisa.diem.softeng.Notifica.ScriviConfigurazioneMail;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import javafx.beans.binding.Bindings;

/**
 * @brief Collega ConfigurazioneView a GestoreConfigurazione.
 *
 * Nessun binding bidirezionale sul Model: i campi si leggono e si passano al gestore,
 * che valida e salva (NFC-16, NFC-17).
 * Gli errori del Model arrivano come ValidazioneException (ConfigurazioneNonValidaException)
 * o ArchivioException: il loro messaggio si mostra con Dialoghi.mostraErrore() (UI-2, NFC-6).
 */
public class ConfigurazioneController {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // messaggio per ogni errore imprevisto: senza dettagli tecnici (NFC-6)
    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

    private static final String NON_IMPOSTATO = "non impostato";

    private final ConfigurazioneView view;
    private final GestoreConfigurazione model;
    private final File fileConfigurazioneMail;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore della configurazione
     * @pre nessun parametro null
     */
    public ConfigurazioneController(ConfigurazioneView view, GestoreConfigurazione model, File fileConfigurazioneMail)
    {
        this.view = view;
        this.model = model;
        this.fileConfigurazioneMail = fileConfigurazioneMail;
        bindings();
        setBehaviours();
    }

    // ==================================================================
    // BINDINGS: MOSTRA I VALORI ATTUALI
    // ==================================================================

    private void bindings() {
        Configurazione configurazione = model.getConfigurazione();
        view.setPeriodo(configurazione.getInizioPeriodo(), configurazione.getFinePeriodo());
        view.setFestivita(configurazione.getFestivita());
        view.setDominio(configurazione.getDominioEmail());
        
        caricaConfigurazioneMail();
        aggiornaEtichette();
    }
    
    private void caricaConfigurazioneMail()
    {
        if (!fileConfigurazioneMail.exists()) return;

        try
        {
            ConfigurazioneMail configurazioneMail = new ConfigurazioneMail(fileConfigurazioneMail);

            view.setConfigurazioneMail(configurazioneMail.getHost(), configurazioneMail.getPorta(),
                    configurazioneMail.getMittente(), configurazioneMail.getUtente());
        }
        catch (IOException ex)
        {
            Dialoghi.mostraErrore("Impossibile leggere la configurazione del server di posta.");
        }
    }


    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        view.btAggiungiFestivitaSetOnAction(e -> onAggiungiFestivita());
        view.btRimuoviFestivitaSetOnAction(e -> onRimuoviFestivita());
        view.btSalvaPeriodoSetOnAction(e -> onSalvaPeriodo());
        view.btSalvaDominioSetOnAction(e -> onSalvaDominio());

        view.btSalvaPeriodoSetDisableProperty(
                view.getDpInizioValueProperty().isNull().or(view.getDpFineValueProperty().isNull()));
        view.btSalvaDominioSetDisableProperty(Bindings.createBooleanBinding(
                () -> view.getTfDominioTextProperty().get() == null
                        || view.getTfDominioTextProperty().get().trim().isEmpty(),
                view.getTfDominioTextProperty()));
        view.btAggiungiFestivitaSetDisableProperty(view.getDpFestivitaValueProperty().isNull());
        view.btRimuoviFestivitaSetDisableProperty(view.getLvFestivitaSelectedItemProperty().isNull());
        
        view.btSalvaMailSetOnAction(e -> onSalvaMail());
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // scrive nelle etichette «attuale» i valori salvati, con le date in formato gg-mm-aaaa (Formati)
    private void aggiornaEtichette() {
        Configurazione configurazione = model.getConfigurazione();
        LocalDate inizio = configurazione.getInizioPeriodo();
        LocalDate fine = configurazione.getFinePeriodo();
        String periodo = (inizio == null || fine == null)
                ? NON_IMPOSTATO
                : Formati.formatta(inizio) + " – " + Formati.formatta(fine);
        String dominio = configurazione.getDominioEmail();
        view.getLbPeriodoAttualeTextProperty().set("Periodo attuale: " + periodo);
        view.getLbDominioAttualeTextProperty().set(
                "Dominio attuale: " + (dominio == null || dominio.isEmpty() ? NON_IMPOSTATO : dominio));
    }

    // aggiunge la festività scelta all'elenco in modifica
    private void onAggiungiFestivita() {
        LocalDate scelta = view.getDpFestivitaValueProperty().get();
        if (scelta == null) {
            return;
        }
        List<LocalDate> lista = view.getFestivita();
        if (!lista.contains(scelta)) {
            lista.add(scelta);
        }
        Collections.sort(lista);
        view.setFestivita(lista);
        view.getDpFestivitaValueProperty().set(null);
    }

    // rimuove la festività selezionata dall'elenco in modifica
    private void onRimuoviFestivita() {
        LocalDate selezionata = view.getFestivitaSelezionata();
        if (selezionata == null) {
            return;
        }
        List<LocalDate> lista = view.getFestivita();
        lista.remove(selezionata);
        view.setFestivita(lista);
    }

    // UC-24: salva periodo e festività
    // nota: in JavaFX una data digitata a mano diventa il valore del DatePicker solo dopo Invio o il cambio di campo
    private void onSalvaPeriodo() {
        try {
            model.salvaPeriodo(view.getDpInizioValueProperty().get(), view.getDpFineValueProperty().get(),
                    view.getFestivita());
            // si mostra ciò che il Model ha davvero salvato (festività ordinate e senza doppioni)
            view.setFestivita(model.getConfigurazione().getFestivita());
            aggiornaEtichette();
            Dialoghi.mostraInfo("Periodo e festività salvati");
        } catch (ValidazioneException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    // UC-30: salva il dominio e-mail
    private void onSalvaDominio() {
        try {
            model.salvaDominioEmail(view.getTfDominioTextProperty().get());
            aggiornaEtichette();
            Dialoghi.mostraInfo("Dominio e-mail salvato");
        } catch (ValidazioneException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }
    
    private void onSalvaMail()
    {
        try
        {
            String host = view.getTfHostMailTextProperty().get().trim();
            String portaTesto = view.getTfPortaMailTextProperty().get().trim();
            String mittente = view.getTfMittenteMailTextProperty().get().trim();
            String utente = view.getTfUtenteMailTextProperty().get().trim();
            String password = view.getPfPasswordMailTextProperty().get();

            int porta = Integer.parseInt(portaTesto);

            ScriviConfigurazioneMail.salvaConfigurazioneMail(fileConfigurazioneMail, host, porta, mittente, utente, password);

            view.setConfigurazioneMail(host, porta, mittente, utente);

            Dialoghi.mostraInfo("Configurazione del server di posta salvata");
        }
        catch (NumberFormatException ex)
        {
            Dialoghi.mostraErrore("La porta deve essere un numero intero.");
        }
        catch (IllegalArgumentException ex)
        {
            Dialoghi.mostraErrore(ex.getMessage());
        }
        catch (IOException ex)
        {
            Dialoghi.mostraErrore("Impossibile salvare la configurazione del server di posta.");
        }
        catch (RuntimeException ex)
        {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }
}
