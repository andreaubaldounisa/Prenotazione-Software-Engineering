/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package  it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.DocenteNonValidoException;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import it.unisa.diem.softeng.Esterno.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Franc
 */
public class DocenteView extends BorderPane {

    private static final String UNISPACE_LOGO_URL =
        "https://raw.githubusercontent.com/andreaubaldounisa/Prenotazione-Software-Engineering/3bdae6194a040aef6e8c95d6589e9dfb71b7dc14/UniSpace/resources/logo.jpg";

    private DocenteController controller;

    private final Button btnNuovoDocente = new Button("+ Nuovo Docente");
    private final TextField txtRicerca = new TextField();
    private final Button btnCerca = new Button("Cerca");
    private final Button btnMostraTutti = new Button("Mostra Tutti");

    private final TableView<Docente> tableDocenti = new TableView<>();
    private final TableColumn<Docente, String> colCognome = new TableColumn<>("COGNOME ▲");
    private final TableColumn<Docente, String> colNome = new TableColumn<>("NOME");
    private final TableColumn<Docente, String> colEmail = new TableColumn<>("E-MAIL ISTITUZIONALE (Univoca)");

    private final TextField txtCognome = new TextField();
    private final TextField txtNome = new TextField();
    private final TextField txtEmail = new TextField();
    private final Button btnSalva = new Button("✓ Salva Docente");
    private final Button btnElimina = new Button("🗑 Elimina");

    private final Label lblStatusPill = new Label("Nuovo docente: l'e-mail deve essere univoca");

    /** E-mail originale del docente selezionato in modifica; null se in inserimento. */
    private String vecchiaEmailSelezionata;
    private String criterioAttuale = "COGNOME";

    /**
     * @brief Costruisce la vista completa con sidebar, area centrale e barra di stato.
     */
    public DocenteView() {
        setStyle("-fx-background-color: #f8fafc; -fx-font-family: 'Segoe UI', 'Inter', sans-serif;");
        setLeft(buildSidebar());
        setCenter(buildMainContent());
        setBottom(buildBottomStatusBar());
        configureTable();
        bindViewActions();
    }

    /**
     * @brief Associa il controller alla vista.
     * @param controller Istanza di DocenteController.
     */
    public void setController(DocenteController controller) {
        this.controller = controller;
    }

    /**
     * @brief Aggiorna la vista ripristinando il form e rinfrescando la tabella.
     */
    public void aggiornaView() {
        pulisciFormNuovoDocente();
        tableDocenti.refresh();
    }

    /**
     * @brief Mostra la lista dei docenti nella tabella.
     * @param listaDocenti Lista da visualizzare.
     */
    public void mostraListaDocenti(List<Docente> listaDocenti) {
        tableDocenti.setItems(FXCollections.observableArrayList(listaDocenti));
    }

    /**
     * @brief Aggiorna la tabella con la lista ordinata.
     * @param listaOrdinata Lista ordinata dei docenti.
     */
    public void aggiornaLista(List<Docente> listaOrdinata) {
        tableDocenti.setItems(FXCollections.observableArrayList(listaOrdinata));
    }

    /**
     * @brief Mostra i docenti risultanti dalla ricerca.
     * @param risultatiRicerca Lista filtrata.
     */
    public void mostraDocentiFiltrati(List<Docente> risultatiRicerca) {
        tableDocenti.setItems(FXCollections.observableArrayList(risultatiRicerca));
    }

    /**
     * @brief Svuota la tabella quando non ci sono docenti.
     */
    public void mostraListaVuota() {
        tableDocenti.getItems().clear();
    }

    /**
     * @brief Aggiorna il messaggio nella pillola di stato in basso.
     * @param messaggio Testo da visualizzare.
     */
    public void mostraStato(String messaggio) {
        lblStatusPill.setText(messaggio);
    }

    private ImageView createUniSpaceLogoView() {
        if (UNISPACE_LOGO_URL == null || UNISPACE_LOGO_URL.trim().isEmpty()) {
            return null;
        }
        try {
            Image img = new Image(UNISPACE_LOGO_URL, 34, 34, true, true, true);
            ImageView logoView = new ImageView(img);
            logoView.setFitWidth(34);
            logoView.setFitHeight(34);
            logoView.setPreserveRatio(true);
            return logoView;
        } catch (Exception ex) {
            return null;
        }
    }

    private VBox buildSidebar() {
        VBox sidebar = new VBox(12);
        sidebar.setPrefWidth(220);
        sidebar.setPadding(new Insets(18, 14, 18, 14));
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e5e7eb; -fx-border-width: 0 1 0 0;");

        HBox brandBox = new HBox(10);
        brandBox.setAlignment(Pos.CENTER_LEFT);

        ImageView logoImg = createUniSpaceLogoView();
        if (logoImg != null) {
            brandBox.getChildren().add(logoImg);
        } else {
            StackPane fallbackBadge = new StackPane();
            fallbackBadge.setPrefSize(34, 34);
            fallbackBadge.setStyle("-fx-background-color: #1d4ed8; -fx-background-radius: 8;");
            Label badgeText = new Label("US");
            badgeText.setStyle("-fx-text-fill: #ffffff; -fx-font-weight: bold;");
            fallbackBadge.getChildren().add(badgeText);
            brandBox.getChildren().add(fallbackBadge);
        }

        Label brandName = new Label("UniSpace");
        brandName.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");
        brandBox.getChildren().add(brandName);

        Button btnDashboard = createNavButton("◦  Dashboard Home", false);
        Label lblPrenotazioni = createSectionLabel("GESTIONE PRENOTAZIONI");
        Button btnPrenotazioni = createNavButton("🗓  Prenotazioni e Disponibilità", false);
        Label lblAnagrafiche = createSectionLabel("ANAGRAFICHE");
        Button btnAule = createNavButton("⊞  Gestione Aule", false);
        Button btnDocenti = createNavButton("👤  Gestione Docenti", true);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label lblLocalData = new Label("●  Sistema Attivo (Dati locali)");
        lblLocalData.setMaxWidth(Double.MAX_VALUE);
        lblLocalData.setPadding(new Insets(8, 10, 8, 10));
        lblLocalData.setStyle(
                "-fx-background-color: #ecfdf5; "
                + "-fx-text-fill: #047857; "
                + "-fx-font-size: 11px; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 6;"
        );

        sidebar.getChildren().addAll(
                brandBox,
                btnDashboard,
                lblPrenotazioni,
                btnPrenotazioni,
                lblAnagrafiche,
                btnAule,
                btnDocenti,
                spacer,
                lblLocalData
        );
        return sidebar;
    }

    private Label createSectionLabel(String text) {
        Label lbl = new Label(text);
        lbl.setPadding(new Insets(10, 8, 2, 8));
        lbl.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #94a3b8;");
        return lbl;
    }

    private Button createNavButton(String text, boolean active) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(9, 10, 9, 10));
        if (active) {
            btn.setStyle(
                    "-fx-background-color: #eff6ff; "
                    + "-fx-text-fill: #1d4ed8; "
                    + "-fx-font-weight: bold; "
                    + "-fx-background-radius: 6;"
            );
        } else {
            btn.setStyle(
                    "-fx-background-color: transparent; "
                    + "-fx-text-fill: #475569; "
                    + "-fx-background-radius: 6;"
            );
        }
        return btn;
    }

    private VBox buildMainContent() {
        VBox main = new VBox(16);
        main.setPadding(new Insets(24, 28, 16, 28));

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label title = new Label("Gestione Docenti");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");
        Label subtitle = new Label("Visualizza l'elenco ordinato per cognome e nome, cerca, modifica o aggiungi docenti.");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #64748b;");
        titleBox.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        btnNuovoDocente.setPadding(new Insets(9, 16, 9, 16));
        btnNuovoDocente.setStyle(
                "-fx-background-color: #16a34a; "
                + "-fx-text-fill: #ffffff; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 6; "
                + "-fx-cursor: hand;"
        );

        header.getChildren().addAll(titleBox, spacer, btnNuovoDocente);

        HBox searchBar = new HBox(10);
        searchBar.setPadding(new Insets(12));
        searchBar.setAlignment(Pos.CENTER_LEFT);
        searchBar.setStyle(
                "-fx-background-color: #ffffff; "
                + "-fx-border-color: #e2e8f0; "
                + "-fx-border-radius: 8; "
                + "-fx-background-radius: 8;"
        );

        txtRicerca.setPromptText("🔍  Cerca docente per Cognome o E-mail istituzionale...");
        txtRicerca.setPrefHeight(34);
        HBox.setHgrow(txtRicerca, Priority.ALWAYS);
        txtRicerca.setStyle(
                "-fx-background-color: #ffffff; "
                + "-fx-border-color: #cbd5e1; "
                + "-fx-border-radius: 6; "
                + "-fx-background-radius: 6;"
        );

        btnCerca.setPrefHeight(34);
        btnCerca.setPadding(new Insets(0, 16, 0, 16));
        btnCerca.setStyle(
                "-fx-background-color: #0284c7; "
                + "-fx-text-fill: #ffffff; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 6; "
                + "-fx-cursor: hand;"
        );

        btnMostraTutti.setPrefHeight(34);
        btnMostraTutti.setPadding(new Insets(0, 14, 0, 14));
        btnMostraTutti.setStyle(
                "-fx-background-color: #f8fafc; "
                + "-fx-text-fill: #334155; "
                + "-fx-border-color: #cbd5e1; "
                + "-fx-border-radius: 6; "
                + "-fx-background-radius: 6; "
                + "-fx-cursor: hand;"
        );

        searchBar.getChildren().addAll(txtRicerca, btnCerca, btnMostraTutti);

        VBox tableCard = new VBox(tableDocenti);
        HBox.setHgrow(tableCard, Priority.ALWAYS);
        VBox.setVgrow(tableCard, Priority.ALWAYS);
        tableCard.setStyle(
                "-fx-background-color: #ffffff; "
                + "-fx-border-color: #e2e8f0; "
                + "-fx-border-radius: 8; "
                + "-fx-background-radius: 8;"
        );

        VBox formCard = buildFormCard();
        formCard.setPrefWidth(310);

        HBox splitArea = new HBox(18, tableCard, formCard);
        VBox.setVgrow(splitArea, Priority.ALWAYS);

        main.getChildren().addAll(header, searchBar, splitArea);
        return main;
    }

    private void configureTable() {
        tableDocenti.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(tableDocenti, Priority.ALWAYS);

        colCognome.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCognome()));
        colNome.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNome()));
        colEmail.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));

        colEmail.setCellFactory(column -> new TableCell<Docente, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    setStyle("-fx-text-fill: #2563eb;");
                }
            }
        });

        tableDocenti.setRowFactory(tv -> new TableRow<Docente>() {
            @Override
            protected void updateItem(Docente item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setStyle("");
                } else if (isSelected()) {
                    setStyle("-fx-background-color: #fef08a; -fx-font-weight: bold;");
                } else {
                    setStyle("");
                }
            }
        });

        tableDocenti.getColumns().addAll(colCognome, colNome, colEmail);
    }

    private VBox buildFormCard() {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: #ffffff; "
                + "-fx-border-color: #e2e8f0; "
                + "-fx-border-radius: 8; "
                + "-fx-background-radius: 8;"
        );

        Label lblFormTitle = new Label("Dati Docente");
        lblFormTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

        VBox cognomeBox = createFieldGroup("Cognome *", txtCognome);
        VBox nomeBox = createFieldGroup("Nome *", txtNome);
        VBox emailBox = createFieldGroup("E-mail Istituzionale (Identificativo) *", txtEmail);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        btnSalva.setPrefHeight(36);
        btnSalva.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(btnSalva, Priority.ALWAYS);
        btnSalva.setStyle(
                "-fx-background-color: #16a34a; "
                + "-fx-text-fill: #ffffff; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 6; "
                + "-fx-cursor: hand;"
        );

        btnElimina.setPrefHeight(36);
        btnElimina.setPadding(new Insets(0, 14, 0, 14));
        btnElimina.setStyle(
                "-fx-background-color: #fef2f2; "
                + "-fx-text-fill: #dc2626; "
                + "-fx-border-color: #fecaca; "
                + "-fx-border-radius: 6; "
                + "-fx-background-radius: 6; "
                + "-fx-font-weight: bold; "
                + "-fx-cursor: hand;"
        );

        HBox actions = new HBox(10, btnSalva, btnElimina);
        actions.setAlignment(Pos.CENTER_LEFT);

        card.getChildren().addAll(lblFormTitle, cognomeBox, nomeBox, emailBox, spacer, actions);
        return card;
    }

    private VBox createFieldGroup(String labelText, TextField field) {
        Label lbl = new Label(labelText);
        lbl.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #334155;");
        field.setPrefHeight(34);
        field.setStyle(
                "-fx-background-color: #ffffff; "
                + "-fx-border-color: #cbd5e1; "
                + "-fx-border-radius: 6; "
                + "-fx-background-radius: 6;"
        );
        return new VBox(5, lbl, field);
    }

    private StackPane buildBottomStatusBar() {
        StackPane bar = new StackPane();
        bar.setPadding(new Insets(6, 16, 12, 16));
        lblStatusPill.setPadding(new Insets(6, 16, 6, 16));
        lblStatusPill.setStyle(
                "-fx-background-color: #1e293b; "
                + "-fx-text-fill: #ffffff; "
                + "-fx-font-size: 12px; "
                + "-fx-font-weight: bold; "
                + "-fx-background-radius: 20;"
        );
        bar.getChildren().add(lblStatusPill);
        return bar;
    }

    private void bindViewActions() {
        btnNuovoDocente.setOnAction(e -> pulisciFormNuovoDocente());

        btnCerca.setOnAction(e -> {
            if (controller != null) {
                controller.cercaDocenti(txtRicerca.getText());
            }
        });

        txtRicerca.setOnAction(e -> {
            if (controller != null) {
                controller.cercaDocenti(txtRicerca.getText());
            }
        });

        btnMostraTutti.setOnAction(e -> {
            txtRicerca.clear();
            if (controller != null) {
                controller.visualizzaListaDocenti();
            }
        });

        Label lblHeaderCognome = new Label("COGNOME ▲");
        lblHeaderCognome.setStyle("-fx-cursor: hand; -fx-font-weight: bold;");

        Label lblHeaderNome = new Label("NOME");
        lblHeaderNome.setStyle("-fx-cursor: hand; -fx-font-weight: bold;");

        lblHeaderCognome.setOnMouseClicked(event -> {
            if (controller != null) {
                criterioAttuale = "COGNOME";
                lblHeaderCognome.setText("COGNOME ▲");
                lblHeaderNome.setText("NOME");
                controller.ordinaDocenti("COGNOME");
            }
        });

        lblHeaderNome.setOnMouseClicked(event -> {
            if (controller != null) {
                criterioAttuale = "NOME";
                lblHeaderCognome.setText("COGNOME");
                lblHeaderNome.setText("NOME ▲");
                controller.ordinaDocenti("NOME");
            }
        });

        colCognome.setGraphic(lblHeaderCognome);
        colCognome.setText("");

        colNome.setGraphic(lblHeaderNome);
        colNome.setText("");

        tableDocenti.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                vecchiaEmailSelezionata = newVal.getEmail();
                txtCognome.setText(newVal.getCognome());
                txtNome.setText(newVal.getNome());
                txtEmail.setText(newVal.getEmail());
            }
            tableDocenti.refresh();
        });

        btnSalva.setOnAction(e -> {
            if (controller == null) {
                return;
            }
            String nome = txtNome.getText();
            String cognome = txtCognome.getText();
            String email = txtEmail.getText();

            if (vecchiaEmailSelezionata == null) {
                try {
                    controller.aggiungiDocente(nome, cognome, email);
                } catch (DocenteNonValidoException ex) {
                    Logger.getLogger(DocenteView.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ArchivioException ex) {
                    Logger.getLogger(DocenteView.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                Docente nuoviDati = new Docente(nome, cognome, email);
                try {
                    controller.modificaDocente(vecchiaEmailSelezionata, nuoviDati);
                } catch (DocenteNonValidoException ex) {
                    Logger.getLogger(DocenteView.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ArchivioException ex) {
                    Logger.getLogger(DocenteView.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

        btnElimina.setOnAction(e -> {
            if (controller != null) {
                Docente selezionato = tableDocenti.getSelectionModel().getSelectedItem();
                if (selezionato == null) {
                    selezionato = new Docente(txtNome.getText(), txtCognome.getText(), txtEmail.getText());
                }
                try {
                    controller.rimuoviDocente(selezionato);
                } catch (ArchivioException ex) {
                    Logger.getLogger(DocenteView.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    private void pulisciFormNuovoDocente() {
        vecchiaEmailSelezionata = null;
        tableDocenti.getSelectionModel().clearSelection();
        txtCognome.clear();
        txtNome.clear();
        txtEmail.clear();
        txtCognome.requestFocus();
    }
}