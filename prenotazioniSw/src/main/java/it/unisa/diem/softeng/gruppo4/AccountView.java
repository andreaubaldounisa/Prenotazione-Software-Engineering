package it.unisa.diem.softeng.gruppo4;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena «Il mio account»: dati dell'utente e, solo per l'amministratore, gestione degli account (UI-9).
 *
 * Contiene solo controlli grafici; li collega AccountController.
 * Non espone i controlli: offre i getter delle loro Property e i setter dei comportamenti
 * dei pulsanti, così il Controller non dipende dal tipo dei controlli usati.
 */
public class AccountView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;
    private final VBox boxUtente;
    private final VBox boxAmministrazione;

    // ==================================================================
    // ATTRIBUTI: DATI DELL'UTENTE CONNESSO (UC-28)
    // ==================================================================

    private final Label lbTitoloView;
    private final Label lbNomeUtente;
    private final Label lbRuolo;
    private final Button btEsci;

    // ==================================================================
    // ATTRIBUTI: PANNELLO DELL'AMMINISTRATORE (UC-02, UC-25, UC-26, UC-27)
    // ==================================================================

    // elenco degli account
    private final Label lbElencoAccount;
    private final TableView<Account> tabella;
    private final TableColumn<Account, String> tcNomeUtente;
    private final TableColumn<Account, Ruolo> tcRuolo;
    private final Button btNuovoAccount;

    // ripristino password e rimozione dell'account selezionato
    private final Label lbRipristino;
    private final PasswordField pfNuovaPassword;
    private final Button btRipristinaPassword;
    private final Button btRimuoviAccount;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, configura le colonne e li dispone nella scena. */
    public AccountView() {
        // contenitori
        root = new BorderPane();
        boxUtente = new VBox(8);
        boxAmministrazione = new VBox(8);

        // dati dell'utente connesso
        lbTitoloView = new Label("Il mio account");
        lbNomeUtente = new Label();
        lbRuolo = new Label();
        btEsci = new Button("Esci");

        // elenco degli account
        lbElencoAccount = new Label("Account registrati");
        tabella = new TableView<>();
        tcNomeUtente = new TableColumn<>("Nome utente");
        tcRuolo = new TableColumn<>("Ruolo");
        btNuovoAccount = new Button("Nuovo account");

        // ripristino e rimozione
        lbRipristino = new Label("Ripristino password del segretario selezionato");
        pfNuovaPassword = new PasswordField();
        pfNuovaPassword.setPromptText("Nuova password");
        btRipristinaPassword = new Button("Ripristina password");
        btRimuoviAccount = new Button("Rimuovi account");

        configuraColonne();
        layout();
    }

    // indica a ogni colonna quale dato dell'account mostrare (UC-25: mai password né hash);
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
    }

    // dispone i controlli nella scena
    private void layout() {
        boxUtente.getChildren().addAll(lbTitoloView, lbNomeUtente, lbRuolo, btEsci);
        boxAmministrazione.getChildren().addAll(lbElencoAccount, tabella, btNuovoAccount,
                lbRipristino, pfNuovaPassword, btRipristinaPassword, btRimuoviAccount);
        root.setTop(boxUtente);
        root.setCenter(boxAmministrazione);
    }

    /** @return il nodo radice, da inserire nella finestra (Main) */
    public Parent getRoot() {
        return root;
    }

    // ==================================================================
    // GETTER DELLE PROPERTY
    // ==================================================================

    /** @return il testo dell'etichetta con il nome dell'utente connesso */
    public StringProperty getLbNomeUtenteTextProperty() {
        return lbNomeUtente.textProperty();
    }

    /** @return il testo dell'etichetta con il ruolo dell'utente connesso */
    public StringProperty getLbRuoloTextProperty() {
        return lbRuolo.textProperty();
    }

    /** @return il testo, mascherato a schermo, della nuova password (UC-27, NFC-23) */
    public StringProperty getPfNuovaPasswordTextProperty() {
        return pfNuovaPassword.textProperty();
    }

    // ==================================================================
    // GESTIONE DELLA TABELLA
    // ==================================================================

    /**
     * @brief Mostra gli account nella tabella.
     * @param account elenco da mostrare, già ordinato (es. SortedList con Account.PER_NOME_UTENTE)
     */
    public void setAccount(ObservableList<Account> account) {
        tabella.setItems(account);
    }

    /** @return l'account selezionato nella tabella, oppure null */
    public Account getAccountSelezionato() {
        return tabella.getSelectionModel().getSelectedItem();
    }

    /** @return la proprietà dell'account selezionato, per abilitare o disabilitare i pulsanti */
    public ReadOnlyObjectProperty<Account> getTabellaSelectedItemProperty() {
        return tabella.getSelectionModel().selectedItemProperty();
    }

    // ==================================================================
    // SETTER DEI COMPORTAMENTI DEI PULSANTI
    // ==================================================================

    /** @param e azione del pulsante «Esci» (UC-28) */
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

    /**
     * @brief Mostra il pannello dell'amministratore solo quando la condizione è vera (NFC-24).
     *
     * Quando è nascosto il pannello non occupa spazio nella scena.
     * @param booleanObservable condizione di visibilità
     */
    public void boxAmministrazioneSetVisibleProperty(ObservableValue<Boolean> booleanObservable) {
        boxAmministrazione.visibleProperty().bind(booleanObservable);
        boxAmministrazione.managedProperty().bind(boxAmministrazione.visibleProperty());
    }

    // ==================================================================
    // ALTRO
    // ==================================================================

    /** @brief Svuota il campo della nuova password dopo il ripristino. */
    public void pulisciNuovaPassword() {
        pfNuovaPassword.clear();
    }
}
