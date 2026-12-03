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
        // TODO: scrive nelle etichette «attuale» i valori di model.getConfigurazione()
        // TODO: Salva periodo disabilitato se manca una data; Salva dominio con il campo vuoto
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
        // TODO: model.salvaPeriodo(...), poi aggiorna l'etichetta e mostra l'esito con Dialoghi
    }

    private void onSalvaDominio() {
        // TODO: model.salvaDominioEmail(...), poi aggiorna l'etichetta e mostra l'esito con Dialoghi
    }
}
