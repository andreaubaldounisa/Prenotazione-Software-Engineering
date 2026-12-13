package it.unisa.diem.softeng.PrenotazioneView;

import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import it.unisa.diem.softeng.Stile;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Formati;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * @brief Classe che rappresenta la vista secondaria (View) per l'inserimento e la modifica di una prenotazione.
 * Espone le property dei campi del form, i setter per gli eventi e i binding dei controlli, nonché i metodi di popolamento, blocco campi e pulizia del modulo.
 * @invariant root != null && centralPane != null
 * @see UI-1
 * @see UI-4
 * @see IF-3.1
 * @see IF-3.2
 * @see IF-3.3
 * @see DF-19
 * @author Andrea Ubaldo Buscetto
 */
public class FormPrenotazioneView
{
    /**
     * @brief Attributi d'istanza: contenitori principali.
     * Sono private in accordo con quanto richiesto dal principio di information-hiding.
     */
    private BorderPane root;
    private VBox intestazione;
    private ScrollPane centralPane;

    /**
     * @brief Attributi d'istanza: componenti dell'intestazione.
     */
    private HBox hboxLogo;
    private ImageView logo;
    private VBox intestazioneVBox;
    private Label lbTitoloView;
    private Label lbDescrizioneView;

    /**
     * @brief Attributi d'istanza: contenitori dell'area centrale.
     */
    private HBox centralPaneHBox;
    private VBox vboxLf;
    private VBox vboxRt;

    /**
     * @brief Attributi d'istanza: selezione della tipologia di prenotazione.
     */
    private VBox tipologiaBox;
    private Label lbTipologia;
    private HBox tipologiaRow;
    private ToggleGroup rbGroup;
    private RadioButton rbSingola;
    private RadioButton rbRicorrente;

    /**
     * @brief Attributi d'istanza: selezione di aula e docente.
     */
    private HBox rigaAulaDocente;
    private VBox aulaVBox;
    private Label lbAula;
    private ComboBox<Aula> cbAula;
    private VBox docenteVBox;
    private Label lbDocente;
    private ComboBox<Docente> cbDocente;

    /**
     * @brief Attributi d'istanza: selezione di tipo attività e denominazione.
     */
    private HBox rigaAttivita;
    private VBox tipoVBox;
    private Label lbTipoAttivita;
    private ComboBox<TipoAttivita> cbTipoAttivita;
    private VBox denominazioneVBox;
    private Label lbDenominazione;
    private TextField tfDenominazione;

    /**
     * @brief Attributi d'istanza: campi per date e fascia oraria.
     */
    private HBox rigaDataOrario;
    private VBox dataInizioVBox;
    private Label lbDataInizio;
    private DatePicker dpDataInizio;
    private VBox dataTermineVBox;
    private Label lbDataTermine;
    private DatePicker dpDataTermine;
    private VBox oraInizioVBox;
    private Label lbOraInizio;
    private TextField tfOraInizio;
    private VBox oraFineVBox;
    private Label lbOraFine;
    private TextField tfOraFine;

    /**
     * @brief Attributi d'istanza: separatore e pulsanti di azione del modulo.
     */
    private Separator separatore;
    private HBox rigaPulsanti;
    private Region spaziatorePulsanti;
    private Button btAnnulla;
    private Button btSalva;

    /**
     * @brief Attributi d'istanza: colonna destra informativa.
     */
    private VBox colonnaInfo;
    private VBox boxVerificaConflitti;
    private Label lbTitoloVerifica;
    private Label lbTestoVerifica;
    private VBox boxLegenda;
    private Label lbLegendaColori;
    private Label lbLezione;
    private Label lbEsame;
    private Label lbSeminario;
    private Label lbAltro;

    /*
    ===========================================
    Metodi:
    ===========================================
    */
    /**
     * @brief Costruttore che inizializza e organizza tutti i componenti grafici del modulo di prenotazione.
     * @pre Nessuna.
     * @post Viene creata un'istanza della vista con il layout inizializzato. La vista è correttamente organizzata.
     */
    public FormPrenotazioneView()
    {
        this.root = new BorderPane();
        this.intestazione = new VBox();
        this.intestazione.setPadding(new Insets(14, 18, 12, 18));
        this.intestazione.setSpacing(8);
        this.centralPane = new ScrollPane();
        this.centralPane.setFitToWidth(true);

        this.hboxLogo = new HBox();
        this.hboxLogo.setSpacing(10);
        this.hboxLogo.setAlignment(Pos.CENTER_LEFT);
        this.logo = new ImageView();
        //this.logo.setImage(new Image("testdarimuovere/logo.jpg"));
        this.logo.setPreserveRatio(true);
        this.logo.setFitHeight(48);
        this.intestazioneVBox = new VBox();
        this.intestazioneVBox.setSpacing(2);
        this.lbTitoloView = new Label("Nuova Prenotazione Aula");
        this.lbDescrizioneView = new Label("Compila i dati dell'attività. Il sistema verificherà l'assenza di sovrapposizioni su aule e docenti.");

        this.centralPaneHBox = new HBox();
        this.centralPaneHBox.setSpacing(18);
        this.centralPaneHBox.setPadding(new Insets(18));
        this.vboxLf = new VBox();
        this.vboxLf.setSpacing(14);
        this.vboxRt = new VBox();
        this.vboxRt.setSpacing(14);
        this.vboxRt.setPrefWidth(300);
        this.vboxRt.setMinWidth(260);

        this.tipologiaBox = new VBox();
        this.tipologiaBox.setSpacing(8);
        this.tipologiaBox.setPadding(new Insets(12));
        this.lbTipologia = new Label("Tipologia Prenotazione");
        this.tipologiaRow = new HBox();
        this.tipologiaRow.setSpacing(18);
        this.tipologiaRow.setAlignment(Pos.CENTER_LEFT);
        this.rbGroup = new ToggleGroup(); //Permette la selezione di solo 1 radio button per volta
        this.rbSingola = new RadioButton("Prenotazione Singola");
        this.rbSingola.setToggleGroup(this.rbGroup);
        this.rbRicorrente = new RadioButton("Ricorrenza Settimanale");
        this.rbRicorrente.setToggleGroup(this.rbGroup);
        this.rbSingola.setSelected(true);
        //this.rbSingola.selectedProperty().bindBidirectional(this.rbRicorrente.selectedProperty().not());
        this.rigaAulaDocente = new HBox();
        this.rigaAulaDocente.setSpacing(14);
        this.aulaVBox = new VBox();
        this.aulaVBox.setSpacing(4);
        this.lbAula = new Label("Aula da Prenotare *");
        this.cbAula = new ComboBox<>();
        this.cbAula.setPromptText("Seleziona aula...");
        this.cbAula.setMaxWidth(Double.MAX_VALUE);
        this.docenteVBox = new VBox();
        this.docenteVBox.setSpacing(4);
        this.lbDocente = new Label("Docente Responsabile *");
        this.cbDocente = new ComboBox<>();
        this.cbDocente.setPromptText("Seleziona docente...");
        this.cbDocente.setMaxWidth(Double.MAX_VALUE);

        this.rigaAttivita = new HBox();
        this.rigaAttivita.setSpacing(14);
        this.tipoVBox = new VBox();
        this.tipoVBox.setSpacing(4);
        this.lbTipoAttivita = new Label("Tipo di Attività *");
        this.cbTipoAttivita = new ComboBox<>();
        this.cbTipoAttivita.setItems(FXCollections.observableArrayList(TipoAttivita.values()));
        this.cbTipoAttivita.setPromptText("Lezione / Esame...");
        this.cbTipoAttivita.setPrefWidth(190);
        this.denominazioneVBox = new VBox();
        this.denominazioneVBox.setSpacing(4);
        this.lbDenominazione = new Label("Nome Insegnamento o Descrizione *");
        this.tfDenominazione = new TextField();
        this.tfDenominazione.setPromptText("Es. Ingegneria del Software, Seduta Esami, ecc.");

        this.rigaDataOrario = new HBox();
        this.rigaDataOrario.setSpacing(12);
        this.rigaDataOrario.setAlignment(Pos.BOTTOM_LEFT);
        this.dataInizioVBox = new VBox();
        this.dataInizioVBox.setSpacing(4);
        this.lbDataInizio = new Label("Data Inizio");
        this.dpDataInizio = new DatePicker();
        this.dpDataInizio.setPromptText("gg-mm-aaaa");
        this.dpDataInizio.setConverter(Formati.convertitoreData()); //DF-19
        this.dpDataInizio.setPrefWidth(145);
        this.dataTermineVBox = new VBox();
        this.dataTermineVBox.setSpacing(4);
        this.lbDataTermine = new Label("Data Termine");
        this.dpDataTermine = new DatePicker();
        this.dpDataTermine.setPromptText("gg-mm-aaaa");
        this.dpDataTermine.setConverter(Formati.convertitoreData()); //DF-19

        
        //this.dpDataTermine.setPromptText("Seleziona data");
        this.dpDataTermine.setPrefWidth(145);
        this.oraInizioVBox = new VBox();
        this.oraInizioVBox.setSpacing(4);
        this.lbOraInizio = new Label("Ora Inizio *");
        this.tfOraInizio = new TextField();
        this.tfOraInizio.setPromptText("Es. 09:00");
        this.tfOraInizio.setPrefWidth(85);
        this.oraFineVBox = new VBox();
        this.oraFineVBox.setSpacing(4);
        this.lbOraFine = new Label("Ora Fine *");
        this.tfOraFine = new TextField();
        this.tfOraFine.setPromptText("Es. 11:00");
        this.tfOraFine.setPrefWidth(85);

        this.separatore = new Separator();
        this.rigaPulsanti = new HBox();
        this.rigaPulsanti.setSpacing(10);
        this.rigaPulsanti.setAlignment(Pos.CENTER_RIGHT);
        this.spaziatorePulsanti = new Region();
        this.btAnnulla = new Button("Annulla");
        this.btAnnulla.setMinWidth(Button.USE_PREF_SIZE);
        this.btSalva = new Button("Salva Prenotazione");
        this.btSalva.setMinWidth(Button.USE_PREF_SIZE);

        this.colonnaInfo = new VBox();
        this.colonnaInfo.setSpacing(14);
        this.boxVerificaConflitti = new VBox();
        this.boxVerificaConflitti.setSpacing(6);
        this.boxVerificaConflitti.setPadding(new Insets(12));
        this.lbTitoloVerifica = new Label("Verifica Automatica Conflitti");
        this.lbTestoVerifica = new Label(
                "Il sistema controlla automaticamente che:\n"
                + "1. L'aula non sia già occupata nell'orario indicato\n"
                + "2. Il docente non abbia altre lezioni in contemporanea\n"
                + "3. Gli orari siano coerenti (Ora Fine > Ora Inizio)"
        );
        this.lbTestoVerifica.setWrapText(true);

        this.boxLegenda = new VBox();
        this.boxLegenda.setSpacing(6);
        this.boxLegenda.setPadding(new Insets(12));
        this.lbLegendaColori = new Label("Colori per Tipologia Attività");
        this.lbLezione = new Label("Lezione: Didattica ordinaria");
        this.lbEsame = new Label("Esame: Prove scritte e orali");
        this.lbSeminario = new Label("Seminario: Conferenze e workshop");
        this.lbAltro = new Label("Altro: Attività integrative e riunioni");

        layout();
        applicaStili();
    }

    /**
     * @brief Organizza gerarchicamente all'interno della scena i componenti grafici del modulo.
     * @pre Nessuna.
     * @post La vista è correttamente organizzata.
     */
    private void layout()
    {
        HBox.setHgrow(this.vboxLf, Priority.ALWAYS);
        HBox.setHgrow(this.aulaVBox, Priority.ALWAYS);
        HBox.setHgrow(this.docenteVBox, Priority.ALWAYS);
        HBox.setHgrow(this.denominazioneVBox, Priority.ALWAYS);
        HBox.setHgrow(this.spaziatorePulsanti, Priority.ALWAYS);

        this.root.setTop(this.intestazione);
        this.root.setCenter(this.centralPane);

        this.intestazione.getChildren().addAll(this.hboxLogo);
        this.hboxLogo.getChildren().addAll(this.logo, this.intestazioneVBox);
        this.intestazioneVBox.getChildren().addAll(this.lbTitoloView, this.lbDescrizioneView);

        this.centralPane.setContent(this.centralPaneHBox);
        this.centralPaneHBox.getChildren().addAll(this.vboxLf, this.vboxRt);

        this.vboxLf.getChildren().addAll(this.tipologiaBox, this.rigaAulaDocente, this.rigaAttivita, this.rigaDataOrario,
                this.separatore, this.rigaPulsanti);

        this.tipologiaBox.getChildren().addAll(this.lbTipologia, this.tipologiaRow);
        this.tipologiaRow.getChildren().addAll(this.rbSingola, this.rbRicorrente);

        this.rigaAulaDocente.getChildren().addAll(this.aulaVBox, this.docenteVBox);
        this.aulaVBox.getChildren().addAll(this.lbAula, this.cbAula);
        this.docenteVBox.getChildren().addAll(this.lbDocente, this.cbDocente);

        this.rigaAttivita.getChildren().addAll(this.tipoVBox, this.denominazioneVBox);
        this.tipoVBox.getChildren().addAll(this.lbTipoAttivita, this.cbTipoAttivita);
        this.denominazioneVBox.getChildren().addAll(this.lbDenominazione, this.tfDenominazione);

        this.rigaDataOrario.getChildren().addAll(this.dataInizioVBox, this.dataTermineVBox, this.oraInizioVBox, 
                this.oraFineVBox);
        this.dataInizioVBox.getChildren().addAll(this.lbDataInizio, this.dpDataInizio);
        this.dataTermineVBox.getChildren().addAll(this.lbDataTermine, this.dpDataTermine);
        this.oraInizioVBox.getChildren().addAll(this.lbOraInizio, this.tfOraInizio);
        this.oraFineVBox.getChildren().addAll(this.lbOraFine, this.tfOraFine);

        this.rigaPulsanti.getChildren().addAll(this.spaziatorePulsanti, this.btAnnulla, this.btSalva);

        this.vboxRt.getChildren().addAll(this.colonnaInfo);
        this.colonnaInfo.getChildren().addAll(this.boxVerificaConflitti, this.boxLegenda);
        this.boxVerificaConflitti.getChildren().addAll(this.lbTitoloVerifica, this.lbTestoVerifica);
        this.boxLegenda.getChildren().addAll(this.lbLegendaColori, this.lbLezione, this.lbEsame, this.lbSeminario,
                this.lbAltro);
    }
    
    /**
     * @brief Associa agli elementi grafici degli stili css.
     */
    private void applicaStili()
    {
        Stile.applica(root);

        this.root.getStyleClass().add("form-root");
        this.centralPane.getStyleClass().add("form-scroll-pane");
        this.centralPaneHBox.getStyleClass().add("form-content");
        this.intestazione.getStyleClass().add("form-header");
        this.lbTitoloView.getStyleClass().add("form-title");
        this.lbDescrizioneView.getStyleClass().add("form-subtitle");
        this.tipologiaBox.getStyleClass().add("form-card");
        this.boxLegenda.getStyleClass().add("form-card-legenda");
        this.lbLegendaColori.getStyleClass().add("legenda-title");
        this.btAnnulla.getStyleClass().add("btn-annulla");
        this.btSalva.getStyleClass().add("btn-salva");
        this.boxVerificaConflitti.getStyleClass().add("box-conflitti");
        this.lbTitoloVerifica.getStyleClass().add("conflitti-title");
        this.lbTestoVerifica.getStyleClass().add("conflitti-text");
        this.lbLezione.getStyleClass().add("badge-lezione");
        this.lbEsame.getStyleClass().add("badge-esame");
        this.lbSeminario.getStyleClass().add("badge-seminario");
        this.lbAltro.getStyleClass().add("badge-altro");
    }

    /**
     * @brief Getter del nodo radice della scena.
     * La restituzione avviene come Parent per nascondere all'esterno l'implementazione della view.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Nodo radice Parent della vista.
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
     * @brief Getter della property relativa alla selezione del radio button rbRicorrente.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return BooleanProperty associata a rbRicorrente.
     */
    public BooleanProperty getRbRicorrenteSelectedProperty()
    {
        return this.rbRicorrente.selectedProperty();
    }

    /**
     * @brief Getter della property relativa all'aula selezionata nella ComboBox cbAula.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Proprietà associata a cbAula.
     */
    public ObjectProperty<Aula> getCbAulaValueProperty()
    {
        return this.cbAula.valueProperty();
    }

    /**
     * @brief Getter della property relativa al docente selezionato nella ComboBox cbDocente.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Proprietà associata a cbDocente.
     */
    public ObjectProperty<Docente> getCbDocenteValueProperty()
    {
        return this.cbDocente.valueProperty();
    }

    /**
     * @brief Getter della property relativa al tipo di attività selezionato nella ComboBox cbTipoAttivita.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Proprietà associata a cbTipoAttivita.
     */
    public ObjectProperty<TipoAttivita> getCbTipoAttivitaValueProperty()
    {
        return this.cbTipoAttivita.valueProperty();
    }

    /**
     * @brief Getter della property testuale relativa alla denominazione dell'attività.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfDenominazione.
     */
    public StringProperty getTfDenominazioneTextProperty()
    {
        return this.tfDenominazione.textProperty();
    }

    /**
     * @brief Getter della property relativa alla data di inizio dell'attività.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Property associata al DatePicker dpDataInizio.
     */
    public ObjectProperty<LocalDate> getDpDataInizioValueProperty()
    {
        return this.dpDataInizio.valueProperty();
    }

    /**
     * @brief Getter della property relativa alla data di termine dell'attività.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return Property associata al DatePicker dpDataTermine.
     */
    public ObjectProperty<LocalDate> getDpDataTermineValueProperty()
    {
        return this.dpDataTermine.valueProperty();
    }

    /**
     * @brief Getter della property testuale relativa all'ora di inizio dell'attività.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfOraInizio.
     */
    public StringProperty getTfOraInizioTextProperty()
    {
        return this.tfOraInizio.textProperty();
    }

    /**
     * @brief Getter della property testuale relativa all'ora di fine dell'attività.
     * @pre Nessuna.
     * @post Lo stato della vista non viene modificato.
     * @return StringProperty associata al campo tfOraFine.
     */
    public StringProperty getTfOraFineTextProperty()
    {
        return this.tfOraFine.textProperty();
    }

    /*
    =================================================
    Setter dei comportamenti dei pulsanti e binding:
    =================================================
    */
    /**
     * @brief Associa un handler all'evento di click sul pulsante Salva.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btSalva.
     */
    public void btSalvaSetOnAction(EventHandler<ActionEvent> e)
    {
        this.btSalva.setOnAction(e);
    }

    /**
     * @brief Associa un handler all'evento di click sul pulsante Annulla.
     * @param[in] e Handler dell'evento ActionEvent.
     * @pre e != null.
     * @post Il comportamento specificato viene associato al pulsante btAnnulla.
     */
    public void btAnnullaSetOnAction(EventHandler<ActionEvent> e)
    {
        this.btAnnulla.setOnAction(e);
    }

    /**
     * @brief Collega la proprietà di disabilitazione del pulsante Salva a un valore booleano osservabile.
     * @param[in] booleanObservable Valore booleano osservabile che controlla la disabilitazione di btSalva.
     * @pre booleanObservable != null.
     * @post La disableProperty di btSalva è vincolata a booleanObservable.
     */
    public void btSalvaSetDisableProperty(ObservableValue<Boolean> booleanObservable)
    {
        this.btSalva.disableProperty().bind(booleanObservable);
    }

    /**
     * @brief Collega la proprietà di disabilitazione del DatePicker dpDataTermine a un valore booleano osservabile.
     * @param[in] booleanObservable Valore booleano osservabile che controlla la disabilitazione di dpDataTermine.
     * @pre booleanObservable != null.
     * @post La disableProperty di dpDataTermine è vincolata a booleanObservable.
     */
    public void dpDataTermineSetDisableProperty(ObservableValue<Boolean> booleanObservable)
    {
        this.dpDataTermine.disableProperty().bind(booleanObservable);
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Popola la ComboBox delle aule con la collezione fornita.
     * @param[in] aule Collezione di aule disponibili.
     * @pre aule != null.
     * @post La ComboBox cbAula contiene gli elementi forniti in input.
     */
    public void setAule(Collection<Aula> aule)
    {
        this.cbAula.setItems(FXCollections.observableList(new ArrayList(aule)));
    }

    /**
     * @brief Popola la ComboBox dei docenti con la collezione fornita.
     * @param[in] docenti Collezione di docenti disponibili.
     * @pre docenti != null.
     * @post La ComboBox cbDocente contiene gli elementi forniti in input.
     */
    public void setDocenti(Collection<Docente> docenti)
    {
        this.cbDocente.setItems(FXCollections.observableList(new ArrayList(docenti)));
    }

    /**
     * @brief Blocca o abilita i campi non modificabili in modalità modifica (UI-4).
     * @param[in] natura true se è consentito modificare la natura (singola/ricorrente) della prenotazione, false altrimenti.
     * @param[in] dataInizio true se è consentito modificare la data di inizio, false altrimenti.
     * @pre Nessuna.
     * @post Lo stato di modificabilità dei campi relativi alla natura e alla data di inizio è aggiornato.
     * @see UI-4
     */
    public void setCampiModificabili(boolean natura, boolean dataInizio)
    {
        this.rbSingola.setDisable(!natura);
        this.rbRicorrente.setDisable(!natura);
        this.dpDataInizio.setDisable(!dataInizio);
    }
    
    /**
     * @brief Chiude la schermata corrente senza salvate le operazioni in corso.
     * @pre Nessuna.
     * @post La schermata corrente è stata chiusa.
     */
    public void chiudi()
    {
        Scene scene = this.root.getScene();
        if (scene != null && scene.getWindow() instanceof Stage)
        {
            ((Stage) scene.getWindow()).close();
        }
    }
}