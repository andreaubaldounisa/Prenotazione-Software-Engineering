package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Collega AccountView a GestoreAccount.
 *
 * Non cambia scena: lo fa Main osservando accountCorrenteProperty().
 */
public class AccountController {

    private final AccountView view;
    private final GestoreAccount model;

    public AccountController(AccountView view, GestoreAccount model) {
        this.view = view;
        this.model = model;
        bindings();
        setBehaviours();
    }

    // mostra i dati
    private void bindings() {
        // TODO: nome utente e ruolo collegati a model.accountCorrenteProperty()
        // TODO: boxAmministrazione visibile solo se model.isAmministratoreAutenticato()
        // TODO: tabella con un SortedList sopra model.getElencoAccount() (la lista non è modificabile)
    }

    // azioni dei pulsanti
    private void setBehaviours() {
        // TODO: setOnAction dei pulsanti; Rimuovi e Ripristina disabilitati senza selezione
        // o se è selezionato l'amministratore
    }

    private void onEsci() {
        // TODO: model.esci()
    }

    private void onRimuoviAccount() {
        // TODO: Dialoghi.chiediConferma(...) e poi model.rimuovi(...)
    }

    private void onRipristinaPassword() {
        // TODO: model.ripristinaPassword(...) e messaggio con Dialoghi
    }
}
