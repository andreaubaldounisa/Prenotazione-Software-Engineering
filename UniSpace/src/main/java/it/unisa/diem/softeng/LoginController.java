package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.AccessoNegatoException;
import javafx.beans.binding.Bindings;

/**
 * @brief Collega LoginView a GestoreAccount (UC-01).
 *
 * Non cambia scena: se l'accesso riesce, GestoreAccount aggiorna accountCorrenteProperty()
 * e Main, che la osserva, mostra la Home. Così il Controller non dipende da Main
 * (come AccountController per il logout, UC-28).
 * Le credenziali errate arrivano come AccessoNegatoException con un messaggio generico
 * che non dice quale dato è sbagliato (UC-01 3a); per ogni altra eccezione si mostra
 * un messaggio generico e l'applicazione resta in esecuzione (NFC-6).
 */
public class LoginController {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // messaggio per ogni errore imprevisto: senza dettagli tecnici (NFC-6)
    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

    // risposta al «Password dimenticata?» (UI-7): la password è salvata solo come hash (NFC-22),
    // quindi non si recupera; la reimposta il Segretario Amministratore (UC-27)
    private static final String RECUPERO_PASSWORD = "Per motivi di sicurezza la password non può essere recuperata.\n"
            + "Chiedi al Segretario Amministratore di impostarne una nuova dalla sezione «Il mio account».";

    private final LoginView view;
    private final GestoreAccount model;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore degli account
     * @pre nessun parametro null
     */
    public LoginController(LoginView view, GestoreAccount model) {
        this.view = view;
        this.model = model;
        setBehaviours();
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        view.btAccediSetOnAction(e -> onAccedi());
        view.lnkPasswordDimenticataSetOnAction(e -> onPasswordDimenticata());

        // «Accedi» resta disabilitato finché manca il nome utente o la password
        view.btAccediSetDisableProperty(Bindings.createBooleanBinding(
                () -> isVuoto(view.getTfNomeUtenteTextProperty().get()) || isVuota(view.getPfPasswordTextProperty().get()),
                view.getTfNomeUtenteTextProperty(), view.getPfPasswordTextProperty()));
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // UC-01: se riesce, Main cambia scena osservando accountCorrenteProperty()
    private void onAccedi() {
        String nomeUtente = view.getTfNomeUtenteTextProperty().get();
        String password = view.getPfPasswordTextProperty().get();
        try {
            model.accedi(nomeUtente, password);
        } catch (AccessoNegatoException e) {
            // UC-01 3a: messaggio generico, l'utente può riprovare
            view.pulisciPassword();
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            view.pulisciPassword();
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    // UI-7: recupero della password
    private void onPasswordDimenticata() {
        Dialoghi.mostraInfo(RECUPERO_PASSWORD);
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    // il nome utente si confronta senza spazi esterni (A-2)
    private static boolean isVuoto(String testo) {
        return testo == null || testo.trim().isEmpty();
    }

    // la password si usa così com'è: anche gli spazi sono caratteri validi
    private static boolean isVuota(String testo) {
        return testo == null || testo.isEmpty();
    }
}
