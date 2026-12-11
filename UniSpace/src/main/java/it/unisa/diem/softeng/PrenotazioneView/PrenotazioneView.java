package it.unisa.diem.softeng.PrenotazioneView;

import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import it.unisa.diem.softeng.Stile;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * @brief classe che rappresenta la view per la gestione delle prenotazioni (visualizzazione, inserimento, modifica , cancellazione e ricerca)
 * Usa la classe innestata RigaPrenotazione per rappresentare le singole righe della tabella delle prenotazioni.
 * @invariant root != null && tabella != null
 * @see DF-19
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneView
{    
    /**
     * @brief Attributi d'istanza: contenitori principali.
     * Sono private in accordo con quanto richiesto dal principio di information-hiding.
     */
    private BorderPane root;
    private VBox sidebar;
    private ScrollPane centralPane;

    /**
     * @brief Attributi d'istanza: componenti grafici della sidebar di navigazione.
     */
    private HBox hboxLogo;
    private ImageView logo;
    private Label lbUniSpace;

    private Separator separatore;
    private Label lbGestionePrenotazioni;
    private Label lbAnagrafiche;
    private Button btDashBoardView;
    private Button btPrenotazioniView;
    private Button btAuleView;
    private Button btDocentiView;
    private Region spaziatoreSideBar;

    private HBox hboxStato;
    private Label lbStato;

    /**
     * @brief Attributi d'istanza: contenitori dell'area centrale.
     */
    private VBox centralVbox;
    private HBox firstRow;
    private HBox secondRow;
    private TableView<RigaPrenotazione> tabella;
    private HBox lastRow;

    /**
     * @brief Attributi d'istanza: intestazione della vista (prima riga).
     */
    private VBox firstRowVBox;
    private Label lbTitoloView;
    private Label lbDescrizioneView;
    private Region spaziatoreFirstRow;
    private Button btNuovaPrenotazione;

    /**
     * @brief Attributi d'istanza: barra dei filtri di ricerca (seconda riga).
     */
    private VBox secondRowVBox1;
    private Label lbDataRicerca;
    private DatePicker datePicker;
    private VBox secondRowVBox2;
    private Label lbFasciaOraria;
    private HBox innerHBox2Row;
    private TextField tfStartHour;
    private TextField tfEndHour;
    private VBox secondRowVBox3;
    private Label lbFiltraAula;
    private TextField tfCodiceAula;
    private VBox secondRowVBox4;
    private Label lbFiltraDocente;
    private TextField tfEmailDocente;
    private VBox secondRowVBox5;
    private Label lbTipoAttivita;
    private ComboBox<TipoAttivita> cbTipoAttivita;

    private Region spaziatoreSecondRow;
    private Button btCerca;
    private Button btReset;

    /**
     * @brief Attributi d'istanza: colonne della TableView delle prenotazioni.
     */
    private TableColumn<RigaPrenotazione, String> tcData;
    private TableColumn<RigaPrenotazione, String> tcOrario;
    private TableColumn<RigaPrenotazione, String> tcAula;
    private TableColumn<RigaPrenotazione, String> tcDocente;
    private TableColumn<RigaPrenotazione, String> tcTipologiaAttivita;
    private TableColumn<RigaPrenotazione, String> tcInsegnamentoAScelta;
    private TableColumn<RigaPrenotazione, String> tcRicorrenza;

    /**
     * @brief Attributi d'istanza: legenda colori e pulsanti di azione (ultima riga).
     */
    private Label lbLegendaColori;
    private Label lbLezione;
    private Label lbEsame;
    private Label lbSeminario;
    private Label lbAltro;
    private Region spaziatoreLastRow;
    private Button btModificaPrenotazione;
    private Button btRimuoviPrenotazione;
    private Button btRimuoviOccorrenza;

    /*
    ===========================================
    Metodi:
    ===========================================
    */
    /**
     * @brief Costruttore che inizializza e organizza tutti i componenti grafici della vista.
     * @pre Nessuna.
     * @post Viene creata un'istanza della vista. La vista è organizzata correttamente.
     */
    public PrenotazioneView() 
    {                
        this.root = new BorderPane();
        this.sidebar =  new VBox();
        this.sidebar.setPadding(new Insets(14));
        this.sidebar.setSpacing(8);
        this.centralPane = new ScrollPane();
        this.centralPane.setFitToWidth(true); //Fa estendere il contenuto centrale in larghezza

        this.hboxLogo = new HBox();
        this.hboxLogo.setSpacing(8);
        this.hboxLogo.setAlignment(Pos.CENTER_LEFT);
        this.logo = new ImageView();
        this.logo.setImage(new Image("testdarimuovere/logo.jpg"));
        this.logo.setPreserveRatio(true);
        this.logo.setFitHeight(64);
        this.lbUniSpace = new Label("UniSpace");
        
        this.separatore = new Separator();
        this.lbGestionePrenotazioni = new Label("GESTIONE PRENOTAZIONI");
        this.lbAnagrafiche = new Label("ANAGRAFICHE");
        this.btDashBoardView = new Button("Dashboard Home");
        this.btPrenotazioniView = new Button("Gestione Prenotazioni");
        this.btAuleView = new Button("Gestione Aule");
        this.btDocentiView = new Button("Gestione Docenti");
        this.spaziatoreSideBar = new Region();
        
        this.hboxStato = new HBox();
        this.hboxStato.setAlignment(Pos.CENTER_LEFT);
        this.lbStato = new Label("Stato: ");
        
        this.centralVbox = new VBox();
        this.centralVbox.setFillWidth(true);
        this.centralVbox.setPadding(new Insets(18));
        this.centralVbox.setSpacing(14);
        this.firstRow = new HBox();
        this.firstRow.setSpacing(12);
        this.firstRow.setAlignment(Pos.BOTTOM_LEFT);
        this.secondRow = new HBox();
        this.secondRow.setSpacing(10);
        this.secondRow.setAlignment(Pos.BOTTOM_LEFT);
        this.tabella = new TableView<>();
        this.lastRow = new HBox();
        this.lastRow.setSpacing(10);
        this.lastRow.setAlignment(Pos.CENTER_LEFT);
        
        this.firstRowVBox = new VBox();
        this.firstRowVBox.setSpacing(4);
        this.lbTitoloView = new Label("Gestione Prenotazioni");
        this.lbDescrizioneView = new Label("Visualizza l'elenco ordinato per data e ora, filtra e inserisci nuove prenotazioni");
        this.spaziatoreFirstRow = new Region();
        this.btNuovaPrenotazione = new Button("Nuova Prenotazione");
        this.btNuovaPrenotazione.setMinWidth(Button.USE_PREF_SIZE);

        this.secondRowVBox1 = new VBox();
        this.secondRowVBox1.setSpacing(4);
        this.lbDataRicerca = new Label("Data Ricerca");
        this.datePicker = new DatePicker();
        this.datePicker.setPrefWidth(135);
        this.secondRowVBox2 = new VBox();
        this.secondRowVBox2.setSpacing(4);
        this.lbFasciaOraria = new Label("Fascia oraria (Dalle-Alle)");
        this.innerHBox2Row = new HBox();        
        this.innerHBox2Row.setSpacing(6);
        this.tfStartHour = new TextField();         
        this.tfStartHour.setPrefWidth(68);
        this.tfEndHour = new TextField();        
        this.tfEndHour.setPrefWidth(68);
        this.secondRowVBox3 = new VBox();        
        this.secondRowVBox3.setSpacing(4);
        this.lbFiltraAula = new Label("Filtra per Aula");
        this.tfCodiceAula = new TextField();         
        this.tfCodiceAula.setPrefWidth(110);
        this.secondRowVBox4 = new VBox();        
        this.secondRowVBox4.setSpacing(4);
        this.lbFiltraDocente = new Label("Filtra per Docente");
        this.tfEmailDocente = new TextField();        
        this.tfEmailDocente.setPrefWidth(150);
        this.secondRowVBox5 = new VBox();         
        this.secondRowVBox5.setSpacing(4);
        this.lbTipoAttivita = new Label("Tipo Attività");
        this.cbTipoAttivita = new ComboBox<>();    
        this.cbTipoAttivita.setItems(FXCollections.observableArrayList(TipoAttivita.values())); //Popola la comboBox
        this.cbTipoAttivita.setPrefWidth(145);
        
        this.spaziatoreSecondRow = new Region();
        this.btCerca = new Button("Cerca");        
        this.btCerca.setMinWidth(Button.USE_PREF_SIZE);
        this.btReset = new Button("Reset");        
        this.btReset.setMinWidth(Button.USE_PREF_SIZE);
        
        this.tcData = new TableColumn<>("Data");
        this.tcOrario = new TableColumn<>("Orario");
        this.tcAula = new TableColumn<>("Aula");
        this.tcDocente = new TableColumn<>("Docente");
        this.tcTipologiaAttivita = new TableColumn<>("Tipologia attività");
        this.tcInsegnamentoAScelta = new TableColumn<>("Insegnamento");
        this.tcRicorrenza = new TableColumn<>("Ricorrenza");
        
        this.lbLegendaColori = new Label("Legenda colori:");
        this.lbLezione = new Label("Lezione");
        this.lbEsame = new Label("Esame");
        this.lbSeminario = new Label("Seminario");
        this.lbAltro = new Label("Altro");
        this.spaziatoreLastRow = new Region();
        this.btModificaPrenotazione = new Button("Modifica Prenotazione");        
        this.btModificaPrenotazione.setMinWidth(Button.USE_PREF_SIZE);
        this.btRimuoviPrenotazione = new Button("Rimuovi Prenotazione");        
        this.btRimuoviPrenotazione.setMinWidth(Button.USE_PREF_SIZE);
        this.btRimuoviOccorrenza = new Button("Rimuovi Occorrenza");        
        this.btRimuoviOccorrenza.setMinWidth(Button.USE_PREF_SIZE);
    
        layout();
        applicaStili();
    }

    /**
     * @brief Organizza, gerarchicamente, all'interno della scena i componenti grafici.
     * @pre Nessuna.
     * @post La vista è organizzata correttamente.
     */
    private void layout()
    {
        HBox.setHgrow(spaziatoreFirstRow, Priority.ALWAYS);
        HBox.setHgrow(spaziatoreSecondRow, Priority.ALWAYS);
        HBox.setHgrow(spaziatoreLastRow, Priority.ALWAYS);
        VBox.setVgrow(spaziatoreSideBar, Priority.ALWAYS);

        root.setLeft(sidebar); //Sinistra
        root.setCenter(centralPane);

        sidebar.getChildren().addAll(hboxLogo, separatore, lbGestionePrenotazioni, lbAnagrafiche, btDashBoardView, btPrenotazioniView, btAuleView, btDocentiView, spaziatoreSideBar, hboxStato);
        hboxLogo.getChildren().addAll(logo, lbUniSpace);
        hboxStato.getChildren().addAll(lbStato);
        
        centralPane.setContent(centralVbox);
        centralVbox.getChildren().addAll(firstRow, secondRow, tabella, lastRow);
        
        firstRow.getChildren().addAll(firstRowVBox, spaziatoreFirstRow, btNuovaPrenotazione);
        firstRowVBox.getChildren().addAll(lbTitoloView, lbDescrizioneView);
        
        secondRow.getChildren().addAll(secondRowVBox1,secondRowVBox2,secondRowVBox3,secondRowVBox4, secondRowVBox5, spaziatoreSecondRow, btCerca, btReset);
        secondRowVBox1.getChildren().addAll(lbDataRicerca, datePicker);
        secondRowVBox2.getChildren().addAll(lbFasciaOraria, innerHBox2Row);
        innerHBox2Row.getChildren().addAll(tfStartHour, tfEndHour);
        secondRowVBox3.getChildren().addAll(lbFiltraAula, tfCodiceAula);
        secondRowVBox4.getChildren().addAll(lbFiltraDocente, tfEmailDocente);
        secondRowVBox5.getChildren().addAll(lbTipoAttivita, cbTipoAttivita);
        
        tabella.getColumns().setAll(tcData, tcOrario, tcAula, tcDocente, tcTipologiaAttivita, tcInsegnamentoAScelta, tcRicorrenza);
        
        lastRow.getChildren().addAll(lbLegendaColori, lbLezione, lbEsame, lbSeminario, lbAltro, spaziatoreLastRow, btModificaPrenotazione, btRimuoviPrenotazione, btRimuoviOccorrenza);
    }

    private void applicaStili()
    {
        Stile.applica(this.root);
        this.root.getStyleClass().addAll("pagina", "prenotazioni-root");
        this.centralPane.getStyleClass().add("prenotazioni-scroll-pane");
        this.centralVbox.getStyleClass().add("prenotazioni-content");
        this.lbTitoloView.getStyleClass().add("prenotazioni-titolo");
        this.lbDescrizioneView.getStyleClass().add("prenotazioni-sottotitolo");
        this.secondRow.getStyleClass().add("barra-filtri");
        this.tabella.getStyleClass().add("tabella-prenotazioni");
        this.hboxStato.getStyleClass().add("stato-sistema-attivo");

        this.lbDataRicerca.getStyleClass().add("filtro-etichetta");
        this.lbFasciaOraria.getStyleClass().add("filtro-etichetta");
        this.lbFiltraAula.getStyleClass().add("filtro-etichetta");
        this.lbFiltraDocente.getStyleClass().add("filtro-etichetta");
        this.lbTipoAttivita.getStyleClass().add("filtro-etichetta");

        this.btNuovaPrenotazione.getStyleClass().add("btn-nuova-prenotazione");
        this.btCerca.getStyleClass().add("btn-cerca");
        this.btReset.getStyleClass().add("btn-reset");
        this.btModificaPrenotazione.getStyleClass().add("btn-modifica-azione");
        this.btRimuoviPrenotazione.getStyleClass().add("btn-elimina-azione");
        this.btRimuoviOccorrenza.getStyleClass().add("btn-modifica-azione");

        this.lbLegendaColori.getStyleClass().add("legenda-testo");
        this.lbLezione.getStyleClass().add("legenda-chip-lezione");
        this.lbEsame.getStyleClass().add("legenda-chip-esame");
        this.lbSeminario.getStyleClass().add("legenda-chip-seminario");
        this.lbAltro.getStyleClass().add("legenda-chip-laurea");
    }
    
    /**
     * @brief Getter del nodo radice della scena.
     * La restituzione avviene come Parent per nascondere all'esterno l'implementazione della view e, dunque, per favorirne la manutenibilità.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Nodo radice Parent (BorderPane) della vista.
     */
    public Parent getRoot()
    {
        return this.root;
    }

    /*
    ===========================================
    Getter delle Property:
    ===========================================
    */
    /**
     * @brief Getter della property relativa alla data selezionata nel filtro di ricerca.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Data selezionata dall'utente.
     */
    public ObjectProperty<LocalDate> getDatePickerValueProperty()
    {
        return datePicker.valueProperty();
    }

    /**
     * @brief Getter della property relativa all'ora di inizio attività inserita nel filtro.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfStartHour.
     */
    public StringProperty getTfStartHourTextProperty()
    {
        return tfStartHour.textProperty();
    }

    /**
     * @brief Getter della property relativa all'ora di fine attività inserita nel filtro.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfEndHour.
     */
    public StringProperty getTfEndHourTextProperty()
    {
        return tfEndHour.textProperty();
    }

    /**
     * @brief Getter della property relativa al codice aula inserito nel filtro.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfCodiceAula.
     */
    public StringProperty getTfCodiceAulaTextProperty()
    {
        return tfCodiceAula.textProperty();
    }

    /**
     * @brief Getter della property relativa all'email del docente inserito nel filtro.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfEmailDocente.
     */
    public StringProperty getTfEmailDocenteTextProperty()
    {
        return tfEmailDocente.textProperty();
    }

    /**
     * @brief Getter della property relativa alla tipologia di attività selezionata nel filtro.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Tipo di attività scelta nella comboBox.
     */
    public ObjectProperty<TipoAttivita> getCbTipoAttivitaValueProperty()
    {
        return cbTipoAttivita.valueProperty();
    }
    
    /*
    ===========================================
    Gestione della tabella:
    ===========================================
    */
    /**
     * @brief Popola la tabella con le righe delle prenotazioni riportate in input.
     * @param[in] prenotazioni Lista osservabile di righe da mostrare nella TableView.
     * @pre prenotazioni != null.
     * @post La tabella viene aggiornata (il sistema è reattivo) con gli elementi forniti.
     */
    public void setPrenotazioni(ObservableList<RigaPrenotazione> prenotazioni)
    {
        this.tabella.setItems(prenotazioni); //Imposta la lista osservabile della tabella
    }

    /**
     * @brief Restituisce la riga attualmente selezionata nella tabella delle prenotazioni.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return RigaPrenotazione selezionata, oppure null se nessuna riga è selezionata.
     */
    public RigaPrenotazione getPrenotazioneSelezionata()
    {
        return this.tabella.getSelectionModel().getSelectedItem();
    }

    /**
     * @brief Getter della property in sola lettura relativa alla riga selezionata nella tabella.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Property della riga selezionata della tabella.
     */
    public ReadOnlyObjectProperty<RigaPrenotazione> tabellaSelectedItemProperty()
    {
        return this.tabella.getSelectionModel().selectedItemProperty();
    }

    /*
    ===========================================
    Setter dei comportamenti dei pulsanti centrali:
    ===========================================
    */
    /**
     * @brief Associa un handler all'evento di click sul pulsante Nuova Prenotazione.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btNuovaPrenotazione.
     */
    public void btNuovaPrenotazioneSetOnAction(EventHandler<ActionEvent> e)
    {
        btNuovaPrenotazione.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Cerca.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btCerca.
     */
    public void btCercaSetOnAction(EventHandler<ActionEvent> e)
    {
        btCerca.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Reset dei filtri.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btReset.
     */
    public void btResetSetOnAction(EventHandler<ActionEvent> e)
    {
        btReset.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Modifica Prenotazione.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btModificaPrenotazione.
     */
    public void btModificaPrenotazioneSetOnAction(EventHandler<ActionEvent> e)
    {
        btModificaPrenotazione.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Rimuovi Prenotazione.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btRimuoviPrenotazione.
     */
    public void btRimuoviPrenotazioneSetOnAction(EventHandler<ActionEvent> e)
    {
        btRimuoviPrenotazione.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Rimuovi Occorrenza.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btRimuoviOccorrenza.
     */
    public void btRimuoviOccorrenzaSetOnAction(EventHandler<ActionEvent> e)
    {
        btRimuoviOccorrenza.setOnAction(e);
    }

    /**
     * @brief Collega la proprietà di disabilitazione del pulsante Modifica Prenotazione a un valore osservabile.
     * @param[in] booleanObservable Valore booleano osservabile che controlla l'abilitazione del pulsante.
     * @pre booleanObservable != null.
     * @post La disableProperty di btModificaPrenotazione è vincolata a booleanObservable.
     */
    public void btModificaPrenotazioneSetDisableProperty(ObservableValue<Boolean> booleanObservable)
    {
        btModificaPrenotazione.disableProperty().bind(booleanObservable);
    }

    /**
     * @brief Collega la proprietà di disabilitazione del pulsante Rimuovi Prenotazione a un valore osservabile.
     * @param[in] booleanObservable Valore booleano osservabile che controlla l'abilitazione del pulsante.
     * @pre booleanObservable != null.
     * @post La disableProperty di btRimuoviPrenotazione è vincolata a booleanObservable.
     */
    public void btRimuoviPrenotazioneSetDisableProperty(ObservableValue<Boolean> booleanObservable)
    {
        btRimuoviPrenotazione.disableProperty().bind(booleanObservable);
    }

    /**
     * @brief Collega la proprietà di disabilitazione del pulsante Rimuovi Occorrenza a un valore osservabile.
     * @param[in] booleanObservable Valore booleano osservabile che controlla l'abilitazione del pulsante.
     * @pre booleanObservable != null.
     * @post La disableProperty di btRimuoviOccorrenza è vincolata a booleanObservable.
     */
    public void btRimuoviOccorrenzaSetDisableProperty(ObservableValue<Boolean> booleanObservable)
    {
        btRimuoviOccorrenza.disableProperty().bind(booleanObservable);
    }

    /*
    ===================================================
    Setter dei comportamenti dei pulsanti della sidebar:
    ===================================================
    */
    /**
     * @brief Associa un handler all'evento di click sul pulsante btDashboardView.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btDashBoardView.
     */
    public void btDashBoardViewSetOnAction(EventHandler<ActionEvent> e)
    {
        btDashBoardView.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante btPrenotazioniView.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btPrenotazioniView.
     */
    public void btPrenotazioniViewSetOnAction(EventHandler<ActionEvent> e)
    {
        btPrenotazioniView.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante btAuleView.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btAuleView.
     */
    public void btAuleViewSetOnAction(EventHandler<ActionEvent> e)
    {
        btAuleView.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante btDocentiView.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btDocentiView.
     */
    public void btDocentiViewSetOnAction(EventHandler<ActionEvent> e)
    {
        btDocentiView.setOnAction(e);
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Configura la RowFactory della tabella per colorare le righe in base alla tipologia di attività.
     * @pre tabella != null.
     * @post Ogni riga della tabella assume uno stile di sfondo coerente con la legenda colori della vista.
     */
    private void impostaColoriRighe()
    {
        
    }
    
    /**
     * @brief Classe innestata che rappresenta una voce nella TableView
     * @see DF-19
     * @author Andrea Ubaldo Buscetto
     */
    public static class RigaPrenotazione
    {
       /**
        * @brief Attributi d'istanza
        * Sono private in accordo con quanto richiesto dal principio dell'information hiding
        */
        private Prenotazione prenotazione;
        private LocalDate dataOccorrenza;
        
        /**
         * @brief Costruttore per una riga della tabella delle prenotazioni
         * @param[in] prenotazione Prenotazione da inserire nella tabella
         * @param[in] dataOccorrenza  Identifica l'occorrenza della prenotazione da inserire nella tabella
         * @pre prenotazione != null && dataOccorrenza != null
         * @post Viene creata ed inizializzata un'istanza della classe. La valorizzazione degli attributi segue i parametri forniti in input.
         * @throws IllegalArgumentException Viene sollevata se le precondizioni non sono verificate.
         * 
         */
        public RigaPrenotazione(Prenotazione prenotazione, LocalDate dataOccorrenza)
        {
            if(prenotazione == null || dataOccorrenza == null) throw new IllegalArgumentException("La prenotazione e la data devono essere valorizzati!");
            this.prenotazione = prenotazione;
            this.dataOccorrenza = dataOccorrenza;
        }

        /*
        ===========================================
        Getter degli attributi:
        ===========================================
        */
        /**
         * @brief Getter della prenotazione associata alla riga.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Prenotazione associata alla riga.
         */
        public Prenotazione getPrenotazione()
        {
            return this.prenotazione;
        }

        /**
         * @brief Getter della data della occorrenza corrente.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Data dell'occorrenza.
         */
        public LocalDate getDataOccorrenza()
        {
            return this.dataOccorrenza;
        }

        /*
        ===========================================
        Getter dei dati delle colonne (DF-19):
        ===========================================
        */
        /**
         * @brief Restituisce la data dell'occorrenza.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Rappresentazione testuale (String) della data di occorrenza.
         */
        public String getData()
        {
            return this.dataOccorrenza.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }

        /**
         * @brief Restituisce la fascia oraria (come stringa) per la colonna Orario.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Rappresentazione testuale (Stringa) della fascia oraria.
         */
        public String getOrario()
        {
            return this.prenotazione.getFasciaOraria().toString();
        }

        /**
         * @brief Restituisce l'identificativo dell'aula per la colonna Aula.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Rappresentazione testuale (String) dell'aula prenotata.
         */
        public String getAula()
        {
            return this.prenotazione.getAula().getCodice();
        }

        /**
         * @brief Restituisce il nominativo del docente per la colonna Docente.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Rappresentazione testuale del docente associato.
         */
        public String getDocente()
        {
            return this.prenotazione.getDocente().getEmail();
        }

        /**
         * @brief Restituisce la tipologia di attività per la colonna Tipologia.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Rappresentazione testuale (String) del tipo di attività associata all'occorrenza.
         */
        public String getTipologia()
        {
            return this.prenotazione.getTipoAttivita().toString();
        }

        /**
         * @brief Restituisce la denominazione dell'attività per la colonna Denominazione.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Denominazione dell'attività svolta in aula per l'occorrenza corrente.
         */
        public String getDenominazione()
        {
            return this.prenotazione.getDenominazioneAttivita();
        }

        /**
         * @brief Restituisce informazioni circa la ricorrenza della prenotazione per la colonna Ricorrenza.
         * @pre Nessuna.
         * @post Lo stato dell'oggetto non viene modificato.
         * @return Descrizione testuale della ricorrenza (es. "Ricorrente" o "Singola").
         */
        public String getRicorrenza() //Lo si potrebbe sostituire con una checkbox?(!)
        {
            if(this.prenotazione.isRicorrente()) return "Ricorrente";
            else return "Singola";  
        }
    }
}