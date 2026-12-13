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
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena di registrazione di un account (UI-8; UC-02).
 *
 * Ha due modalità, scelte dal Controller:
 * - primo avvio (NFC-18, A-7): occupa tutta la finestra, con il pannello illustrativo a sinistra;
 *   il primo account creato sarà il Segretario Amministratore;
 * - amministratore connesso: è mostrata dentro la Home, senza pannello, con il collegamento
 *   per tornare a «Il mio account»; il nuovo account avrà ruolo Segretario.
 *
 * Campi come da UI-8: nome utente e password scritta due volte, sempre mascherata (NFC-23).
 * I campi del mock-up 08 non previsti dai requisiti (nome, cognome, e-mail, ruolo richiesto,
 * informativa) non sono presenti: il ruolo lo assegna il sistema (DF-18.2).
 */
public class RegistrazioneView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;
    private final VBox pannello;

    // ==================================================================
    // ATTRIBUTI: MODULO DI REGISTRAZIONE
    // ==================================================================

    private final Hyperlink lnkIndietro;
    private final Label lbTitolo;
    private final Label lbSottotitolo;
    private final TextField tfNomeUtente;
    private final PasswordField pfPassword;
    private final PasswordField pfConferma;
    private final Label lbRequisiti;
    private final Button btRegistra;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, li dispone nella scena e applica lo stile (modalità primo avvio). */
    public RegistrazioneView() {
        root = new BorderPane();
        pannello = PannelloAccesso.crea("Configurazione iniziale di UniSpace.",
                "Non esiste ancora alcun account. Crea il tuo: sarai il Segretario Amministratore "
                        + "e potrai poi creare gli account degli altri segretari.",
                "Il primo account è il Segretario Amministratore",
                "La password non è mai salvata in chiaro",
                "Dopo la registrazione accedi con le nuove credenziali");

        lnkIndietro = new Hyperlink("← Torna a «Il mio account»");
        lbTitolo = new Label();
        lbSottotitolo = new Label();
        tfNomeUtente = new TextField();
        tfNomeUtente.setPromptText("Nome utente");
        pfPassword = new PasswordField();
        pfPassword.setPromptText("Password");
        pfConferma = new PasswordField();
        pfConferma.setPromptText("Ripeti la password");
        lbRequisiti = new Label();
        btRegistra = new Button("Crea account");
        btRegistra.setDefaultButton(true);

        applicaClassiDiStile();
        layout();
        setModalitaPrimoAvvio(true);
        Stile.applica(root);
    }

    // associo le classi del foglio di stile ai controlli
    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        lnkIndietro.getStyleClass().add("collegamento");
        lbTitolo.getStyleClass().add("accesso-titolo");
        lbSottotitolo.getStyleClass().add("accesso-sottotitolo");
        lbSottotitolo.setWrapText(true);
        lbRequisiti.getStyleClass().add("nota");
        lbRequisiti.setWrapText(true);
        btRegistra.getStyleClass().addAll("pulsante-primario", "pulsante-largo");
    }

    // pannello a sinistra (solo al primo avvio), modulo al centro (mock-up 08_registrazione)
    private void layout() {
        GridPane griglia = new GridPane();
        griglia.setHgap(14);
        griglia.setVgap(6);
        ColumnConstraints meta = new ColumnConstraints();
        meta.setPercentWidth(50);
        griglia.getColumnConstraints().addAll(meta, meta);
        griglia.add(etichettaCampo("Nome utente"), 0, 0, 2, 1);
        griglia.add(tfNomeUtente, 0, 1, 2, 1);
        griglia.add(distanziatore(6), 0, 2);
        griglia.add(etichettaCampo("Password"), 0, 3);
        griglia.add(etichettaCampo("Conferma password"), 1, 3);
        griglia.add(pfPassword, 0, 4);
        griglia.add(pfConferma, 1, 4);

        VBox modulo = new VBox(8, lnkIndietro, lbTitolo, lbSottotitolo, distanziatore(10),
                griglia, lbRequisiti, distanziatore(10), btRegistra);
        modulo.setMaxWidth(420);
        modulo.setAlignment(Pos.CENTER_LEFT);
        btRegistra.setMaxWidth(Double.MAX_VALUE);

        StackPane areaModulo = new StackPane(modulo);
        areaModulo.getStyleClass().add("accesso-modulo");
        areaModulo.setPadding(new Insets(40));
        root.setLeft(pannello);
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

    private static Node distanziatore(double altezza) {
        Region spazio = new Region();
        spazio.setMinHeight(altezza);
        return spazio;
    }

    // ==================================================================
    // GETTER DEL NODO RADICE
    // ==================================================================

    /** @return il nodo radice, da inserire nella finestra o nella Home (Main) */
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

    /** @return testo del campo «Conferma password» */
    public StringProperty getPfConfermaTextProperty() {
        return pfConferma.textProperty();
    }

    // ==================================================================
    // IMPOSTAZIONE DELLA SCENA
    // ==================================================================

    /**
     * @brief Sceglie la modalità della scena.
     * @param primoAvvio true al primo avvio (pannello visibile, nessun «indietro»);
     *        false se la registrazione è chiesta dall'amministratore connesso
     */
    public void setModalitaPrimoAvvio(boolean primoAvvio) {
        pannello.setVisible(primoAvvio);
        pannello.setManaged(primoAvvio);
        lnkIndietro.setVisible(!primoAvvio);
        lnkIndietro.setManaged(!primoAvvio);
        if (primoAvvio) {
            lbTitolo.setText("Crea il primo account");
            lbSottotitolo.setText("Questo account avrà il ruolo di Segretario Amministratore.");
        } else {
            lbTitolo.setText("Nuovo account");
            lbSottotitolo.setText("Il nuovo account avrà il ruolo di Segretario.");
        }
    }

    /** @param requisiti descrizione delle regole della password (DF-18.1), fornita dal Model */
    public void setRequisitiPassword(String requisiti) {
        lbRequisiti.setText(requisiti + ".");
    }

    // ==================================================================
    // SETTER DEI COMPORTAMENTI DEI PULSANTI
    // ==================================================================

    /** @param e azione del pulsante «Crea account» (UC-02) */
    public void btRegistraSetOnAction(EventHandler<ActionEvent> e) {
        btRegistra.setOnAction(e);
    }

    /** @param booleanObservable condizione che disabilita «Crea account» */
    public void btRegistraSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btRegistra.disableProperty().bind(booleanObservable);
    }

    /** @param e azione del collegamento «Torna a Il mio account» */
    public void lnkIndietroSetOnAction(EventHandler<ActionEvent> e) {
        lnkIndietro.setOnAction(e);
    }

    // ==================================================================
    // ALTRO
    // ==================================================================

    /** @brief Svuota i due campi password dopo un errore, così l'utente li riscrive entrambi */
    public void pulisciPassword() {
        pfPassword.clear();
        pfConferma.clear();
        pfPassword.requestFocus();
    }
}
