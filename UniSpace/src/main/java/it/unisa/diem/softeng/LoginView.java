package it.unisa.diem.softeng;

import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena di accesso (UI-7; UC-01): nome utente, password e pulsante per il recupero della password.
 *
 * Contiene solo controlli grafici; li collega LoginController.
 * La password è digitata in un PasswordField e non è mai mostrata in chiaro (NFC-23): per questo,
 * a differenza del mock-up, non c'è il pulsante «mostra password».
 */
public class LoginView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;

    // ==================================================================
    // ATTRIBUTI: MODULO DI ACCESSO
    // ==================================================================

    private final Label lbTitolo;
    private final Label lbSottotitolo;
    private final TextField tfNomeUtente;
    private final PasswordField pfPassword;
    private final Hyperlink lnkPasswordDimenticata;
    private final Button btAccedi;
    private final Label lbNota;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, li dispone nella scena e applica lo stile. */
    public LoginView() {
        root = new BorderPane();

        lbTitolo = new Label("Accedi");
        lbSottotitolo = new Label("Usa le credenziali fornite dal Segretario Amministratore.");
        tfNomeUtente = new TextField();
        tfNomeUtente.setPromptText("Nome utente");
        pfPassword = new PasswordField();
        pfPassword.setPromptText("Password");
        lnkPasswordDimenticata = new Hyperlink("Password dimenticata?");
        btAccedi = new Button("Accedi");
        // Invio in un qualsiasi campo equivale a premere «Accedi»
        btAccedi.setDefaultButton(true);
        lbNota = new Label("Non hai un account? Chiedi al Segretario Amministratore.");

        applicaClassiDiStile();
        layout();
        Stile.applica(root);
    }

    // associo le classi del foglio di stile ai controlli
    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        lbTitolo.getStyleClass().add("accesso-titolo");
        lbSottotitolo.getStyleClass().add("accesso-sottotitolo");
        lbSottotitolo.setWrapText(true);
        lnkPasswordDimenticata.getStyleClass().add("collegamento");
        btAccedi.getStyleClass().addAll("pulsante-primario", "pulsante-largo");
        lbNota.getStyleClass().add("nota");
        lbNota.setWrapText(true);
    }

    // pannello illustrativo a sinistra, modulo a destra (mock-up 00_login)
    private void layout() {
        root.setLeft(PannelloAccesso.crea("Aule, docenti e prenotazioni in un unico posto.",
                "Trova un'aula libera, prenota per un giorno o per tutto il semestre. "
                        + "UniSpace controlla che non ci siano sovrapposizioni.",
                "Ricerca delle aule disponibili per data e fascia oraria",
                "Prenotazioni singole o settimanali",
                "Nessun conflitto tra aule e docenti"));

        HBox testataPassword = new HBox(etichettaCampo("Password"), spazio(), lnkPasswordDimenticata);
        testataPassword.setAlignment(Pos.CENTER_LEFT);

        VBox modulo = new VBox(8,
                lbTitolo, lbSottotitolo, distanziatore(14),
                etichettaCampo("Nome utente"), tfNomeUtente, distanziatore(6),
                testataPassword, pfPassword, distanziatore(14),
                btAccedi, distanziatore(6), lbNota);
        modulo.setMaxWidth(340);
        modulo.setAlignment(Pos.CENTER_LEFT);
        btAccedi.setMaxWidth(Double.MAX_VALUE);

        StackPane areaModulo = new StackPane(modulo);
        areaModulo.getStyleClass().add("accesso-modulo");
        areaModulo.setPadding(new Insets(40));
        root.setCenter(areaModulo);
    }

    // ==================================================================
    // METODI DI UTILITÀ PER IL LAYOUT
    // ==================================================================

    private static Label etichettaCampo(String testo) {
        Label etichetta = new Label(testo);
        etichetta.getStyleClass().add("etichetta-campo");
        return etichetta;
    }

    private static Region spazio() {
        Region spazio = new Region();
        HBox.setHgrow(spazio, Priority.ALWAYS);
        return spazio;
    }

    private static Node distanziatore(double altezza) {
        Region spazio = new Region();
        spazio.setMinHeight(altezza);
        return spazio;
    }

    // ==================================================================
    // GETTER DEL NODO RADICE
    // ==================================================================

    /** @return il nodo radice, da inserire nella finestra (Main) */
    public Parent getRoot() {
        return root;
    }

    // ==================================================================
    // GETTER DELLE PROPERTY
    // ==================================================================

    /** @return testo del campo «Nome utente» */
    public StringProperty getTfNomeUtenteTextProperty() {
        return tfNomeUtente.textProperty();
    }

    /** @return testo del campo «Password» */
    public StringProperty getPfPasswordTextProperty() {
        return pfPassword.textProperty();
    }

    // ==================================================================
    // SETTER DEI COMPORTAMENTI DEI PULSANTI
    // ==================================================================

    /** @param e azione del pulsante «Accedi» (UC-01) */
    public void btAccediSetOnAction(EventHandler<ActionEvent> e) {
        btAccedi.setOnAction(e);
    }

    /** @param booleanObservable condizione che disabilita «Accedi» */
    public void btAccediSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btAccedi.disableProperty().bind(booleanObservable);
    }

    /** @param e azione del collegamento «Password dimenticata?» (UI-7) */
    public void lnkPasswordDimenticataSetOnAction(EventHandler<ActionEvent> e) {
        lnkPasswordDimenticata.setOnAction(e);
    }

    // ==================================================================
    // ALTRO
    // ==================================================================

    /** @brief Svuota il campo password e vi porta il cursore, dopo un accesso non riuscito (UC-01 3a) */
    public void pulisciPassword() {
        pfPassword.clear();
        pfPassword.requestFocus();
    }

    /** @brief Porta il cursore sul campo «Nome utente» quando la scena viene mostrata */
    public void attivaNomeUtente() {
        tfNomeUtente.requestFocus();
    }
}
