package it.unisa.diem.softeng.gruppo4;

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

    private final ConfigurazioneView view;
    private final GestoreConfigurazione model;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore della configurazione
     * @pre nessun parametro null
     */
    public ConfigurazioneController(ConfigurazioneView view, GestoreConfigurazione model) {
        this.view = view;
        this.model = model;
        bindings();
        setBehaviours();
    }

    // ==================================================================
    // BINDINGS: MOSTRA I VALORI ATTUALI
    // ==================================================================

    private void bindings() {
        // TODO: precarica i campi con view.setPeriodo(...), view.setFestivita(...), view.setDominio(...)
        //       usando model.getConfigurazione()
        // TODO: aggiornaEtichette()
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        // TODO: view.btAggiungiFestivitaSetOnAction(e -> onAggiungiFestivita()), e lo stesso per gli altri pulsanti
        // TODO: view.btSalvaPeriodoSetDisableProperty(
        //       view.getDpInizioValueProperty().isNull().or(view.getDpFineValueProperty().isNull()))
        // TODO: view.btSalvaDominioSetDisableProperty(...) vera con view.getTfDominioTextProperty() vuota
        // TODO: view.btAggiungiFestivitaSetDisableProperty(view.getDpFestivitaValueProperty().isNull())
        // TODO: view.btRimuoviFestivitaSetDisableProperty(view.getLvFestivitaSelectedItemProperty().isNull())
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // scrive nelle etichette «attuale» i valori salvati, con le date in formato gg-mm-aaaa (Formati)
    private void aggiornaEtichette() {
        // TODO: view.getLbPeriodoAttualeTextProperty() e view.getLbDominioAttualeTextProperty()
        //       da model.getConfigurazione(), «non impostato» se il valore è null
    }

    // aggiunge la festività scelta all'elenco in modifica
    private void onAggiungiFestivita() {
        // TODO: lista = view.getFestivita(); aggiunge view.getDpFestivitaValueProperty().get() se non presente,
        //       ordina, view.setFestivita(lista) e svuota il selettore
    }

    // rimuove la festività selezionata dall'elenco in modifica
    private void onRimuoviFestivita() {
        // TODO: lista = view.getFestivita(); rimuove view.getFestivitaSelezionata(); view.setFestivita(lista)
    }

    // UC-24: salva periodo e festività
    private void onSalvaPeriodo() {
        // TODO: model.salvaPeriodo(inizio, fine, view.getFestivita()), aggiornaEtichette()
        //       e Dialoghi.mostraInfo(...); in caso di eccezione Dialoghi.mostraErrore(e.getMessage())
        // nota: in JavaFX 8 una data digitata a mano diventa il valore del DatePicker solo dopo Invio
        //       o il cambio di campo
    }

    // UC-30: salva il dominio e-mail
    private void onSalvaDominio() {
        // TODO: model.salvaDominioEmail(view.getTfDominioTextProperty().get()), aggiornaEtichette()
        //       e Dialoghi.mostraInfo(...); in caso di eccezione Dialoghi.mostraErrore(e.getMessage())
    }
}
