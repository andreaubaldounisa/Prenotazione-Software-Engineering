package  it.unisa.diem.softeng;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * @brief Scena «Configurazione»: periodo accademico, festività e dominio e-mail (UI-6).
 *
 * Contiene solo controlli grafici; li collega ConfigurazioneController.
 * Le etichette «attuale» mostrano i valori salvati, i campi sotto quelli in modifica.
 * Tutte le date sono mostrate e digitate nel formato gg-mm-aaaa (DF-19).
 * Non espone i controlli: offre i getter delle loro Property e i setter dei comportamenti dei pulsanti.
 */
public class ConfigurazioneView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;
    private final VBox centralVBox;

    // ==================================================================
    // ATTRIBUTI: PERIODO E FESTIVITÀ (UC-24)
    // ==================================================================

    private final Label lbTitoloPeriodo;
    private final Label lbPeriodoAttuale;

    // date del periodo
    private final Label lbInizio;
    private final DatePicker dpInizio;
    private final Label lbFine;
    private final DatePicker dpFine;

    // festività
    private final Label lbFestivita;
    private final DatePicker dpFestivita;
    private final Button btAggiungiFestivita;
    private final ListView<LocalDate> lvFestivita;
    private final Button btRimuoviFestivita;

    private final Button btSalvaPeriodo;

    // ==================================================================
    // ATTRIBUTI: DOMINIO E-MAIL (UC-30)
    // ==================================================================

    private final Label lbTitoloDominio;
    private final Label lbDominioAttuale;
    private final TextField tfDominio;
    private final Button btSalvaDominio;

    // ==================================================================
    // CONFIGURAZIONE SERVER DI POSTA (SMTP)
    // ==================================================================
    private final TextField tfHostMail;
    private final TextField tfPortaMail;
    private final TextField tfMittenteMail;
    private final TextField tfUtenteMail;
    private final PasswordField pfPasswordMail;
    private final Button btSalvaMail;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, imposta il formato delle date e li dispone nella scena. */
    public ConfigurazioneView() {
        // contenitori
        root = new BorderPane();
        centralVBox = new VBox(8);

        // periodo e festività
        lbTitoloPeriodo = new Label("Periodo accademico");
        lbPeriodoAttuale = new Label();
        lbInizio = new Label("Inizio periodo");
        dpInizio = new DatePicker();
        lbFine = new Label("Fine periodo");
        dpFine = new DatePicker();
        lbFestivita = new Label("Festività");
        dpFestivita = new DatePicker();
        btAggiungiFestivita = new Button("+ Aggiungi");
        lvFestivita = new ListView<>();
        btRimuoviFestivita = new Button("Rimuovi selezionata");
        btSalvaPeriodo = new Button("Salva periodo");

        // dominio e-mail
        lbTitoloDominio = new Label("Dominio e-mail istituzionale");
        lbDominioAttuale = new Label();
        tfDominio = new TextField();
        tfDominio.setPromptText("es. unisa.it");
        btSalvaDominio = new Button("Salva dominio");

        // configurazione server di posta
        tfHostMail = new TextField();
        tfHostMail.setPromptText("es. smtp.example.com");

        tfPortaMail = new TextField();
        tfPortaMail.setPromptText("es. 587");

        tfMittenteMail = new TextField();
        tfMittenteMail.setPromptText("es. prenotazioni@example.com");

        tfUtenteMail = new TextField();
        tfUtenteMail.setPromptText("Nome utente SMTP");

        pfPasswordMail = new PasswordField();
        pfPasswordMail.setPromptText("Password SMTP");

        btSalvaMail = new Button("Salva configurazione");
        
        configuraFormatoDate();
        applicaClassiDiStile();
        layout();
        Stile.applica(root);
    }

    // applico il formato gg-mm-aaaa ai selettori e all'elenco delle festività (DF-19)
    private void configuraFormatoDate() {
        for (DatePicker dp : new DatePicker[] {dpInizio, dpFine, dpFestivita}) {
            dp.setConverter(Formati.convertitoreData());
            dp.setPromptText("gg-mm-aaaa");
        }
        lvFestivita.setCellFactory(lista -> new ListCell<LocalDate>() {
            @Override
            protected void updateItem(LocalDate data, boolean vuota) {
                super.updateItem(data, vuota);
                setText(vuota || data == null ? null : Formati.formatta(data));
            }
        });
        lvFestivita.setPlaceholder(new Label("Nessuna festività"));
    }

    // associo le classi del foglio di stile ai controlli
    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        lbTitoloPeriodo.getStyleClass().add("titolo-scheda");
        lbTitoloDominio.getStyleClass().add("titolo-scheda");
        lbFestivita.getStyleClass().add("titolo-scheda");
        lbInizio.getStyleClass().add("etichetta-campo");
        lbFine.getStyleClass().add("etichetta-campo");
        lbPeriodoAttuale.getStyleClass().add("chip-info");
        lbDominioAttuale.getStyleClass().add("chip-info");
        btAggiungiFestivita.getStyleClass().add("pulsante-secondario");
        btRimuoviFestivita.getStyleClass().add("pulsante-pericolo");
        btSalvaPeriodo.getStyleClass().add("pulsante-primario");
        btSalvaDominio.getStyleClass().add("pulsante-primario");
        for (DatePicker dp : new DatePicker[] {dpInizio, dpFine, dpFestivita}) {
            dp.setMaxWidth(Double.MAX_VALUE);
        }
        lvFestivita.setPrefHeight(170);
        lvFestivita.setMinHeight(110);
        
        btSalvaMail.getStyleClass().add("pulsante-primario");
    }

    // dispongo i controlli nella scena: intestazione e due schede (periodo e festività, dominio e-mail)
    private void layout() {
        Label titolo = new Label("Configurazione");
        titolo.getStyleClass().add("titolo-pagina");
        Label sottotitolo = new Label("Impostazioni valide per tutti gli utenti.");
        sottotitolo.getStyleClass().add("sottotitolo-pagina");
        VBox intestazione = new VBox(2, titolo, sottotitolo);

        TabPane schede = new TabPane(
                creaScheda("Periodo e festività", paginaPeriodo()),
                creaScheda("Dominio e-mail", paginaDominio()),
                creaScheda("Mail server", paginaServerPosta()));
        schede.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        schede.getStyleClass().add("schede-pagina");
        VBox.setVgrow(schede, Priority.ALWAYS);

        centralVBox.setSpacing(14);
        centralVBox.setPadding(new Insets(24, 28, 16, 28));
        centralVBox.getChildren().addAll(intestazione, schede);
        root.setCenter(centralVBox);
    }

    // pagina «Periodo e festività»: periodo, festività e pulsante di salvataggio (UC-24)
    private Node paginaPeriodo() {
        GridPane date = new GridPane();
        date.setHgap(16);
        date.setVgap(6);
        ColumnConstraints meta = new ColumnConstraints();
        meta.setPercentWidth(50);
        date.getColumnConstraints().addAll(meta, meta);
        date.add(lbInizio, 0, 0);
        date.add(dpInizio, 0, 1);
        date.add(lbFine, 1, 0);
        date.add(dpFine, 1, 1);
        Label nota = notaTesto("Le prenotazioni sono ammesse solo dal giorno di inizio al giorno di fine, "
                + "dal lunedì al sabato e fuori dalle festività.");
        VBox schedaPeriodo = scheda(lbTitoloPeriodo, date, nota, lbPeriodoAttuale);

        HBox aggiunta = new HBox(10, dpFestivita, btAggiungiFestivita);
        aggiunta.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(dpFestivita, Priority.ALWAYS);
        HBox rimozione = new HBox(btRimuoviFestivita);
        rimozione.setAlignment(Pos.CENTER_RIGHT);
        VBox schedaFestivita = scheda(lbFestivita, aggiunta, lvFestivita, rimozione);

        HBox salvataggio = new HBox(btSalvaPeriodo);
        salvataggio.setAlignment(Pos.CENTER_RIGHT);
        return pagina(schedaPeriodo, schedaFestivita, salvataggio);
    }

    // pagina «Dominio e-mail»: dominio istituzionale e pulsante di salvataggio (UC-30)
    private Node paginaDominio() {
        Label etichetta = new Label("Dominio");
        etichetta.getStyleClass().add("etichetta-campo");
        Label nota = notaTesto("Solo gli indirizzi e-mail di questo dominio sono accettati come istituzionali.");
        VBox schedaDominio = scheda(lbTitoloDominio, lbDominioAttuale, etichetta, tfDominio, nota);

        HBox salvataggio = new HBox(btSalvaDominio);
        salvataggio.setAlignment(Pos.CENTER_RIGHT);
        return pagina(schedaDominio, salvataggio);
    }

    // pagina «Server di posta»: configurazione SMTP
    private Node paginaServerPosta() 
    {
        Label lbTitolo = new Label("Parametri del server SMTP");
        lbTitolo.getStyleClass().add("titolo-scheda");

        Label lbHost = new Label("Host SMTP");
        Label lbPorta = new Label("Porta");
        Label lbMittente = new Label("Indirizzo mittente");
        Label lbUtente = new Label("Nome utente");
        Label lbPassword = new Label("Password");

        for (Label etichetta : new Label[]{lbHost, lbPorta, lbMittente, lbUtente, lbPassword}) 
        {
            etichetta.getStyleClass().add("etichetta-campo");
        }

        GridPane campi = new GridPane();
        campi.setHgap(16);
        campi.setVgap(10);

        campi.add(lbHost, 0, 0);
        campi.add(tfHostMail, 0, 1);

        campi.add(lbPorta, 1, 0);
        campi.add(tfPortaMail, 1, 1);

        campi.add(lbMittente, 0, 2);
        campi.add(tfMittenteMail, 0, 3);

        campi.add(lbUtente, 1, 2);
        campi.add(tfUtenteMail, 1, 3);

        campi.add(lbPassword, 0, 4);
        campi.add(pfPasswordMail, 0, 5);

        ColumnConstraints colonna = new ColumnConstraints();
        colonna.setPercentWidth(50);
        campi.getColumnConstraints().addAll(colonna, colonna);

        Label nota = notaTesto("La password non viene mostrata quando si riapre questa scheda. "
                + "Lascia il campo vuoto per mantenere quella già salvata.");

        VBox schedaMail = scheda(lbTitolo, campi, nota);

        HBox salvataggio = new HBox(btSalvaMail);
        salvataggio.setAlignment(Pos.CENTER_RIGHT);

        return pagina(schedaMail, salvataggio);
    }
    // ==================================================================
    // METODI DI UTILITÀ PER IL LAYOUT
    // ==================================================================

    private static Tab creaScheda(String titolo, Node contenuto) {
        return new Tab(titolo, contenuto);
    }

    // contenitore scorrevole di una pagina
    private static Node pagina(Node... figli) {
        VBox contenuto = new VBox(16, figli);
        contenuto.setPadding(new Insets(0, 4, 16, 0));
        ScrollPane scorrevole = new ScrollPane(contenuto);
        scorrevole.setFitToWidth(true);
        scorrevole.getStyleClass().add("scorrimento");
        return scorrevole;
    }

    private static VBox scheda(Node... figli) {
        VBox box = new VBox(figli);
        box.getStyleClass().add("scheda");
        return box;
    }

    private static Label notaTesto(String testo) {
        Label nota = new Label(testo);
        nota.getStyleClass().add("nota");
        return nota;
    }

    /** @return il nodo radice, da inserire nella finestra (Main) */
    public Parent getRoot() {
        return root;
    }

    // ==================================================================
    // GETTER DELLE PROPERTY
    // ==================================================================

    /** @return il testo dell'etichetta con il periodo salvato */
    public StringProperty getLbPeriodoAttualeTextProperty() {
        return lbPeriodoAttuale.textProperty();
    }

    /** @return il testo dell'etichetta con il dominio salvato */
    public StringProperty getLbDominioAttualeTextProperty() {
        return lbDominioAttuale.textProperty();
    }

    /** @return la data di inizio scelta (null se assente o non valida) */
    public ObjectProperty<LocalDate> getDpInizioValueProperty() {
        return dpInizio.valueProperty();
    }

    /** @return la data di fine scelta (null se assente o non valida) */
    public ObjectProperty<LocalDate> getDpFineValueProperty() {
        return dpFine.valueProperty();
    }

    /** @return la festività da aggiungere (null se assente o non valida) */
    public ObjectProperty<LocalDate> getDpFestivitaValueProperty() {
        return dpFestivita.valueProperty();
    }

    /** @return il testo del nuovo dominio */
    public StringProperty getTfDominioTextProperty() {
        return tfDominio.textProperty();
    }

    // ==================================================================
    // GESTIONE DELL'ELENCO DELLE FESTIVITÀ
    // ==================================================================

    /**
     * @brief Mostra l'elenco delle festività.
     * @param festivita date da mostrare
     */
    public void setFestivita(Collection<LocalDate> festivita) {
        lvFestivita.getItems().setAll(festivita);
    }

    /** @return una copia delle festività mostrate (quelle in modifica) */
    public List<LocalDate> getFestivita() {
        return new ArrayList<>(lvFestivita.getItems());
    }

    /** @return la festività selezionata nell'elenco, oppure null */
    public LocalDate getFestivitaSelezionata() {
        return lvFestivita.getSelectionModel().getSelectedItem();
    }

    /** @return la proprietà della festività selezionata, per abilitare «Rimuovi festività» */
    public ReadOnlyObjectProperty<LocalDate> getLvFestivitaSelectedItemProperty() {
        return lvFestivita.getSelectionModel().selectedItemProperty();
    }

    public StringProperty getTfHostMailTextProperty() 
    {
        return tfHostMail.textProperty();
    }

    public StringProperty getTfPortaMailTextProperty() 
    {
        return tfPortaMail.textProperty();
    }

    public StringProperty getTfMittenteMailTextProperty() 
    {
        return tfMittenteMail.textProperty();
    }

    public StringProperty getTfUtenteMailTextProperty() 
    {
        return tfUtenteMail.textProperty();
    }

    public StringProperty getPfPasswordMailTextProperty()
    {
        return pfPasswordMail.textProperty();
    }

    // ==================================================================
    // PRECOMPILAZIONE DEI CAMPI
    // ==================================================================

    /**
     * @brief Mostra le date del periodo nei due selettori.
     * @param inizio data di inizio, anche null
     * @param fine data di fine, anche null
     */
    public void setPeriodo(LocalDate inizio, LocalDate fine) {
        dpInizio.setValue(inizio);
        dpFine.setValue(fine);
    }

    /**
     * @brief Mostra il dominio e-mail nel campo di testo.
     * @param dominio dominio da mostrare, anche null
     */
    public void setDominio(String dominio) {
        tfDominio.setText(dominio);
    }

    public void setConfigurazioneMail(String host,int porta,String mittente,String utente) 
    {
        tfHostMail.setText(host);
        tfPortaMail.setText(String.valueOf(porta));
        tfMittenteMail.setText(mittente);
        tfUtenteMail.setText(utente);

        // Non mostriamo la password precedentemente salvata.
        pfPasswordMail.clear();
    }
    // ==================================================================
    // SETTER DEI COMPORTAMENTI DEI PULSANTI
    // ==================================================================

    /** @param e azione del pulsante «Aggiungi festività» */
    public void btAggiungiFestivitaSetOnAction(EventHandler<ActionEvent> e) {
        btAggiungiFestivita.setOnAction(e);
    }

    /** @param e azione del pulsante «Rimuovi festività» */
    public void btRimuoviFestivitaSetOnAction(EventHandler<ActionEvent> e) {
        btRimuoviFestivita.setOnAction(e);
    }

    /** @param e azione del pulsante «Salva periodo» (UC-24) */
    public void btSalvaPeriodoSetOnAction(EventHandler<ActionEvent> e) {
        btSalvaPeriodo.setOnAction(e);
    }

    /** @param e azione del pulsante «Salva dominio» (UC-30) */
    public void btSalvaDominioSetOnAction(EventHandler<ActionEvent> e) {
        btSalvaDominio.setOnAction(e);
    }

    /** @param booleanObservable condizione che disabilita «Aggiungi festività» */
    public void btAggiungiFestivitaSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btAggiungiFestivita.disableProperty().bind(booleanObservable);
    }

    /** @param booleanObservable condizione che disabilita «Rimuovi festività» */
    public void btRimuoviFestivitaSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btRimuoviFestivita.disableProperty().bind(booleanObservable);
    }

    /** @param booleanObservable condizione che disabilita «Salva periodo» */
    public void btSalvaPeriodoSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btSalvaPeriodo.disableProperty().bind(booleanObservable);
    }

    /** @param booleanObservable condizione che disabilita «Salva dominio» */
    public void btSalvaDominioSetDisableProperty(ObservableValue<Boolean> booleanObservable) {
        btSalvaDominio.disableProperty().bind(booleanObservable);
    }
 
    public void btSalvaMailSetOnAction(EventHandler<ActionEvent> e) 
    {
        btSalvaMail.setOnAction(e); 
    }
}
