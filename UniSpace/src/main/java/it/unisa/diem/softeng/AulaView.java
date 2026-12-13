package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.CriterioRicercaAule;
import java.time.LocalDate;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * @brief View per a gestione delle aule..
 * @author Andrea Ubaldo Buscetto
 */
public class AulaView
{

    private final BorderPane root = new BorderPane();

    private final ComboBox<CriterioRicercaAule> cbCriterio = new ComboBox<>();
    private final TextField tfValore = new TextField();
    private final Button btCerca = new Button("Cerca");
    private final Button btMostraTutte = new Button("Mostra tutte");

    private final DatePicker dpData = new DatePicker();
    private final TextField tfOraInizio = new TextField();
    private final TextField tfOraFine = new TextField();
    private final Button btDisponibili = new Button("Aule disponibili");

    private final TableView<Aula> tabella = new TableView<>();

    private final TextField tfCodice = new TextField();
    private final TextField tfNome = new TextField();
    private final TextField tfEdificio = new TextField();
    private final TextField tfPiano = new TextField();
    private final TextField tfCapienza = new TextField();
    private final Button btNuova = new Button("Nuova aula");
    private final Button btSalva = new Button("Salva aula");
    private final Button btElimina = new Button("Elimina aula");

    public AulaView() 
    {
        cbCriterio.setItems(FXCollections.observableArrayList(CriterioRicercaAule.values()));
        cbCriterio.getSelectionModel().selectFirst();
        tfValore.setPromptText("Valore da cercare");
        dpData.setConverter(Formati.convertitoreData());
        dpData.setPromptText("gg-mm-aaaa");
        tfOraInizio.setPromptText("09:00");
        tfOraFine.setPromptText("11:00");
        configuraColonne();
        applicaClassiDiStile();
        layout();
        Stile.applica(root);
    }

    private void configuraColonne() 
    {
        aggiungiColonna("Codice", c -> c.getCodice());
        aggiungiColonna("Nome", c -> c.getNome());
        aggiungiColonna("Edificio", c -> c.getEdificio());
        aggiungiColonna("Piano", c -> String.valueOf(c.getPiano()));
        aggiungiColonna("Capienza", c -> String.valueOf(c.getCapienza()));
        tabella.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabella.setPlaceholder(new Label("Nessuna aula"));
    }

    private void aggiungiColonna(String titolo, java.util.function.Function<Aula, String> valore) {
        TableColumn<Aula, String> colonna = new TableColumn<>(titolo);
        colonna.setCellValueFactory(c -> new ReadOnlyStringWrapper(valore.apply(c.getValue())));
        tabella.getColumns().add(colonna);
    }

    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        btSalva.getStyleClass().add("pulsante-primario");
        btCerca.getStyleClass().add("pulsante-secondario");
        btDisponibili.getStyleClass().add("pulsante-secondario");
        btElimina.getStyleClass().add("pulsante-pericolo");
    }

    private void layout() {
        Label titolo = new Label("Gestione Aule");
        titolo.getStyleClass().add("titolo-pagina");
        HBox ricerca = new HBox(10, cbCriterio, tfValore, btCerca, btMostraTutte);
        HBox disponibilita = new HBox(10, dpData, tfOraInizio, tfOraFine, btDisponibili);

        GridPane modulo = new GridPane();
        modulo.setHgap(10);
        modulo.setVgap(8);
        String[] etichette = {"Codice *", "Nome *", "Edificio *", "Piano *", "Capienza *"};
        TextField[] campi = {tfCodice, tfNome, tfEdificio, tfPiano, tfCapienza};
        for (int i = 0; i < campi.length; i++) {
            modulo.add(new Label(etichette[i]), 0, i);
            modulo.add(campi[i], 1, i);
        }
        VBox destra = new VBox(12, modulo, new HBox(10, btNuova, btSalva, btElimina));

        HBox centro = new HBox(16, tabella, destra);
        HBox.setHgrow(tabella, Priority.ALWAYS);
        VBox.setVgrow(centro, Priority.ALWAYS);

        VBox contenuto = new VBox(14, titolo, ricerca, disponibilita, centro);
        contenuto.setPadding(new Insets(24, 28, 16, 28));
        root.setCenter(contenuto);
    }

    public Parent getRoot() {
        return root;
    }

    public ObjectProperty<CriterioRicercaAule> getCbCriterioValueProperty() {
        return cbCriterio.valueProperty();
    }

    public StringProperty getTfValoreTextProperty() {
        return tfValore.textProperty();
    }

    public ObjectProperty<LocalDate> getDpDataValueProperty() {
        return dpData.valueProperty();
    }

    public StringProperty getTfOraInizioTextProperty() {
        return tfOraInizio.textProperty();
    }

    public StringProperty getTfOraFineTextProperty() {
        return tfOraFine.textProperty();
    }

    public StringProperty getTfCodiceTextProperty() {
        return tfCodice.textProperty();
    }

    public StringProperty getTfNomeTextProperty() {
        return tfNome.textProperty();
    }

    public StringProperty getTfEdificioTextProperty() {
        return tfEdificio.textProperty();
    }

    public StringProperty getTfPianoTextProperty() {
        return tfPiano.textProperty();
    }

    public StringProperty getTfCapienzaTextProperty() {
        return tfCapienza.textProperty();
    }

    public void setAule(ObservableList<Aula> aule) {
        tabella.setItems(aule);
    }

    public Aula getAulaSelezionata() {
        return tabella.getSelectionModel().getSelectedItem();
    }

    public ReadOnlyObjectProperty<Aula> getTabellaSelectedItemProperty() {
        return tabella.getSelectionModel().selectedItemProperty();
    }

    public void deseleziona() {
        tabella.getSelectionModel().clearSelection();
    }

    public void btCercaSetOnAction(EventHandler<ActionEvent> e) {
        btCerca.setOnAction(e);
    }

    public void btMostraTutteSetOnAction(EventHandler<ActionEvent> e) {
        btMostraTutte.setOnAction(e);
    }

    public void btDisponibiliSetOnAction(EventHandler<ActionEvent> e) {
        btDisponibili.setOnAction(e);
    }

    public void btNuovaSetOnAction(EventHandler<ActionEvent> e) {
        btNuova.setOnAction(e);
    }

    public void btSalvaSetOnAction(EventHandler<ActionEvent> e) {
        btSalva.setOnAction(e);
    }

    public void btEliminaSetOnAction(EventHandler<ActionEvent> e) {
        btElimina.setOnAction(e);
    }

    public void btEliminaSetDisableProperty(ObservableValue<Boolean> condizione) {
        btElimina.disableProperty().bind(condizione);
    }
}
