package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Collega ConfigurazioneView a GestoreConfigurazione.
 *
 * Nessun binding bidirezionale sul Model: i campi si leggono e si passano al gestore,
 * che valida e salva (NFC-16, NFC-17).
 */
public class ConfigurazioneController {

    private final ConfigurazioneView view;
    private final GestoreConfigurazione model;

    public ConfigurazioneController(ConfigurazioneView view, GestoreConfigurazione model) {
        this.view = view;
        this.model = model;
        bindings();
        setBehaviours();
    }

    // mostra i valori attuali
    private void bindings() {
        // TODO: precarica i campi con view.setPeriodo(...), view.setFestivita(...), view.setDominio(...)
        // TODO: aggiornaValoriAttuali()
        // TODO: Salva periodo disabilitato se manca una data; Salva dominio con il campo vuoto
    }

    // scrive nelle etichette «attuale» i valori salvati (usato all'avvio e dopo ogni salvataggio)
    private void aggiornaValoriAttuali() {
        // TODO: testo di lblPeriodoAttuale e lblDominioAttuale da model.getConfigurazione()
    }

    // azioni dei pulsanti
    private void setBehaviours() {
        // TODO: setOnAction dei pulsanti
    }

    private void onAggiungiFestivita() {
        // TODO: aggiunge la data scelta all'elenco delle festività
    }

    private void onRimuoviFestivita() {
        // TODO: rimuove la data selezionata dall'elenco
    }

    private void onSalvaPeriodo() {
        // TODO: legge date e festività dalla view e chiama model.salvaPeriodo(...)
        // TODO: se riesce aggiornaValoriAttuali() e Dialoghi.mostraInfo(...)
        // TODO: catch IllegalArgumentException e IOException -> Dialoghi.mostraErrore(...)
    }

    private void onSalvaDominio() {
        // TODO: model.salvaDominioEmail(view.getTfDominio().getText())
        // TODO: se riesce aggiornaValoriAttuali() e Dialoghi.mostraInfo(...)
        // TODO: catch IllegalArgumentException e IOException -> Dialoghi.mostraErrore(...)
    }
}
