package it.unisa.diem.softeng.Prenotazione;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe PrenotazioneRicorrente
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneRicorrenteTest 
{
    private PrenotazioneRicorrente prenotazione;
    private PrenotazioneRicorrente prenotazioneConID;
    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private LocalDate dataTermine;
    private UUID idSerie;
    
    /**
     * @brief Fixture da eseguire prima di ogni test: crea una nuova istanza della PrenotazioneRicorrente
     * E' inizializzata con valori validi. L'id serie è generato pseudo-randomicamente.
     */
    @BeforeEach
    public void setUp() 
    {
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(12,30));
        dataInizio = LocalDate.of(2026,12,10);
        dataTermine = LocalDate.of(2027,3,12);
        idSerie = UUID.randomUUID();
        prenotazione = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio, dataTermine);
        prenotazioneConID = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio, dataTermine,idSerie);
    }
   
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (aula null)
     */
    @Test
    public void TestPrenotazioneRicorrente1()
    {
        System.out.println("Test di PrenotazioneRicorrente: aula nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(null,docente,tipoAttivita,denominazioneAttivita,fasciaOraria,dataInizio,dataTermine));
    }

    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (docente null)
     */
    @Test
    public void TestPrenotazioneRicorrente2()
    {
        System.out.println("Test di PrenotazioneRicorrente: docente nullo");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,null,tipoAttivita,denominazioneAttivita,fasciaOraria,dataInizio,dataTermine));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (tipoAttività null)
     */
    @Test
    public void TestPrenotazioneRicorrente3()
    {
        System.out.println("Test di PrenotazioneRicorrente: tipoAttività nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,null,denominazioneAttivita,fasciaOraria,dataInizio, dataTermine));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (denominazioneAttivita vuota)
     */
    @Test
    public void TestPrenotazioneRicorrente4()
    {
        System.out.println("Test di PrenotazioneRicorrente: denominazioneAttivita vuota");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,tipoAttivita, "     ",fasciaOraria,dataInizio, dataTermine));
    }
   
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (fasciaOraria null)
     */
    @Test
    public void TestPrenotazioneRicorrente5()
    {
        System.out.println("Test di PrenotazioneRicorrente: fasciaOraria nulla");
        
        assertThrows(IllegalArgumentException.class, () ->  new PrenotazioneRicorrente(aula,docente,tipoAttivita, denominazioneAttivita, null,dataInizio, dataTermine));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (dataInizio null)
     */
    @Test
    public void TestPrenotazioneRicorrente6()
    {
        System.out.println("Test di PrenotazioneRicorrente: dataInizio nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,tipoAttivita, denominazioneAttivita, fasciaOraria,null,dataTermine));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (dataTermine null)
     */
    @Test
    public void TestPrenotazioneRicorrente7()
    {
        System.out.println("Test di PrenotazioneRicorrente: dataTermine nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,tipoAttivita, denominazioneAttivita, fasciaOraria,dataInizio,null));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (dataTermine < dataInizio)
     */
    @Test
    public void TestPrenotazioneRicorrente8()
    {
        System.out.println("Test di PrenotazioneRicorrente: dataTermine < dataInizio");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,tipoAttivita, denominazioneAttivita, fasciaOraria,dataInizio,LocalDate.of(2000,10,12)));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (id nullo)
     */
    @Test
    public void TestPrenotazioneRicorrente9()
    {
        System.out.println("Test di PrenotazioneRicorrente: id nullo");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneRicorrente(aula,docente,tipoAttivita, denominazioneAttivita, fasciaOraria,dataInizio,dataTermine,null));
    }
    
    /**
     * @brief Verifica di getDataTermine
     * @post Il test ha successo se viene restituita la data corretta.
     */
    @Test
    public void testGetDataTermine() 
    {
        System.out.println("Test di getDataTermine");

        LocalDate result = prenotazione.getDataTermine();
        assertEquals(dataTermine, result);
    }

    /**
     * @brief Verifica di getDataEscluse
     * @post Il test ha successo se viene restituita una collezione vuota.
     */
    @Test
    public void testGetDateEscluse1() 
    {
        System.out.println("Test di getDateEscluse");

        Set<LocalDate> expResult = new HashSet<>();
        Set<LocalDate> result = prenotazione.getDateEscluse();
        assertEquals(expResult, result);
    }
    
    /**
     * @brief Verifica di getDataEscluse e addDataEsclusa
     * @post Il test ha successo se viene restituita una collezione con le date escluse.
     */
    @Test
    public void testGetDateEscluse2() 
    {
        System.out.println("Test di getDateEscluse");

        Set<LocalDate> expResult = new HashSet<>();
        expResult.add(LocalDate.of(2000,10,12));
        expResult.add(LocalDate.of(2026,12,24));
        expResult.add(LocalDate.of(2026,2,11));
        
        prenotazione.addDataEsclusa(LocalDate.of(2000,10,12)); //Rimuovi una data fuori dalla prenotazione
        prenotazione.addDataEsclusa(LocalDate.of(2026,12,24));
        prenotazione.addDataEsclusa(LocalDate.of(2026,2,11));
        
        Set<LocalDate> result = prenotazione.getDateEscluse();
        assertEquals(expResult, result);
    }

    /**
     * @brief Verifica di getIdSerie.
     * @post Il test ha successo se viene restituito l'idSerie atteso
     */
    @Test
    public void testGetIdSerie() 
    {
        System.out.println("Test di getIdSerie");

        UUID result = prenotazioneConID.getIdSerie();
        assertEquals(idSerie, result);
    }

    /**
     * @brief Verifica di addDataEsclusa
     * @post Il test ha successo se viene sollevata un'eccezione
     */
    @Test
    public void testAddDataEsclusa() 
    {
        System.out.println("Test di addDataEsclusa: data null");

        assertThrows(IllegalArgumentException.class, () -> prenotazione.addDataEsclusa(null));
    }

    /**
     * @brief Verifica di getDateOccorrenze
     * @post Il test ha successo se vengono restituite tutte le date che vanno da dataInizio a dataFine con incremento di 7 giorni
     */
    @Test
    public void testGetDateOccorrenze() 
    {
        System.out.println("Test di getDateOccorrenze");
        SortedSet<LocalDate> expResult = new TreeSet<>();
        for(int i = 0; !dataInizio.plusWeeks(i).isAfter(dataTermine); i++) 
        {
            expResult.add(dataInizio.plusWeeks(i));
        }
                
        SortedSet<LocalDate> result = prenotazione.getDateOccorrenze();
        System.out.println(result);
        assertEquals(expResult, result);
    }
 
    /**
     * @brief Verifica di isRicorrente
     * @post Il test ha successo se viene restituito true
    */
    @Test
    public void testIsRicorrente() 
    {
        System.out.println("Test di isRicorrente");

        boolean result = prenotazione.isRicorrente();
        assertTrue(result);
    }
    
    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come passata
     */
    @Test
    public void testGetStato_Clock1()
    {
        System.out.println("Test di getStato: passata");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2027, 3, 12, 12, 31, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
   
    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come futura
     */
    @Test
    public void testGetStato_Clock2() 
    {
        System.out.println("Test di getStato: futura");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 8, 29, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.FUTURA, result);
    }
  
    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come in corso
     */
    @Test
    public void testGetStato_Clock3() 
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 15, 8, 40, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.IN_CORSO, result);
    }
    
    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come futura
     */
    @Test
    public void testGetStato_Clock4() 
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 8, 29, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.FUTURA, result);
    }

    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come in corso
     */
    @Test
    public void testGetStato_Clock5() 
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2027, 3, 11, 12, 29, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.IN_CORSO, result);
    }
   
    /**
     * @brief Verifica di getStato(Clock clock)
     * @post Il test ha successo se la prenotazione viene identificata come passata
     */
    @Test
    public void testGetStato_Clock6() 
    {
        System.out.println("Test di getStato: passata");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2027, 3, 11, 12, 31, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
    

    /**
     * @brief Verifica di getStato(LocalDate data, Clock ck)
     * @post Il test ha successo se viene sollevata un'eccezione
     */
    @Test
    public void testGetStato_LocalDate_Clock1() 
    {
        System.out.println("Test di getStato: occorrenza non esistente");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 9, 10, 40, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        assertThrows(IllegalArgumentException.class, () -> this.prenotazione.getStato(LocalDate.of(2026,12,23), clock));
    }
   
    /**
     * @brief Verifica di getStato(LocalDate data, Clock ck)
     * @post Il test ha successo se l'occorrenza viene identificata come futura
     */
    @Test
    public void testGetStato_LocalDate_Clock2() 
    {
        System.out.println("Test di getStato: futura");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 17, 8, 29, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        LocalDate data = LocalDate.of(2026,12,17);
        
        StatoPrenotazione result = this.prenotazione.getStato(data, clock);
        
        assertEquals(StatoPrenotazione.FUTURA, result);
    }
    
    /**
     * @brief Verifica di getStato(LocalDate data, Clock ck)
     * @post Il test ha successo se l'occorrenza viene identificata come passata
     */
    @Test
    public void testGetStato_LocalDate_Clock3() 
    {
        System.out.println("Test di getStato: passata");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 12, 31, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        LocalDate data = LocalDate.of(2026,12,10);
        
        StatoPrenotazione result = this.prenotazione.getStato(data, clock);
        
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
   
    /**
     * @brief Verifica di getStato(LocalDate data, Clock ck)
     * @post Il test ha successo se l'occorrenza viene identificata come in corso
     */
    @Test
    public void testGetStato_LocalDate_Clock4() 
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 10, 20, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);
        
        LocalDate data = LocalDate.of(2026,12,10);
        
        StatoPrenotazione result = this.prenotazione.getStato(data, clock);
        
        assertEquals(StatoPrenotazione.IN_CORSO, result);
    }
    
    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone1()
    {
        System.out.println("Test di siSovrappone: singola con data e orario sovrapposti");

        PrenotazioneSingola altraPrenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, "Altra attività",new FasciaOraria(LocalTime.of(10, 0), LocalTime.of(11, 0)),LocalDate.of(2026, 12, 17));

        assertTrue(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione.
     */
    @Test
    public void testSiSovrappone2()
    {
        System.out.println("Test di siSovrappone: singola con data differente");

        PrenotazioneSingola altraPrenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, "Altra attività", fasciaOraria,LocalDate.of(2026, 12, 18));

        assertFalse(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone3()
    {
        System.out.println("Test di  siSovrappone: singola con stessa data ma orari adiacenti");

        PrenotazioneSingola altraPrenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, "Altra attività", new FasciaOraria(LocalTime.of(12, 30), LocalTime.of(14, 0)),LocalDate.of(2026, 12, 17));

        assertFalse(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone4()
    {
        System.out.println("Test di siSovrappone: due ricorrenti con date e orari comuni");

        PrenotazioneRicorrente altraPrenotazione = new PrenotazioneRicorrente( aula, docente, tipoAttivita, "Altra attività",new FasciaOraria(LocalTime.of(10, 0), LocalTime.of(11, 0)), LocalDate.of(2026, 12, 17),LocalDate.of(2027, 3, 18));

        assertTrue(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone5()
    {
        System.out.println("Test di siSovrappone: due ricorrenti senza date comuni");

        PrenotazioneRicorrente altraPrenotazione = new PrenotazioneRicorrente(aula, docente, tipoAttivita, "Altra attività", fasciaOraria, LocalDate.of(2026, 12, 11), LocalDate.of(2027, 3, 12));

        assertFalse(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone6()
    {
        System.out.println("siSovrappone: date comuni, orari non sovrapposti");

        PrenotazioneRicorrente altraPrenotazione = new PrenotazioneRicorrente(aula, docente, tipoAttivita, "Altra attività", new FasciaOraria(LocalTime.of(12, 30), LocalTime.of(14, 0)), LocalDate.of(2026, 12, 17),LocalDate.of(2027, 3, 18));

        assertFalse(prenotazione.siSovrappone(altraPrenotazione));
    }

    /**
     * @brief Verifica di siSovrappone
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone7()
    {
        System.out.println("Test di siSovrappone: data comune esclusa e stessa fascia oraria");

        LocalDate dataEsclusa = LocalDate.of(2026, 12, 17);
        prenotazione.addDataEsclusa(dataEsclusa);

        PrenotazioneSingola altraPrenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, "Altra attività", fasciaOraria, dataEsclusa);

        assertFalse(prenotazione.siSovrappone(altraPrenotazione));
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se non viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone8() 
    {
        System.out.println("Test di siSovrappone: docenti e aula diversi");
        
        PrenotazioneRicorrente pr = new PrenotazioneRicorrente(new Aula("Codice","Nome","Edificio",1,120),new Docente("Federico","Cavallini","f.cavallini@unisa.it"),tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(9,00), LocalTime.of(10,00)),dataInizio, dataTermine);
        boolean result = prenotazione.siSovrappone(pr);
        assertFalse(result);
    }

}
