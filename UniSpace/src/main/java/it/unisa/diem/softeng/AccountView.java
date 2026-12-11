package it.unisa.diem.softeng;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena «Il mio account»: dati dell'utente e, solo per l'amministratore, gestione degli account (UI-9).
 *
 * Contiene solo controlli grafici; li collega AccountController.
 * Non espone i controlli: offre i getter delle loro Property e i setter dei comportamenti
 * dei pulsanti, così il Controller non dipende dal tipo dei controlli usati.
 * L'aspetto è dato dal foglio di stile unispace.css (classe Stile).
 */
public class AccountView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;
    private final VBox boxAmministrazione;

    // ==================================================================
    // ATTRIBUTI: DATI DELL'UTENTE CONNESSO
    // ==================================================================

    private final Label lbTitoloView;
    private final Label lbIniziali;
    private final Label lbNomeUtente;
    private final Label lbRuolo;
    private final TextField tfNomeUtenteLettura;
    private final TextField tfRuoloLettura;
    private final Button btEsci;

    // ==================================================================
    // ATTRIBUTI: GESTIONE DEGLI ACCOUNT (SOLO AMMINISTRATORE)
    // ==================================================================

    private final Label lbElencoAccount;
    private final TableView<Account> tabella;
    private final TableColumn<Account, String> tcNomeUtente;
    private final TableColumn<Account, Ruolo> tcRuolo;
    private final Button btNuovoAccount;
    private final Label lbRipristino;
    private final PasswordField pfNuovaPassword;
    private final Button btRipristinaPassword;
    private final Button btRimuoviAccount;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, li dispone nella scena e applica lo stile. */
    public AccountView() {
        // contenitori
        root = new BorderPane();
        boxAmministrazione = new VBox(16);

        // dati dell'utente connesso
        lbTitoloView = new Label("Il mio account");
        lbIniziali = new Label();
        lbNomeUtente = new Label();
        lbRuolo = new Label();
        tfNomeUtenteLettura = new TextField();
        tfRuoloLettura = new TextField();
        btEsci = new Button("Disconnetti");

        // elenco degli account
        lbElencoAccount = new Label("Account registrati");
        tabella = new TableView<>();
        tcNomeUtente = new TableColumn<>("Nome utente");
        tcRuolo = new TableColumn<>("Ruolo");
        btNuovoAccount = new Button("+ Nuovo account");

        // ripristino e rimozione
        lbRipristino = new Label("Ripristino password del segretario selezionato");
        pfNuovaPassword = new PasswordField();
        pfNuovaPassword.setPromptText("Nuova password");
        btRipristinaPassword = new Button("Ripristina password");
        btRimuoviAccount = new Button("Rimuovi account");

        configuraColonne();
        configuraDatiUtente();
        applicaClassiDiStile();
        layout();
        Stile.applica(root);
    }

    // indico a ogni colonna quale dato dell'account mostrare (UC-25: mai password né hash);
    // l'ordine è dato dalla SortedList del Controller, quindi le colonne non si riordinano
    private void configuraColonne() {
        tcNomeUtente.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getNomeUtente()));
        tcRuolo.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().getRuolo()));
        tcNomeUtente.setSortable(false);
        tcRuolo.setSortable(false);
        tabella.getColumns().add(tcNomeUtente);
        tabella.getColumns().add(tcRuolo);
        tabella.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabella.setPlaceholder(new Label("Nessun account registrato"));
        tabella.setPrefHeight(230);
        tabella.setMinHeight(130);
    }

    // i campi «Informazioni account» sono in sola lettura e ripetono i dati dell'etichetta;
    // le iniziali dell'avatar si ricavano dal nome utente
    private void configuraDatiUtente() {
        tfNomeUtenteLettura.setEditable(false);
        tfNomeUtenteLettura.setFocusTraversable(false);
        tfNomeUtenteLettura.textProperty().bind(lbNomeUtente.textProperty());
        tfRuoloLettura.setEditable(false);
        tfRuoloLettura.setFocusTraversable(false);
        tfRuoloLettura.textProperty().bind(lbRuolo.textProperty());
        lbNomeUtente.textProperty().addListener((osservato, vecchio, nuovo) -> lbIniziali.setText(iniziali(nuovo)));
        lbIniziali.setText(iniziali(lbNomeUtente.getText()));
    }

    // associo le classi del foglio di stile ai controlli
    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        lbTitoloView.getStyleClass().add("titolo-pagina");
        lbIniziali.getStyleClass().add("avatar-testo");
        lbNomeUtente.getStyleClass().add("nome-account");
        lbRuolo.getStyleClass().add("badge");
        lbRuolo.setMaxWidth(Region.USE_PREF_SIZE);
        tfNomeUtenteLettura.getStyleClass().add("campo-lettura");
        tfRuoloLettura.getStyleClass().add("campo-lettura");
        btEsci.getStyleClass().add("pulsante-pericolo");
        lbElencoAccount.getStyleClass().add("titolo-scheda");
        btNuovoAccount.getStyleClass().add("pulsante-primario");
        lbRipristino.getStyleClass().add("nota");
        btRipristinaPassword.getStyleClass().add("pulsante-secondario");
        btRimuoviAccount.getStyleClass().add("pulsante-pericolo");
    }

    // dispongo i controlli nella scena
    private void layout() {
        // scheda con avatar, nome, ruolo e pulsante di disconnessione
        StackPane avatar = new StackPane(lbIniziali);
        avatar.getStyleClass().add("avatar");
        VBox dati = new VBox(6, lbNomeUtente, lbRuolo);
        dati.setAlignment(Pos.CENTER_LEFT);
        HBox schedaUtente = new HBox(16, avatar, dati, spazio(), btEsci);
        schedaUtente.setAlignment(Pos.CENTER_LEFT);
        schedaUtente.getStyleClass().add("scheda");

        // scheda con le informazioni di sola lettura
        Label titoloInfo = new Label("Informazioni account");
        titoloInfo.getStyleClass().add("titolo-scheda");
        GridPane griglia = new GridPane();
        griglia.setHgap(16);
        griglia.setVgap(6);
        ColumnConstraints meta = new ColumnConstraints();
        meta.setPercentWidth(50);
        griglia.getColumnConstraints().addAll(meta, meta);
        griglia.add(etichettaCampo("Nome utente"), 0, 0);
        griglia.add(tfNomeUtenteLettura, 0, 1);
        griglia.add(etichettaCampo("Ruolo applicativo"), 1, 0);
        griglia.add(tfRuoloLettura, 1, 1);
        VBox schedaInfo = scheda(titoloInfo, griglia);

        // sezione dell'amministratore: elenco account, poi ripristino e rimozione
        HBox testataElenco = new HBox(lbElencoAccount, spazio(), btNuovoAccount);
        testataElenco.setAlignment(Pos.CENTER_LEFT);
        VBox schedaElenco = scheda(testataElenco, tabella);

        Label titoloGestione = new Label("Gestione dell'account selezionato");
        titoloGestione.getStyleClass().add("titolo-scheda");
        HBox rigaPassword = new HBox(10, pfNuovaPassword, btRipristinaPassword);
        rigaPassword.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(pfNuovaPassword, Priority.ALWAYS);
        HBox rigaRimozione = new HBox(btRimuoviAccount);
        VBox schedaGestione = scheda(titoloGestione, lbRipristino, rigaPassword, rigaRimozione);
        boxAmministrazione.getChildren().addAll(schedaElenco, schedaGestione);

        // contenuto della pagina, scorrevole se la finestra è piccola
        VBox contenuto = new VBox(16, lbTitoloView, schedaUtente, schedaInfo, boxAmministrazione);
        contenuto.setPadding(new Insets(24, 28, 24, 28));
        ScrollPane scorrevole = new ScrollPane(contenuto);
        scorrevole.setFitToWidth(true);
        scorrevole.getStyleClass().add("scorrimento");
        root.setCenter(scorrevole);
    }

    // ==================================================================
    // METODI DI UTILITÀ PER IL LAYOUT
    // ==================================================================

    private static VBox scheda(Node... figli) {
        VBox box = new VBox(figli);
        box.getStyleClass().add("scheda");
        return box;
    }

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

    // «Mario Rossi» -> «MR»; «admin» -> «AD»
    private static String iniziali(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "";
        }
        String[] parti = nome.trim().split("[\\s._-]+");
        String sigla = parti.length > 1
                ? parti[0].substring(0, 1) + parti[1].substring(0, 1)
                : parti[0].substring(0, Math.min(2, parti[0].length()));
        return sigla.toUpperCase();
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

    /** @return testo dell'etichetta con il nome utente connesso */
    public StringProperty getLbNomeUtenteTextProperty() {
        return lbNomeUtente.textProperty();
    }

    /** @return testo dell'etichetta con il ruolo dell'utente connesso */
    public StringProperty getLbRuoloTextProperty() {
        return lbRuolo.textProperty();
    }

    /** @return testo del campo «Nuova password» */
    public StringProperty getPfNuovaPasswordTextProperty() {
        return pfNuovaPassword.textProperty();
    }

    // ==================================================================
    // GESTIONE DELLA TABELLA
    // ==================================================================

    /** @param account elenco da mostrare nella tabella (già ordinato dal Controller) */
    public void setAccount(ObservableList<Account> account) {
        tabella.setItems(account);
    }

    /** @return l'account selezionato nella tabella, null se nessuno */
    public Account getAccountSelezionato() {
        return tabella.getSelectionModel().getSelectedItem();
    }

    /** @return la Property dell'account selezionato, per abilitare i pulsanti */
    public ReadOnlyObjectProperty<Account> getTabellaSelectedItemProperty() {
        return tabella.getSelectionModel().selectedItemProperty();
    }

    // ==================================================================
    // SETTER DEI COMPORTAMENTI DEI PULSANTI
    // ==================================================================

    /** @param e azione del pulsante «Disconnetti» (UC-28) */
    public void btEsciSetOnAction(EventHandler<ActionEvent> e) {
        btEsci.setOnAction(e);
    }

    /** @param e azione del pulsante «Nuovo account» (UC-02) */
    public void btNuovoAccountSetOnAction(EventHandler<ActionEvent> e) {
        btNuovoAccount.setOnAction(e);
    }

    /** @param e azione del pulsante «Ripristina password» (UC-27) */
    public void btRipristinaPasswordSetOnAction(EventHandler<ActionEvent> e) {
        btRipristinaPassword.setOnAction(e);
    }

    /** @param e azione del pulsante «Rimuovi account» (UC-26) */
    public void btRimuoviAccountSetOnAction(EventHandler<ActionEvent> e) {
        btRimuoviAccount.setOnAction(e);
    }

    /** @param booleanObservable condizione che disabilita «Ripristina password» */
    public void btRipristinaPasswordSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btRipristinaPassword.disableProperty().bind(booleanObservable);
    }

    /** @param booleanObservable condizione che disabilita «Rimuovi account» */
    public void btRimuoviAccountSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btRimuoviAccount.disableProperty().bind(booleanObservable);
    }

    /** @param booleanObservable condizione che mostra la sezione di amministrazione (solo amministratore) */
    public void boxAmministrazioneSetVisibleProperty(ObservableValue<Boolean> booleanObservable) {
        boxAmministrazione.visibleProperty().bind(booleanObservable);
        boxAmministrazione.managedProperty().bind(boxAmministrazione.visibleProperty());
    }

    // ==================================================================
    // ALTRO
    // ==================================================================

    /** @brief Svuota il campo «Nuova password» dopo un ripristino riuscito */
    public void pulisciNuovaPassword() {
        pfNuovaPassword.clear();
    }
}
