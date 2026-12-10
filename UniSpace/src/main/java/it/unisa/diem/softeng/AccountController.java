package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.AccessoNegatoException;
import it.unisa.diem.softeng.Eccezioni.AccountNonValidoException;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import javafx.beans.binding.Bindings;
import javafx.collections.transformation.SortedList;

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

    // messaggio per ogni errore imprevisto: senza dettagli tecnici (NFC-6)
    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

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
        // dati dell'account connesso: le etichette si aggiornano a ogni accesso e disconnessione
        view.getLbNomeUtenteTextProperty().bind(Bindings.createStringBinding(() -> {
            Account account = model.getAccountCorrente();
            return account == null ? "" : account.getNomeUtente();
        }, model.accountCorrenteProperty()));
        view.getLbRuoloTextProperty().bind(Bindings.createStringBinding(() -> {
            Account account = model.getAccountCorrente();
            return account == null ? "" : account.getRuolo().toString();
        }, model.accountCorrenteProperty()));

        // la sezione di amministrazione si vede solo se è connesso l'amministratore (NFC-24)
        view.boxAmministrazioneSetVisibleProperty(
                Bindings.createBooleanBinding(model::isAmministratoreAutenticato, model.accountCorrenteProperty()));

        // elenco ordinato per nome utente; la lista del Model non è modificabile dalla View
        view.setAccount(new SortedList<>(model.getElencoAccount(), Account.PER_NOME_UTENTE));
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        view.btEsciSetOnAction(e -> onEsci());
        view.btNuovoAccountSetOnAction(e -> onNuovoAccount());
        view.btRimuoviAccountSetOnAction(e -> onRimuoviAccount());
        view.btRipristinaPasswordSetOnAction(e -> onRipristinaPassword());

        // l'amministratore non si rimuove né si ripristina (UC-26, UC-27): serve un segretario selezionato
        view.btRimuoviAccountSetDisableProperty(Bindings.createBooleanBinding(
                () -> !isSegretarioSelezionato(), view.getTabellaSelectedItemProperty()));
        view.btRipristinaPasswordSetDisableProperty(Bindings.createBooleanBinding(
                () -> !isSegretarioSelezionato() || isVuota(view.getPfNuovaPasswordTextProperty().get()),
                view.getTabellaSelectedItemProperty(), view.getPfNuovaPasswordTextProperty()));
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // UC-28: disconnessione
    private void onEsci() {
        model.esci();
        Dialoghi.mostraInfo("Disconnessione avvenuta");
    }

    // UC-02: apre la scena di registrazione tramite Main
    private void onNuovoAccount() {
        apriRegistrazione.run();
    }

    // UC-26: rimozione con conferma (UI-10, NFC-7)
    private void onRimuoviAccount() {
        Account selezionato = view.getAccountSelezionato();
        if (selezionato == null) {
            return;
        }
        if (!Dialoghi.chiediConferma("Rimuovere l'account «" + selezionato.getNomeUtente()
                + "»? L'operazione non può essere annullata.")) {
            return;
        }
        try {
            model.rimuovi(selezionato);
            Dialoghi.mostraInfo("Account «" + selezionato.getNomeUtente() + "» rimosso");
        } catch (ValidazioneException | AccessoNegatoException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    // UC-27: ripristino della password
    private void onRipristinaPassword() {
        Account selezionato = view.getAccountSelezionato();
        if (selezionato == null) {
            return;
        }
        try {
            model.ripristinaPassword(selezionato, view.getPfNuovaPasswordTextProperty().get());
            view.pulisciNuovaPassword();
            Dialoghi.mostraInfo("Password dell'account «" + selezionato.getNomeUtente() + "» ripristinata");
        } catch (ValidazioneException | AccessoNegatoException | ArchivioException e) {
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    private boolean isSegretarioSelezionato() {
        Account selezionato = view.getAccountSelezionato();
        return selezionato != null && !selezionato.isAmministratore();
    }

    private static boolean isVuota(String testo) {
        return testo == null || testo.isEmpty();
    }
}
