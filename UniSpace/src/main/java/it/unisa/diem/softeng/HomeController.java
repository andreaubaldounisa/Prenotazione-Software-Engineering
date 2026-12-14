package it.unisa.diem.softeng;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.scene.Parent;
import javafx.util.Duration;

/**
 * @brief Gestisce la Home, coordinando HomeView, GestoreAccount,
 * FonteDashboard e la navigazione tra le sezioni dell'applicazione.
 *
 * La navigazione avviene mediante factory (Supplier) registrate da Main,
 * che consentono di creare le sezioni senza introdurre dipendenze
 * dirette dai rispettivi controller e viste.
 *
 * Questa soluzione rispetta i principi Open/Closed (OCP) e
 * Dependency Inversion (DIP), favorendo l'estensibilità e riducendo
 * l'accoppiamento tra i componenti.
 *
 * La dashboard viene aggiornata all'apertura, su richiesta dell'utente
 * e automaticamente ogni 30 secondi.
 * L'aggiornamento periodico viene interrotto tramite ferma()
 * quando si abbandona la Home.
 */
public class HomeController {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // messaggio per ogni errore imprevisto: senza dettagli tecnici (NFC-6)
    private static final String MESSAGGIO_GENERICO = "Impossibile aprire la sezione. Riprova.";

    // testata della dashboard: «Oggi: 13 dicembre 2026» e «09:24» (NFC-5: interfaccia in italiano)
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ITALIAN);
    private static final DateTimeFormatter ORA = DateTimeFormatter.ofPattern("HH:mm");

    // intervallo dell'aggiornamento automatico della dashboard
    private static final Duration INTERVALLO_AGGIORNAMENTO = Duration.seconds(30);

    private final HomeView view;
    private final GestoreAccount model;
    private final FonteDashboard fonte;
    private final Clock orologio;
    // scena da mostrare per ogni sezione, fornita da Main
    private final Map<Sezione, Supplier<Parent>> fabbriche = new EnumMap<>(Sezione.class);
    private final Timeline aggiornamentoAutomatico;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param view scena da collegare
     * @param model gestore degli account (per i dati dell'utente connesso)
     * @param fonte dati della dashboard (prenotazioni e numero di aule)
     * @param orologio orologio da cui leggere data e ora
     * @pre nessun parametro null
     * @post la dashboard è mostrata con i dati aggiornati e l'aggiornamento automatico è attivo
     */
    public HomeController(HomeView view, GestoreAccount model, FonteDashboard fonte, Clock orologio) {
        this.view = view;
        this.model = model;
        this.fonte = fonte;
        this.orologio = orologio;
        this.aggiornamentoAutomatico = new Timeline(new KeyFrame(INTERVALLO_AGGIORNAMENTO, e -> aggiornaDashboard()));
        bindings();
        setBehaviours();
        aggiornamentoAutomatico.setCycleCount(Animation.INDEFINITE);
        aggiornamentoAutomatico.play();
    }

    // ==================================================================
    // BINDINGS: MOSTRA I DATI
    // ==================================================================

    private void bindings() {
        view.getLbNomeUtenteTextProperty().bind(Bindings.createStringBinding(() -> {
            Account account = model.getAccountCorrente();
            return account == null ? "" : account.getNomeUtente();
        }, model.accountCorrenteProperty()));
        view.getLbRuoloTextProperty().bind(Bindings.createStringBinding(() -> {
            Account account = model.getAccountCorrente();
            return account == null ? "" : account.getRuolo().toString();
        }, model.accountCorrenteProperty()));
        aggiornaDashboard();
    }

    // ==================================================================
    // SET BEHAVIOURS: AZIONI
    // ==================================================================

    private void setBehaviours() {
        view.btDashboardSetOnAction(e -> mostraDashboard());
        for (Sezione sezione : Sezione.values()) {
            view.voceMenuSetOnAction(sezione, e -> mostraSezione(sezione));
        }
        // la scheda dell'utente porta a «Il mio account»
        view.schedaUtenteSetOnMouseClicked(e -> mostraSezione(Sezione.ACCOUNT));

        // dashboard: aggiornamento manuale e azioni rapide
        view.btAggiornaSetOnAction(e -> aggiornaDashboard());
        view.btNuovaPrenotazioneSetOnAction(e -> mostraSezione(Sezione.PRENOTAZIONI));
        view.btCercaDisponibilitaSetOnAction(e -> mostraSezione(Sezione.PRENOTAZIONI));
        view.btGestisciAuleSetOnAction(e -> mostraSezione(Sezione.AULE));
        view.btGestisciDocentiSetOnAction(e -> mostraSezione(Sezione.DOCENTI));
    }

    // ==================================================================
    // DASHBOARD
    // ==================================================================

    // rilegge i dati e ricalcola i numeri della giornata per l'istante attuale
    private void aggiornaDashboard() {
        LocalDateTime adesso = LocalDateTime.now(orologio);
        view.getLbDataTextProperty().set("Oggi: " + DATA.format(adesso));
        view.getLbOraTextProperty().set(ORA.format(adesso));
        try {
            view.mostraRiepilogo(new RiepilogoGiornata(fonte.getPrenotazioni(), fonte.getNumeroAule(), adesso));
        } catch (RuntimeException e) {
            // la dashboard è solo informativa: se i dati non sono leggibili restano gli ultimi mostrati,
            // senza un messaggio ogni 30 secondi
        }
    }

    /** @brief Ferma l'aggiornamento automatico; da chiamare quando la Home non è più mostrata */
    public void ferma() {
        aggiornamentoAutomatico.stop();
    }

    // ==================================================================
    // NAVIGAZIONE
    // ==================================================================

    /**
     * @brief Registra la scena di una sezione; sostituisce un'eventuale registrazione precedente.
     * @param sezione sezione del menu
     * @param fabbrica crea la scena e il suo Controller e ne restituisce il nodo radice
     * @pre sezione != null && fabbrica != null
     * @throws IllegalArgumentException se una precondizione è violata
     */
    public void registraSezione(Sezione sezione, Supplier<Parent> fabbrica) {
        if (sezione == null || fabbrica == null) {
            throw new IllegalArgumentException("Sezione e fabbrica sono obbligatorie");
        }
        fabbriche.put(sezione, fabbrica);
    }

    /** @brief Mostra la dashboard con i dati aggiornati */
    public void mostraDashboard() {
        aggiornaDashboard();
        view.mostraDashboard();
    }

    /**
     * @brief Crea e mostra la scena della sezione; se non è registrata mostra un avviso.
     * @param sezione sezione da aprire
     * @pre sezione != null
     */
    public void mostraSezione(Sezione sezione) {
        Supplier<Parent> fabbrica = fabbriche.get(sezione);
        if (fabbrica == null) {
            view.mostraSezioneNonDisponibile(sezione);
            return;
        }
        try {
            view.mostraContenuto(fabbrica.get(), sezione);
        } catch (RuntimeException e) {
            // un errore nella creazione di una sezione non chiude l'applicazione (NFC-6)
            Dialoghi.mostraErrore(MESSAGGIO_GENERICO);
        }
    }

    /**
     * @brief Mostra una scena già creata dentro la Home (es. la registrazione chiesta dall'amministratore).
     * @param pagina nodo radice da mostrare
     * @param sezione sezione da evidenziare nel menu
     * @pre pagina != null && sezione != null
     */
    public void mostraPagina(Parent pagina, Sezione sezione) {
        view.mostraContenuto(pagina, sezione);
    }
}
