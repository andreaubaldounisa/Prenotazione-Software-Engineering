package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Configurazione;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Esterno.ArchivioAule;
import it.unisa.diem.softeng.Esterno.ArchivioDocenti;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Filtri.Filtrabile;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import it.unisa.diem.softeng.Validazione.ValidatorePrenotazione;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test di RegistroPrenotazioni
 * @author Andrea Ubaldo Buscetto
 */
public class RegistroPrenotazioniTest 
{
    private ArchivioAule archivioAule;
    private ArchivioDocenti archivioDocenti;
    private ArchivioPrenotazioniFile archivio;
    private RegistroPrenotazioni registro;

    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private LocalDate dataTermine;
    private UUID idSerie;
    private PrenotazioneRicorrente prenotazioneRicorrente;
    private PrenotazioneSingola prenotazioneSingola;
    
    private Clock clock;
    private Configurazione configurazione;
    private ValidatorePrenotazione validatore;
    
    private Path tempDir;
    private File fileTest;
    
    @BeforeEach
    public void setUp() throws ArchivioException, IOException 
    {
        tempDir = Files.createTempDirectory("registro_prenotazioni_");
        fileTest = tempDir.resolve("prenotazioni.bin").toFile();
        fileTest.deleteOnExit();
        
        archivioAule = new ArchivioAule(tempDir.resolve("aule.bin").toFile());
        archivioDocenti = new ArchivioDocenti();
        archivio = new ArchivioPrenotazioniFile(fileTest, archivioAule, archivioDocenti);

        configurazione = new Configurazione();
        ArrayList<LocalDate> festive = new ArrayList<LocalDate>();
        festive.add(LocalDate.of(2026,12,15));
        festive.add(LocalDate.of(2027,3,18));
        
        this.configurazione.impostaPeriodo(LocalDate.of(2010,12,10), LocalDate.of(2030,12,10), festive);
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 8, 8, 30, 0).atZone(zonaRoma).toInstant();        
        clock = Clock.fixed(istanteRoma, zonaRoma);

        validatore = new ValidatorePrenotazione(configurazione, clock);
        registro = new RegistroPrenotazioni(validatore, archivio, clock);
        
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(12,30));
        dataInizio = LocalDate.of(2026,12,10);
        dataTermine = LocalDate.of(2027,3,12);
        idSerie = UUID.randomUUID();
        
        Aula aula2 = new Aula("005", "A", "E", 1,100);
        Docente docente2 = new Docente("Mario", "Rossi", "m.bala@unisa.it");
        
        archivioAule.aggiungiAula(aula);
        archivioAule.aggiungiAula(aula2);
        archivioDocenti.aggiungiDocente(docente);
        archivioDocenti.aggiungiDocente(docente2);
        
        prenotazioneSingola = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        prenotazioneRicorrente = new PrenotazioneRicorrente(aula2, docente2, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio, dataTermine,idSerie);
    }

    /**
     * @brief Verifica del costruttore.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void RegistroPrenotazioni()
    {
        System.out.println("Test del costruttore: dati non validi");

        assertThrows(IllegalArgumentException.class, () -> new RegistroPrenotazioni(null, archivio, clock));
        assertThrows(IllegalArgumentException.class, () -> new RegistroPrenotazioni(validatore, null, clock));
        assertThrows(IllegalArgumentException.class, () -> new RegistroPrenotazioni(validatore, archivio, null));   
    }
    
    /**
     * @brief Verifica di aggiungiPrenotazione() con prenotazione singola.
     * @post Il test ha successo se viene aggiunta la prenotazione singola.
     */
    @Test
    public void testAggiungiPrenotazione1() throws Exception 
    {
        System.out.println("Test di aggiungiPrenotazione: valido");
        
        registro.aggiungiPrenotazione(prenotazioneSingola);

        assertTrue(registro.getElencoPrenotazioniOrdinate().contains(prenotazioneSingola));
        assertTrue(archivio.carica().contains(prenotazioneSingola));
    }
    
    /**
     * @brief Verifica di aggiungiPrenotazione() con prenotazione ricorrente.
     * @post Il test ha successo se viene aggiunta la prenotazione ricorrente.
     */
    @Test
    public void testAggiungiPrenotazione2() throws Exception 
    {
        System.out.println("Test di aggiungiPrenotazione: valido");
        
        registro.aggiungiPrenotazione(prenotazioneRicorrente);
        
        assertTrue(registro.getElencoPrenotazioniOrdinate().contains(prenotazioneRicorrente));
        assertTrue(archivio.carica().contains(prenotazioneRicorrente));
    }

    /**
     * @brief Verifica di modifica().
     * @post Il test ha successo se la prenotazione viene aggiornata correttamente.
     */
    @Test
    public void testModifica() throws Exception 
    {
        System.out.println("Test di modifica: valida");
        
        registro.aggiungiPrenotazione(prenotazioneSingola);
        PrenotazioneSingola pAggiornata = new PrenotazioneSingola(aula, docente, tipoAttivita, "Attività modificata",
                fasciaOraria, dataInizio);

        registro.modifica(pAggiornata, prenotazioneSingola);

        assertFalse(registro.getElencoPrenotazioniOrdinate().contains(prenotazioneSingola));
        assertTrue(registro.getElencoPrenotazioniOrdinate().contains(pAggiornata));
        assertTrue(archivio.carica().contains(pAggiornata));
    }

    /**
     * @brief Verifica di rimuoviPrenotazioneSingola().
     * @post Il test ha successo se la prenotazione singola viene rimossa.
     */
    @Test
    public void testRimuoviPrenotazioneSingola() throws Exception 
    {
        System.out.println("Test di rimuoviPrenotazioneSingola: valida");
        
        registro.aggiungiPrenotazione(prenotazioneSingola);
        
        registro.rimuoviPrenotazioneSingola(prenotazioneSingola);

        assertFalse(registro.getElencoPrenotazioniOrdinate().contains(prenotazioneSingola));
        assertFalse(archivio.carica().contains(prenotazioneSingola));
    }

    /**
     * @brief Verifica di rimuoviPrenotazioneOccorrenza().
     * @post Il test ha successo se l'occorrenza indicata viene rimossa.
     */
    @Test
    public void testRimuoviPrenotazioneOccorrenza() throws Exception 
    {
        System.out.println("Test di rimuoviPrenotazioneOccorrenza: valida");
        
        registro.aggiungiPrenotazione(prenotazioneRicorrente);

        registro.rimuoviPrenotazioneOccorrenza(prenotazioneRicorrente, dataInizio);

        assertFalse(registro.getElencoPrenotazioniOrdinate().isEmpty());
        System.out.println(registro.getElencoPrenotazioniOrdinate());
    }

    /**
     * @brief Verifica di rimuoviOccorrenzeNonPassate().
     * @post Il test ha successo se le occorrenze non passate vengono rimosse.
     */
    @Test
    public void testRimuoviOccorrenzeNonPassate() throws Exception 
    {
        System.out.println("Test di rimuoviOccorrenzeNonPassate: valido");
        
        registro.aggiungiPrenotazione(prenotazioneRicorrente);

        registro.rimuoviOccorrenzeNonPassate(prenotazioneRicorrente);

        assertNotNull(registro.getElencoPrenotazioniOrdinate());
        System.out.println(registro.getElencoPrenotazioniOrdinate());
    }

    /**
     * @brief Verifica di getElencoPrenotazioniOrdinate().
     * @post Il test ha successo se l'elenco contiene le prenotazioni inserite.
     */
    @Test
    public void testGetElencoPrenotazioniOrdinate() throws Exception 
    {
        System.out.println("Test di getElencoPrenotazioniOrdinate: valido");
        
        registro.aggiungiPrenotazione(prenotazioneSingola);
        registro.aggiungiPrenotazione(prenotazioneRicorrente);

        List<Prenotazione> result = registro.getElencoPrenotazioniOrdinate();

        assertEquals(2, result.size());
        assertTrue(result.contains(prenotazioneSingola));
        assertTrue(result.contains(prenotazioneRicorrente));
    }

    /**
     * @brief Verifica di cerca().
     * @post Il test ha successo se la ricerca restituisce i risultati attesi.
     */
    @Test
    public void testCerca() throws Exception 
    {
        System.out.println("Test di cerca");
        
        registro.aggiungiPrenotazione(prenotazioneSingola);
        
        Filtrabile filtro = p -> p.getAula().equals(aula);

        List<Prenotazione> result = registro.cerca(filtro);

        assertEquals(1, result.size());
        assertTrue(result.contains(prenotazioneSingola));
    }

    /**
     * @brief Verifica di haPrenotazioniAttivePerAula().
     * @post Il test ha successo se rileva le prenotazioni attive per l'aula.
     */
    @Test
    public void testHaPrenotazioniAttivePerAula() throws Exception 
    {
        System.out.println("Test di haPrenotazioniAttivePerAula");
        
        assertFalse(registro.haPrenotazioniAttivePerAula(aula));

        registro.aggiungiPrenotazione(prenotazioneSingola);

        assertTrue(registro.haPrenotazioniAttivePerAula(aula));
    }

    /**
     * @brief Verifica di haPrenotazioniAttivePerDocente().
     * @post Il test ha successo se rileva le prenotazioni attive per il docente.
     */
    @Test
    public void testHaPrenotazioniAttivePerDocente() throws Exception 
    {
        System.out.println("Test di haPrenotazioniAttivePerDocente")
                ;
        assertFalse(registro.haPrenotazioniAttivePerDocente(docente));

        registro.aggiungiPrenotazione(prenotazioneSingola);

        assertTrue(registro.haPrenotazioniAttivePerDocente(docente));
    }

    /**
     * @brief Verifica di haPrenotazioniAttivePerDocente().
     * @post Il test ha successo se rileva le prenotazioni attive per il docente.
     */
    @Test
    public void testHaPrenotazioniAttivePerDocente2() throws Exception 
    {
        System.out.println("Test di haPrenotazioniAttivePerDocente");
        
        assertFalse(registro.haPrenotazioniAttivePerDocente(docente));

        registro.aggiungiPrenotazione(prenotazioneSingola);

        assertTrue(registro.haPrenotazioniAttivePerDocente(docente));
    }

    /**
     * @brief Verifica di isCompatibile().
     * @post Il test ha successo se la compatibilità viene valutata correttamente.
     */
    @Test
    public void testIsCompatibile() 
    {
        System.out.println("Test di isCompatibile");
        
        Collection<LocalDate> festivita = new ArrayList<>();
        festivita.add(LocalDate.of(2026, 12, 25));

        boolean result = registro.isCompatibile(LocalDate.of(2026, 12, 10),LocalDate.of(2026, 12, 20),festivita);

        assertTrue(result);
    }

    /**
     * @brief Verifica di rimuoviPrenotazioniPerAula().
     * @post Il test ha successo se le prenotazioni dell'aula vengono rimosse.
     */
    @Test
    public void testRimuoviPrenotazioniPerAula() throws Exception 
    {
        System.out.println("Test di rimuoviPrenotazioniPerAula");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2056, 12, 8, 8, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock1 = Clock.fixed(istanteRoma, zonaRoma);

        RegistroPrenotazioni registro1 = new RegistroPrenotazioni(validatore, archivio, clock1);

        registro1.aggiungiPrenotazione(prenotazioneSingola);

        registro1.rimuoviPrenotazioniPerAula(aula);

        assertFalse(registro1.haPrenotazioniAttivePerAula(aula));
    }

    /**
     * @brief Verifica di rimuoviPrenotazioniPerDocente().
     * @post Il test ha successo se le prenotazioni del docente vengono rimosse.
     */
    @Test
    public void testRimuoviPrenotazioniPerDocente() throws Exception 
    {
        System.out.println("Test di rimuoviPrenotazioniPerDocente");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2056, 12, 8, 8, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock1 = Clock.fixed(istanteRoma, zonaRoma);

        RegistroPrenotazioni registro1 = new RegistroPrenotazioni(validatore, archivio, clock1);
        
        registro1.aggiungiPrenotazione(prenotazioneSingola);

        registro1.rimuoviPrenotazioniPerDocente(docente);

        assertFalse(registro1.haPrenotazioniAttivePerDocente(docente));
    }
}