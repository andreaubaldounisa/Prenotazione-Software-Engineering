package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Collega AccountView a GestoreAccount.
 *
 * Non cambia scena: lo fa Main osservando accountCorrenteProperty(), oppure eseguendo
 * apriRegistrazione, che Main fornisce al costruttore.
 * Gli errori del Model arrivano come ValidazioneException (AccountNonValidoException),
 * AccessoNegatoException o ArchivioException: il loro messaggio si mostra con
 * Dialoghi.mostraErrore(); per ogni altra eccezione si mostra un messaggio generico e
 * l'applicazione resta in esecuzione (NFC-6).
 */
public class AccountController {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private final AccountView view;
    private final GestoreAccount model;
    // azione di Main che mostra la scena di registrazione (UI-8)
    private final Runnable apriRegistrazione;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore degli account
     * @param apriRegistrazione azione di Main che mostra la scena di registrazione (UI-8)
     * @pre nessun parametro null
     */
    public AccountController(AccountView view, GestoreAccount model, Runnable apriRegistrazione) {
        this.view = view;
        this.model = model;
        this.apriRegistrazione = apriRegistrazione;
        bindings();
        setBehaviours();
    }

    // ==================================================================
    // BINDINGS: MOSTRA I DATI
    // ==================================================================

    private void bindings() {
        // TODO: view.getLbNomeUtenteTextProperty() e view.getLbRuoloTextProperty() legate con
        //       Bindings.createStringBinding(..., model.accountCorrenteProperty()), gestendo account == null
        // TODO: view.boxAmministrazioneSetVisibleProperty(
        //       Bindings.createBooleanBinding(model::isAmministratoreAutenticato, model.accountCorrenteProperty()))
        // TODO: view.setAccount(new SortedList<>(model.getElencoAccount(), Account.PER_NOME_UTENTE))
        //       (la lista del Model non è modificabile)
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        // TODO: view.btEsciSetOnAction(e -> onEsci()), e lo stesso per Nuovo account, Rimuovi, Ripristina
        // TODO: view.btRimuoviAccountSetDisableProperty(...) vera senza selezione o con l'amministratore
        //       selezionato (Bindings.createBooleanBinding su view.getTabellaSelectedItemProperty())
        // TODO: view.btRipristinaPasswordSetDisableProperty(...) come Rimuovi, e anche con
        //       view.getPfNuovaPasswordTextProperty() vuota
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // UC-28: disconnessione
    private void onEsci() {
        // TODO: model.esci(), poi Dialoghi.mostraInfo("Disconnessione avvenuta") (UC-28 passo 4)
    }

    // UC-02: apre la scena di registrazione tramite Main
    private void onNuovoAccount() {
        // TODO: apriRegistrazione.run()
    }

    // UC-26: rimozione con conferma (UI-10, NFC-7)
    private void onRimuoviAccount() {
        // TODO: Dialoghi.chiediConferma(riepilogo di view.getAccountSelezionato()), poi model.rimuovi(...)
        //       e Dialoghi.mostraInfo(...); in caso di eccezione Dialoghi.mostraErrore(e.getMessage())
    }

    // UC-27: ripristino della password
    private void onRipristinaPassword() {
        // TODO: model.ripristinaPassword(view.getAccountSelezionato(), view.getPfNuovaPasswordTextProperty().get()),
        //       view.pulisciNuovaPassword() e Dialoghi.mostraInfo(...);
        //       in caso di eccezione Dialoghi.mostraErrore(e.getMessage())
    }
}
