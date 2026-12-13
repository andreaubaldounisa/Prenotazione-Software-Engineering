package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Controller.PrenotazioneController;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.NotificaException;
import it.unisa.diem.softeng.Esterno.ArchivioAule;
import it.unisa.diem.softeng.Esterno.ArchivioDocenti;
import it.unisa.diem.softeng.Notifica.ConfigurazioneMail;
import it.unisa.diem.softeng.Notifica.NotificaEmail;
import it.unisa.diem.softeng.Notifica.Notificatore;
import it.unisa.diem.softeng.Notifica.NotificatoreAsincrono;
import it.unisa.diem.softeng.Notifica.NotificatoreDisabilitato;
import it.unisa.diem.softeng.Notifica.ScriviConfigurazioneMail;
import it.unisa.diem.softeng.Persistenza.ArchivioPrenotazioniFile;
import it.unisa.diem.softeng.Persistenza.RegistroPrenotazioni;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.PrenotazioneView.PrenotazioneView;
import it.unisa.diem.softeng.Validazione.ValidatorePrenotazione;
import java.io.File;
import java.io.IOException;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * @brief Punto di avvio di UniSpace: carica l'archivio, crea i gestori e passa da una scena all'altra.
 *
 * È l'unica classe che conosce tutte le parti dell'applicazione (composition root): crea gli archivi
 * e i gestori, poi crea le View con i loro Controller quando servono. I Controller non conoscono Main:
 * - l'accesso e la disconnessione si gestiscono osservando accountCorrenteProperty() di GestoreAccount
 *   (UC-01, UC-28): se diventa null si mostra l'accesso, altrimenti la Home;
 * - le altre transizioni passano per azioni (Runnable, Supplier) che Main fornisce ai costruttori.
 *
 * All'avvio (NFC-14, NFC-18, NFC-19):
 * - archivio completo: si mostra l'accesso (UI-7);
 * - nessun file: si crea l'archivio vuoto e si mostra la registrazione del primo account (UI-8);
 * - archivio incompleto o file non conforme: si mostra il file coinvolto e si termina senza
 *   modificare nulla e senza aprire la schermata di accesso.
 */
public class Main extends Application {

    // ==================================================================
    // COSTANTI
    // ==================================================================

    // file dell'archivio nella cartella UniSpace (DF-17, NFC-14)
    private static final String FILE_ACCOUNT = "account.txt";
    private static final String FILE_CONFIGURAZIONE = "configurazione.txt";
    private static final String FILE_CONFIGURAZIONE_MAIL = "mailSettings.bin";
    private static final String FILE_ARCHIVIO_AULE = "aule.bin";
    private static final String FILE_ARCHIVIO_DOCENTI = "docenti.bin";
    private static final String FILE_ARCHIVIO_PRENOTAZIONI = "prenotazioni.bin";
    
    private static File fileArchivioDocenti;
    private static File fileArchivioAule; 
    private static File fileArchivioPrenotazioni;
    private static File fileConfigurazione;
    private static File fileConfigurazioneMail;

    // finestra
    private static final String TITOLO = "UniSpace";
    private static final double LARGHEZZA = 1180;
    private static final double ALTEZZA = 760;
    private static final double LARGHEZZA_MINIMA = 960;
    private static final double ALTEZZA_MINIMA = 640;

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private Stage finestra;
    private Scene scena;

    // gestori condivisi da tutte le scene
    private GestoreAccount gestoreAccount;
    private ArchivioConfigurazioneFile archivioConfigurazione;
    private GestoreConfigurazione gestoreConfigurazione;
    
    // dipendenze della sezione Prenotazioni
    private RegistroPrenotazioni registroPrenotazioni;
    private ArchivioAule archivioAule;
    private ArchivioDocenti archivioDocenti;
    private ConfigurazioneMail configurazioneMail;
    private Notificatore notificatoreEmail;
    private Notificatore notificatoreAsincrono;
    private ValidatorePrenotazione validatorePrenotazione;
    private ArchivioPrenotazioniFile archivioPrenotazioni;
    private Configurazione configurazione;
    
    // controller della Home, presente solo mentre un utente è connesso
    private HomeController home;

    // ==================================================================
    // AVVIO
    // ==================================================================

    /** @param args argomenti della riga di comando (non usati) */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * @brief Carica l'archivio e mostra la prima scena (accesso o registrazione del primo account).
     * @param stage finestra principale fornita da JavaFX
     */
    @Override
    public void start(Stage stage) throws IOException {
        finestra = stage;
        try {
            caricaArchivio();
        } catch (ArchivioException e) {
            // NFC-19: si indica il file coinvolto e si termina senza aprire l'accesso
            Dialoghi.mostraErrore(e.getMessage());
            Platform.exit();
            return;
        }

        scena = new Scene(new StackPane(), LARGHEZZA, ALTEZZA);
        finestra.setScene(scena);
        finestra.setMinWidth(LARGHEZZA_MINIMA);
        finestra.setMinHeight(ALTEZZA_MINIMA);
        Image icona = null; //Stile.icona();
        if (icona != null) {
            finestra.getIcons().add(icona);
        }

        // UC-01 e UC-28: il cambio di scena segue l'account connesso
        gestoreAccount.accountCorrenteProperty().addListener((osservato, prima, dopo) -> {
            if (dopo == null) {
                mostraAccesso();
            } else {
                mostraHome();
            }
        });

        if (gestoreAccount.isPrimoAvvio()) {
            mostraRegistrazionePrimoAvvio();
        } else {
            mostraAccesso();
        }
        
        finestra.setMaximized(true); //A schermo pieno
        finestra.show();
    }

    // ==================================================================
    // ARCHIVIO
    // ==================================================================

    // crea gli archivi e i gestori; al primo avvio salva l'archivio vuoto (NFC-18)
    private void caricaArchivio() throws ArchivioException, IOException 
    {
        CartellaArchivio cartella = CartellaArchivio.predefinita();
        File fileAccount = cartella.file(FILE_ACCOUNT);
        fileConfigurazione = cartella.file(FILE_CONFIGURAZIONE);
        
        fileConfigurazioneMail = cartella.file(FILE_CONFIGURAZIONE_MAIL);
        fileArchivioAule = cartella.file(FILE_ARCHIVIO_AULE);
        fileArchivioDocenti = cartella.file(FILE_ARCHIVIO_DOCENTI);
        fileArchivioPrenotazioni = cartella.file(FILE_ARCHIVIO_PRENOTAZIONI);
        
        ArchivioAccountFile archivioAccount = new ArchivioAccountFile(fileAccount);
        archivioConfigurazione = new ArchivioConfigurazioneFile(fileConfigurazione);

        boolean primoAvvio = cartella.preparaAvvio(Arrays.asList(fileAccount, fileConfigurazione));
        if (primoAvvio) {
            // si creano subito tutti i file: un avvio successivo troverà l'archivio completo (NFC-19)
            archivioAccount.salva(new ArrayList<Account>());
            archivioConfigurazione.salva(new Configurazione());
        }
  
        gestoreAccount = new GestoreAccount(archivioAccount.carica(), archivioAccount);
        
        this.configurazione = archivioConfigurazione.carica();
        this.archivioAule = new ArchivioAule(fileArchivioAule);
        this.archivioAule.caricaDaFile();
        this.archivioDocenti = new ArchivioDocenti(fileArchivioDocenti, configurazione);
        this.archivioDocenti.caricaDaFile();
        this.archivioPrenotazioni = new ArchivioPrenotazioniFile(fileArchivioPrenotazioni, archivioAule, archivioDocenti);
        this.archivioPrenotazioni.carica();

        try
        {
            this.configurazioneMail = new ConfigurazioneMail(fileConfigurazioneMail);
            this.notificatoreEmail = new NotificaEmail(configurazioneMail);
        }
        catch (IOException | NotificaException ex)
        {
            this.notificatoreEmail = new NotificatoreDisabilitato(); //Notificatore vuoto: permette il proseguio del sistema
            Dialoghi.mostraInfo("Servizio email non disponibile a causa di problemi con la configurazione del mail server.");
        }
        this.notificatoreAsincrono = new NotificatoreAsincrono(notificatoreEmail);
        
        this.validatorePrenotazione = new ValidatorePrenotazione(configurazione, Clock.systemDefaultZone());
        this.registroPrenotazioni = new RegistroPrenotazioni(validatorePrenotazione, archivioPrenotazioni, Clock.systemDefaultZone());
        
        this.archivioAule.collega(registroPrenotazioni);

        // IF-4.1 b / UC-24 4b: il controllo sul periodo lo fa RegistroPrenotazioni, che implementa
        // ControlloCompatibilitaPeriodo; per questo il gestore si crea dopo il registro
        this.gestoreConfigurazione = new GestoreConfigurazione(configurazione, archivioConfigurazione, registroPrenotazioni);
    }

    // ==================================================================
    // SCENE A TUTTA FINESTRA
    // ==================================================================

    // UI-7: schermata di accesso
    private void mostraAccesso() {
        if (home != null) {
            home.ferma();
            home = null;
        }
        LoginView vista = new LoginView();
        new LoginController(vista, gestoreAccount);
        mostra(vista.getRoot(), "Accesso");
        Platform.runLater(() -> vista.attivaNomeUtente());
    }

    // UI-8 al primo avvio (NFC-18): dopo la registrazione si accede con le nuove credenziali (UC-02, poi UC-01)
    private void mostraRegistrazionePrimoAvvio() {
        RegistrazioneView vista = new RegistrazioneView();
        new RegistrazioneController(vista, gestoreAccount, () -> mostraAccesso());
        mostra(vista.getRoot(), "Registrazione");
    }

    // 01_home: cornice con barra laterale, aperta dopo un accesso riuscito (UC-01 passo 4)
    private void mostraHome() {
        HomeView vista = new HomeView();
        // la dashboard legge le prenotazioni dal registro e il numero di aule dall'archivio aule
        FonteDashboard fonte = new FonteDashboard() {
            @Override
            public Collection<? extends Prenotazione> getPrenotazioni() {
                return registroPrenotazioni.getElencoPrenotazioniOrdinate();
            }

            @Override
            public int getNumeroAule() {
                return archivioAule.getTutteLeAule().size();
            }
        };
        home = new HomeController(vista, gestoreAccount, fonte, Clock.systemDefaultZone());
        registraSezioni(home);
        mostra(vista.getRoot(), null);
    }

    private void mostra(Parent radice, String sottotitolo) {
        scena.setRoot(radice);
        finestra.setTitle(sottotitolo == null ? TITOLO : TITOLO + " – " + sottotitolo);
    }

    // ==================================================================
    // SEZIONI DELLA HOME
    // ==================================================================

    // Ogni sezione si registra con il metodo che costruisce View e Controller:
    // la Home lo chiama solo quando l'utente apre la sezione (Supplier<Parent>).
    // Una sezione non registrata mostra nella Home un avviso.
    private void registraSezioni(HomeController controllerHome) {
        controllerHome.registraSezione(Sezione.ACCOUNT, () -> creaSezioneAccount());
        controllerHome.registraSezione(Sezione.CONFIGURAZIONE, () -> creaSezioneConfigurazione());
        controllerHome.registraSezione(Sezione.PRENOTAZIONI, () -> creaSezionePrenotazioni());
        controllerHome.registraSezione(Sezione.AULE, () -> creaSezioneAule());

        // DOCENTI: da registrare quando DocenteView non avrà più una barra laterale propria
        // (nella Home comparirebbe doppia). Il metodo creaSezioneDocenti() è già pronto.
        // controllerHome.registraSezione(Sezione.DOCENTI, () -> creaSezioneDocenti());
    }

    // UI-9; UC-25 .. UC-28
    private Parent creaSezioneAccount() {
        AccountView vista = new AccountView();
        new AccountController(vista, gestoreAccount, () -> apriRegistrazioneAmministratore());
        return vista.getRoot();
    }

    // UI-6; UC-24, UC-30
    private Parent creaSezioneConfigurazione() {
        ConfigurazioneView vista = new ConfigurazioneView();
        new ConfigurazioneController(vista, gestoreConfigurazione, fileConfigurazioneMail);
        return vista.getRoot();
    }
    
    // IF-3.4 .. IF-3.9; NFC-25, NFC-26; UI-10
    private Parent creaSezionePrenotazioni() {
        PrenotazioneView vista = new PrenotazioneView();
        new PrenotazioneController(vista, registroPrenotazioni, archivioAule, archivioDocenti, notificatoreAsincrono);
        return vista.getRoot();
    }

    private Parent creaSezioneAule() {
        AulaView vista = new AulaView();
        new AulaController(vista, archivioAule);
        return vista.getRoot();
    }

    private Parent creaSezioneDocenti() {
        // DocenteView è già un nodo (estende BorderPane); Dialoghi ha solo metodi statici, quindi null
        DocenteView vista = new DocenteView();
        new DocenteController(vista, archivioDocenti, archivioPrenotazioni, registroPrenotazioni, null);
        return vista;
    }
    
    // UC-02 chiesto dall'amministratore: la registrazione si apre dentro la Home e, al termine,
    // si torna a «Il mio account», che mostra il nuovo account nell'elenco
    private void apriRegistrazioneAmministratore() {
        RegistrazioneView vista = new RegistrazioneView();
        new RegistrazioneController(vista, gestoreAccount, () -> home.mostraSezione(Sezione.ACCOUNT));
        home.mostraPagina(vista.getRoot(), Sezione.ACCOUNT);
    }
}
