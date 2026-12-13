package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.AccessoNegatoException;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import javafx.beans.binding.Bindings;

/**
 * @brief Collega RegistrazioneView a GestoreAccount (UC-02).
 *
 * La modalità della scena dipende dallo stato del Model alla creazione del Controller:
 * se non esiste alcun account è il primo avvio (NFC-18, A-7), altrimenti la registrazione
 * è chiesta dall'amministratore connesso. Le regole (password, unicità, privilegi) le controlla
 * GestoreAccount.registra(); il Controller mostra solo l'esito (UI-2).
 * Al termine (registrazione riuscita o «indietro») esegue l'azione ricevuta da Main, che sceglie
 * la scena successiva: l'accesso dopo il primo avvio, «Il mio account» per l'amministratore.
 */
public class RegistrazioneController {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // messaggio per ogni errore imprevisto: senza dettagli tecnici (NFC-6)
    private static final String MESSAGGIO_GENERICO = "Operazione non riuscita. Riprova.";

    private final RegistrazioneView view;
    private final GestoreAccount model;
    // azione di Main che mostra la scena successiva
    private final Runnable alTermine;
    // true se, alla creazione, non esisteva alcun account
    private final boolean primoAvvio;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore degli account
     * @param alTermine azione di Main eseguita dopo una registrazione riuscita o con «indietro»
     * @pre nessun parametro null
     */
    public RegistrazioneController(RegistrazioneView view, GestoreAccount model, Runnable alTermine) {
        this.view = view;
        this.model = model;
        this.alTermine = alTermine;
        this.primoAvvio = model.isPrimoAvvio();
        bindings();
        setBehaviours();
    }

    // ==================================================================
    // BINDINGS: MOSTRA I DATI
    // ==================================================================

    private void bindings() {
        view.setModalitaPrimoAvvio(primoAvvio);
        view.setRequisitiPassword(GestoreAccount.getRequisitiPassword());
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI E DISABILITAZIONE DEI PULSANTI
    // ==================================================================

    private void setBehaviours() {
        view.btRegistraSetOnAction(e -> onRegistra());
        view.lnkIndietroSetOnAction(e -> alTermine.run());

        // «Crea account» resta disabilitato finché un campo è vuoto
        view.btRegistraSetDisableProperty(Bindings.createBooleanBinding(
                () -> isVuoto(view.getTfNomeUtenteTextProperty().get())
                        || isVuoto(view.getPfPasswordTextProperty().get())
                        || isVuoto(view.getPfConfermaTextProperty().get()),
                view.getTfNomeUtenteTextProperty(), view.getPfPasswordTextProperty(), view.getPfConfermaTextProperty()));
    }

    // ==================================================================
    // AZIONI
    // ==================================================================

    // UC-02: il Model controlla i dati, assegna il ruolo, calcola l'hash e salva (NFC-16)
    private void onRegistra() {
        try {
            Account creato = model.registra(view.getTfNomeUtenteTextProperty().get(),
                    view.getPfPasswordTextProperty().get(), view.getPfConfermaTextProperty().get());
            String esito = "Account «" + creato.getNomeUtente() + "» creato con ruolo " + creato.getRuolo() + ".";
            Dialoghi.mostraInfo(primoAvvio ? esito + "\nOra accedi con le nuove credenziali." : esito);
            alTermine.run();
        } catch (ValidazioneException | AccessoNegatoException | ArchivioException e) {
            // UC-02 3a, 3b, 4a: si indica il vincolo violato; l'archivio resta invariato
            view.pulisciPassword();
            Dialoghi.mostraErrore(e.getMessage());
        } catch (RuntimeException e) {
            view.pulisciPassword();
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    private static boolean isVuoto(String testo) {
        return testo == null || testo.isEmpty();
    }
}
