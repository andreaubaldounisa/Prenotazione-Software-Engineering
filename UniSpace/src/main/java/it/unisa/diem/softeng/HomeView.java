package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * @brief Cornice dell'applicazione dopo l'accesso: barra laterale con il menu e area centrale (mock-up 01_home).
 *
 * L'area centrale mostra la dashboard oppure la pagina di una sezione (Prenotazioni, Aule, Docenti,
 * Configurazione, Il mio account). La View non conosce le altre View: riceve dal Controller il
 * nodo radice da mostrare (mostraContenuto), così ogni sezione resta indipendente dalla cornice.
 *
 * La dashboard riproduce il mock-up: quattro schede con i numeri della giornata, l'orario delle
 * prenotazioni di oggi, le azioni rapide, l'utilizzo delle aule e la legenda delle tipologie.
 * I numeri arrivano già calcolati in un RiepilogoGiornata (mostraRiepilogo): la View li formatta soltanto.
 *
 * Contiene solo controlli grafici; li collega HomeController.
 */
public class HomeView {

    // ==================================================================
    // ATTRIBUTI: CONTENITORI PRINCIPALI
    // ==================================================================

    private final BorderPane root;
    private final StackPane areaContenuto;
    private final Parent dashboard;

    // ==================================================================
    // ATTRIBUTI: BARRA LATERALE
    // ==================================================================

    private final Button btDashboard;
    private final Map<Sezione, Button> vociMenu = new EnumMap<>(Sezione.class);
    private final HBox schedaUtente;
    private final Label lbNomeUtente;
    private final Label lbRuolo;

    // ==================================================================
    // ATTRIBUTI: DASHBOARD
    // ==================================================================

    // testata
    private final Label lbData;
    private final Label lbOra;

    // schede con i numeri della giornata
    private final Label lbPrenotazioniOggi;
    private final Label lbVariazione;
    private final Label lbAuleOccupate;
    private final Label lbAuleOccupateNota;
    private final Label lbAuleLibere;
    private final Label lbAuleLibereNota;
    private final Label lbDocenti;

    // orario di oggi
    private final Button btAggiorna;
    private final TableView<Prenotazione> tabellaOggi;
    private final TableColumn<Prenotazione, String> tcOra;
    private final TableColumn<Prenotazione, String> tcAula;
    private final TableColumn<Prenotazione, String> tcDocente;
    private final TableColumn<Prenotazione, Prenotazione> tcAttivita;

    // azioni rapide
    private final Button btNuovaPrenotazione;
    private final Button btCercaDisponibilita;
    private final Button btGestisciAule;
    private final Button btGestisciDocenti;

    // utilizzo delle aule
    private final Label lbPercentualeUtilizzo;
    private final ProgressBar pbUtilizzo;
    private final Label lbLegendaOccupate;
    private final Label lbLegendaLibere;

    // ==================================================================
    // COSTRUTTORE: ISTANZIAZIONE E INIZIALIZZAZIONE
    // ==================================================================

    /** @brief Istanzia i controlli, li dispone nella scena e applica lo stile. */
    public HomeView() {
        root = new BorderPane();
        areaContenuto = new StackPane();

        btDashboard = voceMenu("Dashboard Home", Icona.HOME);
        for (Sezione sezione : Sezione.values()) {
            vociMenu.put(sezione, voceMenu(sezione.getTitolo(), icona(sezione)));
        }
        schedaUtente = new HBox();
        lbNomeUtente = new Label();
        lbRuolo = new Label();

        lbData = new Label();
        lbOra = new Label();

        lbPrenotazioniOggi = new Label("0");
        lbVariazione = new Label();
        lbAuleOccupate = new Label("0");
        lbAuleOccupateNota = new Label();
        lbAuleLibere = new Label("0");
        lbAuleLibereNota = new Label();
        lbDocenti = new Label("0");

        btAggiorna = pulsanteConIcona("Aggiorna", Icona.AGGIORNA);
        tabellaOggi = new TableView<>();
        tcOra = new TableColumn<>("Ora");
        tcAula = new TableColumn<>("Aula");
        tcDocente = new TableColumn<>("Docente");
        tcAttivita = new TableColumn<>("Attività e Tipologia");

        btNuovaPrenotazione = new Button("+ Nuova Prenotazione");
        btCercaDisponibilita = pulsanteConIcona("Cerca Disponibilità", Icona.CERCA);
        btGestisciAule = pulsanteConIcona("Inserisci / Gestisci Aule", Icona.EDIFICIO);
        btGestisciDocenti = pulsanteConIcona("Inserisci / Gestisci Docenti", Icona.PERSONA);

        lbPercentualeUtilizzo = new Label();
        pbUtilizzo = new ProgressBar(0);
        lbLegendaOccupate = new Label();
        lbLegendaLibere = new Label();

        configuraTabella();
        applicaClassiDiStile();
        root.setLeft(creaBarraLaterale());
        dashboard = creaDashboard();
        root.setCenter(areaContenuto);
        Stile.applica(root);
        mostraDashboard();
    }

    // colonne dell'orario di oggi; l'ordine lo dà RiepilogoGiornata, quindi non si riordinano
    private void configuraTabella() {
        tcOra.setCellValueFactory(c -> new ReadOnlyStringWrapper(orario(c.getValue().getFasciaOraria())));
        tcAula.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getAula().getCodice()));
        tcDocente.setCellValueFactory(c -> new ReadOnlyStringWrapper(nomeDocente(c.getValue().getDocente())));
        tcAttivita.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue()));
        // badge colorato della tipologia seguito dalla denominazione
        tcAttivita.setCellFactory(colonna -> new TableCell<Prenotazione, Prenotazione>() {
            @Override
            protected void updateItem(Prenotazione prenotazione, boolean vuota) {
                super.updateItem(prenotazione, vuota);
                if (vuota || prenotazione == null) {
                    setGraphic(null);
                    return;
                }
                Label denominazione = new Label(prenotazione.getDenominazioneAttivita());
                HBox contenuto = new HBox(8, badge(prenotazione.getTipoAttivita()), denominazione);
                contenuto.setAlignment(Pos.CENTER_LEFT);
                setGraphic(contenuto);
                setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
            }
        });
        tabellaOggi.getColumns().add(tcOra);
        tabellaOggi.getColumns().add(tcAula);
        tabellaOggi.getColumns().add(tcDocente);
        tabellaOggi.getColumns().add(tcAttivita);
        for (TableColumn<Prenotazione, ?> colonna : tabellaOggi.getColumns()) {
            colonna.setSortable(false);
        }
        tcOra.setMaxWidth(1f * Integer.MAX_VALUE * 18);
        tcAula.setMaxWidth(1f * Integer.MAX_VALUE * 16);
        tcDocente.setMaxWidth(1f * Integer.MAX_VALUE * 26);
        tcAttivita.setMaxWidth(1f * Integer.MAX_VALUE * 40);
        tabellaOggi.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabellaOggi.setPlaceholder(new Label("Nessuna prenotazione per oggi"));
        tabellaOggi.setPrefHeight(236);
        tabellaOggi.setMinHeight(120);
    }

    // associo le classi del foglio di stile ai controlli
    private void applicaClassiDiStile() {
        root.getStyleClass().add("pagina");
        areaContenuto.getStyleClass().add("area-contenuto");
        schedaUtente.getStyleClass().add("scheda-utente");
        lbNomeUtente.getStyleClass().add("utente-nome");
        lbRuolo.getStyleClass().add("utente-ruolo");

        lbData.getStyleClass().add("data-testo");
        lbOra.getStyleClass().add("data-testo");

        lbPrenotazioniOggi.getStyleClass().addAll("numero-statistica", "numero-scuro");
        lbVariazione.getStyleClass().add("nota-statistica");
        lbAuleOccupate.getStyleClass().addAll("numero-statistica", "numero-blu");
        lbAuleOccupateNota.getStyleClass().add("nota-statistica");
        lbAuleLibere.getStyleClass().addAll("numero-statistica", "numero-verde");
        lbAuleLibereNota.getStyleClass().add("nota-statistica");
        lbDocenti.getStyleClass().addAll("numero-statistica", "numero-viola");

        btAggiorna.getStyleClass().add("pulsante-piccolo");
        tabellaOggi.getStyleClass().add("tabella-oggi");
        btNuovaPrenotazione.getStyleClass().add("btn-nuova-prenotazione");
        for (Button azione : new Button[]{btNuovaPrenotazione, btCercaDisponibilita, btGestisciAule, btGestisciDocenti}) {
            azione.setMaxWidth(Double.MAX_VALUE);
        }
        btCercaDisponibilita.getStyleClass().add("pulsante-azione");
        btGestisciAule.getStyleClass().add("pulsante-azione");
        btGestisciDocenti.getStyleClass().add("pulsante-azione");

        lbPercentualeUtilizzo.getStyleClass().add("percentuale-utilizzo");
        pbUtilizzo.getStyleClass().add("barra-utilizzo");
        lbLegendaOccupate.getStyleClass().add("legenda-occupate");
        lbLegendaLibere.getStyleClass().add("legenda-libere");
    }

    // ==================================================================
    // BARRA LATERALE
    // ==================================================================

    // logo, voci raggruppate come nel mock-up, utente connesso e stato del sistema in fondo
    private Node creaBarraLaterale() {
        Label titolo = new Label("UniSpace");
        titolo.getStyleClass().add("sidebar-marchio");
        HBox marchio = new HBox(); //new HBox(10, Stile.logo(38), titolo);
        marchio.setAlignment(Pos.CENTER_LEFT);
        marchio.setPadding(new Insets(0, 2, 12, 2));

        VBox barra = new VBox(4, marchio, new Separator(), btDashboard);
        barra.getStyleClass().addAll("sidebar", "sidebar-home");
        Sezione.Gruppo gruppoCorrente = null;
        for (Sezione sezione : Sezione.values()) {
            if (sezione.getGruppo() != gruppoCorrente) {
                gruppoCorrente = sezione.getGruppo();
                Label intestazione = new Label(gruppoCorrente.getIntestazione());
                intestazione.getStyleClass().add("sidebar-sezione");
                barra.getChildren().add(intestazione);
            }
            barra.getChildren().add(vociMenu.get(sezione));
        }

        schedaUtente.getChildren().add(new VBox(2, lbNomeUtente, lbRuolo));
        schedaUtente.setAlignment(Pos.CENTER_LEFT);

        Label pallino = new Label("●");
        pallino.getStyleClass().add("stato-sistema-attivo-pallino");
        Label testoStato = new Label("Sistema Attivo (Dati locali)");
        testoStato.getStyleClass().add("stato-sistema-attivo-testo");
        HBox stato = new HBox(8, pallino, testoStato);
        stato.setAlignment(Pos.CENTER_LEFT);
        stato.getStyleClass().add("stato-sistema-attivo");

        Region spazio = new Region();
        VBox.setVgrow(spazio, Priority.ALWAYS);
        barra.getChildren().addAll(spazio, schedaUtente, stato);
        return barra;
    }

    // icona di ogni voce del menu
    private static Icona icona(Sezione sezione) {
        switch (sezione) {
            case PRENOTAZIONI:
                return Icona.CALENDARIO;
            case AULE:
                return Icona.EDIFICIO;
            case DOCENTI:
                return Icona.PERSONA;
            case CONFIGURAZIONE:
                return Icona.INGRANAGGIO;
            default:
                return Icona.PERSONA;
        }
    }

    // ==================================================================
    // DASHBOARD
    // ==================================================================

    private Parent creaDashboard() {
        // testata: titolo e sottotitolo a sinistra, data e ora a destra
        Label titolo = new Label("Dashboard");
        titolo.getStyleClass().add("titolo-pagina");
        Label sottotitolo = new Label("Panoramica del sistema e attività odierne");
        sottotitolo.getStyleClass().add("sottotitolo-pagina");
        Separator divisore = new Separator(Orientation.VERTICAL);
        HBox chipData = new HBox(6, Icona.CALENDARIO.crea(14), lbData, divisore, Icona.OROLOGIO.crea(14), lbOra);
        chipData.setAlignment(Pos.CENTER);
        chipData.getStyleClass().add("chip-data");
        HBox testata = new HBox(new VBox(2, titolo, sottotitolo), spazio(), chipData);
        testata.setAlignment(Pos.TOP_LEFT);

        // quattro schede con i numeri della giornata
        Label notaDocenti = new Label("con prenotazioni oggi");
        notaDocenti.getStyleClass().add("nota-statistica");
        HBox statistiche = new HBox(16,
                schedaStatistica("Prenotazioni di oggi", Icona.CALENDARIO, "icona-rossa", lbPrenotazioniOggi, lbVariazione),
                schedaStatistica("Aule occupate ora", Icona.EDIFICIO, "icona-blu", lbAuleOccupate, lbAuleOccupateNota),
                schedaStatistica("Aule libere", Icona.SPUNTA, "icona-verde", lbAuleLibere, lbAuleLibereNota),
                schedaStatistica("Docenti coinvolti", Icona.PERSONA, "icona-viola", lbDocenti, notaDocenti));

        // orario di oggi e azioni rapide
        HBox testataOrario = new HBox(titoloScheda("Orario e Prenotazioni di Oggi", Icona.CALENDARIO), spazio(), btAggiorna);
        testataOrario.setAlignment(Pos.CENTER_LEFT);
        VBox schedaOrario = scheda();
        schedaOrario.getChildren().addAll(testataOrario, tabellaOggi);
        VBox.setVgrow(tabellaOggi, Priority.ALWAYS);
        HBox.setHgrow(schedaOrario, Priority.ALWAYS);

        VBox schedaAzioni = scheda();
        schedaAzioni.getChildren().addAll(titoloScheda("Azioni Rapide", Icona.FULMINE),
                btNuovaPrenotazione, btCercaDisponibilita, btGestisciAule, btGestisciDocenti);
        schedaAzioni.getStyleClass().add("scheda-azioni");

        HBox rigaCentrale = new HBox(16, schedaOrario, schedaAzioni);

        // utilizzo delle aule e legenda delle tipologie
        HBox testataUtilizzo = new HBox(titoloScheda("Utilizzo Aule (oggi)", Icona.GRAFICO), spazio(), lbPercentualeUtilizzo);
        testataUtilizzo.setAlignment(Pos.CENTER_LEFT);
        pbUtilizzo.setMaxWidth(Double.MAX_VALUE);
        HBox legendaUtilizzo = new HBox(18, lbLegendaOccupate, lbLegendaLibere);
        VBox schedaUtilizzo = scheda();
        schedaUtilizzo.getChildren().addAll(testataUtilizzo, pbUtilizzo, legendaUtilizzo);
        HBox.setHgrow(schedaUtilizzo, Priority.ALWAYS);
        schedaUtilizzo.setMaxWidth(Double.MAX_VALUE);

        HBox chips = new HBox(8);
        for (TipoAttivita tipo : TipoAttivita.values()) {
            chips.getChildren().add(badge(tipo));
        }
        Label notaTipologie = new Label("Ogni categoria ha un colore dedicato nelle tabelle.");
        notaTipologie.getStyleClass().add("nota-statistica");
        VBox schedaTipologie = scheda();
        schedaTipologie.getChildren().addAll(titoloScheda("Tipologie di Attività (Colori distintivi)", Icona.ETICHETTA),
                chips, notaTipologie);
        schedaTipologie.getStyleClass().add("scheda-tipologie");

        HBox rigaBassa = new HBox(16, schedaUtilizzo, schedaTipologie);

        VBox contenuto = new VBox(16, testata, statistiche, rigaCentrale, rigaBassa);
        contenuto.setPadding(new Insets(22, 22, 22, 22));
        ScrollPane scorrevole = new ScrollPane(contenuto);
        scorrevole.setFitToWidth(true);
        scorrevole.getStyleClass().add("scorrimento");
        return scorrevole;
    }

    // scheda con icona, titolo, numero grande e nota
    private static VBox schedaStatistica(String titolo, Icona icona, String colore, Label valore, Label nota) {
        StackPane riquadro = new StackPane(icona.crea(15));
        riquadro.getStyleClass().addAll("riquadro-icona", colore);
        Label lbTitolo = new Label(titolo);
        lbTitolo.getStyleClass().add("titolo-statistica");
        HBox testata = new HBox(10, riquadro, lbTitolo);
        testata.setAlignment(Pos.CENTER_LEFT);
        VBox scheda = new VBox(6, testata, valore, nota);
        scheda.getStyleClass().addAll("scheda", "scheda-statistica");
        HBox.setHgrow(scheda, Priority.ALWAYS);
        scheda.setMaxWidth(Double.MAX_VALUE);
        return scheda;
    }

    // pagina mostrata per una sezione che non è ancora collegata (Main non ha registrato la sua scena)
    private Parent creaPaginaNonDisponibile(Sezione sezione) {
        Label titolo = new Label(sezione.getTitolo());
        titolo.getStyleClass().add("titolo-pagina");
        Label avviso = new Label("Questa sezione non è ancora disponibile.");
        avviso.getStyleClass().add("titolo-scheda");
        Label nota = new Label(sezione.getDescrizione());
        nota.getStyleClass().add("nota");
        nota.setWrapText(true);
        VBox schedaAvviso = scheda();
        schedaAvviso.getChildren().addAll(avviso, nota);
        VBox contenuto = new VBox(16, titolo, schedaAvviso);
        contenuto.setPadding(new Insets(24, 28, 24, 28));
        return contenuto;
    }

    // ==================================================================
    // METODI DI UTILITÀ PER IL LAYOUT
    // ==================================================================

    private static Button voceMenu(String testo, Icona icona) {
        Button voce = new Button(testo, icona.crea(16));
        voce.setGraphicTextGap(10);
        voce.getStyleClass().add("voce-menu");
        voce.setMaxWidth(Double.MAX_VALUE);
        return voce;
    }

    private static Button pulsanteConIcona(String testo, Icona icona) {
        Button pulsante = new Button(testo, icona.crea(14));
        pulsante.setGraphicTextGap(8);
        return pulsante;
    }

    private static HBox titoloScheda(String testo, Icona icona) {
        Label titolo = new Label(testo);
        titolo.getStyleClass().add("titolo-scheda-home");
        HBox riga = new HBox(8, icona.crea(16), titolo);
        riga.setAlignment(Pos.CENTER_LEFT);
        riga.getStyleClass().add("intestazione-scheda");
        return riga;
    }

    // riquadro bianco vuoto: i contenuti si aggiungono con getChildren().addAll(...)
    private static VBox scheda() {
        VBox box = new VBox(12);
        box.getStyleClass().add("scheda");
        return box;
    }

    private static Region spazio() {
        Region spazio = new Region();
        HBox.setHgrow(spazio, Priority.ALWAYS);
        return spazio;
    }

    // badge colorato di una tipologia: classi badge-lezione, badge-esame, badge-seminario, badge-altro
    private static Label badge(TipoAttivita tipo) {
        String nome = tipo.name().toLowerCase(Locale.ITALIAN);
        Label badge = new Label(Character.toUpperCase(nome.charAt(0)) + nome.substring(1));
        badge.getStyleClass().addAll("badge-tipologia", "badge-" + nome);
        badge.setMinWidth(Region.USE_PREF_SIZE);
        return badge;
    }

    // «08:30 – 10:30»
    private static String orario(FasciaOraria fascia) {
        return fascia.getOraInizio() + " – " + fascia.getOraFine();
    }

    // «Bianchi Laura», come nel mock-up
    private static String nomeDocente(Docente docente) {
        return docente.getCognome() + " " + docente.getNome();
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

    /** @return testo con il nome dell'utente connesso (scheda in fondo alla barra laterale) */
    public StringProperty getLbNomeUtenteTextProperty() {
        return lbNomeUtente.textProperty();
    }

    /** @return testo con il ruolo dell'utente connesso */
    public StringProperty getLbRuoloTextProperty() {
        return lbRuolo.textProperty();
    }

    /** @return testo con la data odierna nella testata della dashboard */
    public StringProperty getLbDataTextProperty() {
        return lbData.textProperty();
    }

    /** @return testo con l'ora corrente nella testata della dashboard */
    public StringProperty getLbOraTextProperty() {
        return lbOra.textProperty();
    }

    // ==================================================================
    // DATI DELLA DASHBOARD
    // ==================================================================

    /**
     * @brief Mostra i numeri della giornata, l'orario di oggi e l'utilizzo delle aule.
     * @param riepilogo numeri già calcolati dal Controller
     * @pre riepilogo != null
     */
    public void mostraRiepilogo(RiepilogoGiornata riepilogo) {
        lbPrenotazioniOggi.setText(String.valueOf(riepilogo.getNumeroPrenotazioniOggi()));
        int variazione = riepilogo.getVariazioneRispettoAIeri();
        lbVariazione.setText((variazione > 0 ? "↗ +" : variazione < 0 ? "↘ " : "= ") + variazione + " rispetto a ieri");
        lbVariazione.getStyleClass().removeAll("nota-positiva", "nota-negativa");
        if (variazione != 0) {
            lbVariazione.getStyleClass().add(variazione > 0 ? "nota-positiva" : "nota-negativa");
        }

        lbAuleOccupate.setText(String.valueOf(riepilogo.getAuleOccupateOra()));
        lbAuleOccupateNota.setText("su " + riepilogo.getNumeroAule() + " aule registrate");
        lbAuleLibere.setText(String.valueOf(riepilogo.getAuleLibereOra()));
        lbAuleLibereNota.setText(riepilogo.getPercentualeDisponibilita() + "% di disponibilità attuale");
        lbDocenti.setText(String.valueOf(riepilogo.getDocentiCoinvoltiOggi()));

        tabellaOggi.setItems(FXCollections.observableArrayList(riepilogo.getPrenotazioniDiOggi()));

        lbPercentualeUtilizzo.setText(riepilogo.getPercentualeOccupazione() + "% (" + riepilogo.getAuleOccupateOra()
                + " su " + riepilogo.getNumeroAule() + " aule)");
        pbUtilizzo.setProgress(riepilogo.getPercentualeOccupazione() / 100.0);
        lbLegendaOccupate.setText("■  Aule occupate: " + riepilogo.getAuleOccupateOra());
        lbLegendaLibere.setText("□  Aule libere: " + riepilogo.getAuleLibereOra());
    }

    // ==================================================================
    // AREA CENTRALE
    // ==================================================================

    /** @brief Mostra la dashboard ed evidenzia la sua voce di menu */
    public final void mostraDashboard() {
        areaContenuto.getChildren().setAll(dashboard);
        evidenzia(btDashboard);
    }

    /**
     * @brief Mostra la pagina di una sezione ed evidenzia la sua voce di menu.
     * @param contenuto nodo radice della scena della sezione (es. AccountView.getRoot())
     * @param sezione sezione da evidenziare nel menu
     */
    public void mostraContenuto(Parent contenuto, Sezione sezione) {
        areaContenuto.getChildren().setAll(contenuto);
        evidenzia(vociMenu.get(sezione));
    }

    /**
     * @brief Mostra l'avviso per una sezione non ancora collegata.
     * @param sezione sezione richiesta
     */
    public void mostraSezioneNonDisponibile(Sezione sezione) {
        mostraContenuto(creaPaginaNonDisponibile(sezione), sezione);
    }

    // una sola voce evidenziata alla volta
    private void evidenzia(Button attiva) {
        btDashboard.getStyleClass().remove("voce-menu-attiva");
        for (Button voce : vociMenu.values()) {
            voce.getStyleClass().remove("voce-menu-attiva");
        }
        attiva.getStyleClass().add("voce-menu-attiva");
    }

    // ==================================================================
    // SETTER DEI COMPORTAMENTI
    // ==================================================================

    /** @param e azione della voce «Dashboard Home» */
    public void btDashboardSetOnAction(EventHandler<ActionEvent> e) {
        btDashboard.setOnAction(e);
    }

    /**
     * @param sezione sezione della voce di menu
     * @param e azione della voce
     */
    public void voceMenuSetOnAction(Sezione sezione, EventHandler<ActionEvent> e) {
        vociMenu.get(sezione).setOnAction(e);
    }

    /** @param e azione del clic sulla scheda dell'utente connesso */
    public void schedaUtenteSetOnMouseClicked(EventHandler<MouseEvent> e) {
        schedaUtente.setOnMouseClicked(e);
    }

    /** @param e azione del pulsante «Aggiorna» dell'orario di oggi */
    public void btAggiornaSetOnAction(EventHandler<ActionEvent> e) {
        btAggiorna.setOnAction(e);
    }

    /** @param e azione di «+ Nuova Prenotazione» */
    public void btNuovaPrenotazioneSetOnAction(EventHandler<ActionEvent> e) {
        btNuovaPrenotazione.setOnAction(e);
    }

    /** @param e azione di «Cerca Disponibilità» */
    public void btCercaDisponibilitaSetOnAction(EventHandler<ActionEvent> e) {
        btCercaDisponibilita.setOnAction(e);
    }

    /** @param e azione di «Inserisci / Gestisci Aule» */
    public void btGestisciAuleSetOnAction(EventHandler<ActionEvent> e) {
        btGestisciAule.setOnAction(e);
    }

    /** @param e azione di «Inserisci / Gestisci Docenti» */
    public void btGestisciDocentiSetOnAction(EventHandler<ActionEvent> e) {
        btGestisciDocenti.setOnAction(e);
    }
}
