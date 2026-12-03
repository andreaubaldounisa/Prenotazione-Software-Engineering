package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * @brief Scena «Configurazione»: periodo accademico, festività e dominio e-mail.
 *
 * Contiene solo controlli grafici; li collega ConfigurazioneController.
 * Le etichette «attuale» mostrano i valori salvati, i campi sotto quelli in modifica.
 */
public class ConfigurazioneView {

    private final BorderPane root;

    // periodo e festività
    private final Label lblPeriodoAttuale;
    private final DatePicker dpInizio;
    private final DatePicker dpFine;
    private final DatePicker dpFestivita;
    private final ListView<LocalDate> lvFestivita;
    private final Button btnAggiungiFestivita;
    private final Button btnRimuoviFestivita;
    private final Button btnSalvaPeriodo;

    // dominio e-mail
    private final Label lblDominioAttuale;
    private final TextField tfDominio;
    private final Button btnSalvaDominio;

    public ConfigurazioneView() {
        root = new BorderPane();

        lblPeriodoAttuale = new Label();
        dpInizio = new DatePicker();
        dpFine = new DatePicker();
        dpFestivita = new DatePicker();
        lvFestivita = new ListView<>();
        btnAggiungiFestivita = new Button("Aggiungi festività");
        btnRimuoviFestivita = new Button("Rimuovi festività");
        btnSalvaPeriodo = new Button("Salva periodo");

        lblDominioAttuale = new Label();
        tfDominio = new TextField();
        btnSalvaDominio = new Button("Salva dominio");

        layout();
    }

    // dispone i controlli nella scena
    private void layout() {
        root.setCenter(new VBox(8,
                lblPeriodoAttuale, dpInizio, dpFine, dpFestivita,
                btnAggiungiFestivita, lvFestivita, btnRimuoviFestivita, btnSalvaPeriodo,
                lblDominioAttuale, tfDominio, btnSalvaDominio));
    }

    /** @return il nodo radice, da inserire nella finestra (Main) */
    public BorderPane getRoot() {
        return root;
    }

    public Label getLblPeriodoAttuale() {
        return lblPeriodoAttuale;
    }

    public DatePicker getDpInizio() {
        return dpInizio;
    }

    public DatePicker getDpFine() {
        return dpFine;
    }

    public DatePicker getDpFestivita() {
        return dpFestivita;
    }

    public ListView<LocalDate> getLvFestivita() {
        return lvFestivita;
    }

    public Button getBtnAggiungiFestivita() {
        return btnAggiungiFestivita;
    }

    public Button getBtnRimuoviFestivita() {
        return btnRimuoviFestivita;
    }

    public Button getBtnSalvaPeriodo() {
        return btnSalvaPeriodo;
    }

    public Label getLblDominioAttuale() {
        return lblDominioAttuale;
    }

    public TextField getTfDominio() {
        return tfDominio;
    }

    public Button getBtnSalvaDominio() {
        return btnSalvaDominio;
    }

    // ---- precompilazione dei campi ----

    /** @brief Mostra le date del periodo nei due selettori. */
    public void setPeriodo(LocalDate inizio, LocalDate fine) {
        dpInizio.setValue(inizio);
        dpFine.setValue(fine);
    }

    /** @brief Mostra l'elenco delle festività. */
    public void setFestivita(Collection<LocalDate> festivita) {
        lvFestivita.getItems().setAll(festivita);
    }

    /** @brief Mostra il dominio e-mail nel campo di testo. */
    public void setDominio(String dominio) {
        tfDominio.setText(dominio);
    }
}
