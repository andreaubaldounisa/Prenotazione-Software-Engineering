package it.unisa.diem.softeng.Prenotazione;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.SortedSet;
import java.util.TreeSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe PrenotazioneSingola
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneSingolaTest 
{
    private PrenotazioneSingola prenotazione;
    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    
    /**
     * @brief Fixture da eseguire prima di ogni test: crea una nuova istanza della PrenotazioneSingola
     * E' inizializzata con valori validi:
     */
    @BeforeEach
    public void setUp() 
    {
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(10,30));
        dataInizio = LocalDate.of(2026,12,10);
        this.prenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita,fasciaOraria,dataInizio);
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (aula null)
     */
    @Test
    public void TestPrenotazioneSingola1()
    {
        System.out.println("Test di PrenotazioneSingola: aula nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneSingola(null,docente,tipoAttivita,denominazioneAttivita,fasciaOraria,dataInizio));
    }

    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (docente null)
     */
    @Test
    public void TestPrenotazioneSingola2()
    {
        System.out.println("Test di PrenotazioneSingola: docente nullo");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneSingola(aula,null,tipoAttivita,denominazioneAttivita,fasciaOraria,dataInizio));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (tipoAttività null)
     */
    @Test
    public void TestPrenotazioneSingola3()
    {
        System.out.println("Test di PrenotazioneSingola: tipoAttività nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneSingola(aula,docente,null,denominazioneAttivita,fasciaOraria,dataInizio));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (denominazioneAttivita vuota)
     */
    @Test
    public void TestPrenotazioneSingola4()
    {
        System.out.println("Test di PrenotazioneSingola: denominazioneAttivita vuota");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneSingola(aula,docente,tipoAttivita, "     ",fasciaOraria,dataInizio));
    }
   
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (fasciaOraria null)
     */
    @Test
    public void TestPrenotazioneSingola5()
    {
        System.out.println("Test di PrenotazioneSingola: fasciaOraria nulla");
        
        assertThrows(IllegalArgumentException.class, () ->  new PrenotazioneSingola(aula,docente,tipoAttivita, denominazioneAttivita, null,dataInizio));
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (dataInizio null)
     */
    @Test
    public void TestPrenotazioneSingola6()
    {
        System.out.println("Test di PrenotazioneSingola: dataInizio nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new PrenotazioneSingola(aula,docente,tipoAttivita, denominazioneAttivita, fasciaOraria,null));
    }
    
    
    /**
     * @brief Verifica del metodo isRicorrente.
     * @post Il test ha successo se viene restituito false.
     */
    @Test
    public void testIsRicorrente()
    {
        System.out.println("Test di isRicorrente");

        boolean result = prenotazione.isRicorrente();
        assertFalse(result);
    }

    /**
     * @brief Test di getDateOccorrenze.
     * @post Il test ha successo se viene restituito un SortedSet<LocalDate> con solo dataInizio.
    */
    @Test
    public void testGetDateOccorrenze()
    {
        System.out.println("Test di getDateOccorrenze");

        SortedSet<LocalDate> expected = new TreeSet<>();
        expected.add(this.dataInizio);
        
        SortedSet<LocalDate> result = prenotazione.getDateOccorrenze();
        assertEquals(expected, result);
    }

    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è passato.
     */
    @Test
    public void testGetStato1()
    {
        System.out.println("Test di getStato: passato per il giorno");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 11, 8, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
    
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è passato.
     */
    @Test
    public void testGetStato2()
    {
        System.out.println("Test di getStato: passato per l'ora");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 12, 31, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
    
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è futura.
     */
    @Test
    public void testGetStato3()
    {
        System.out.println("Test di getStato: futura per il giorno");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 9, 8, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.FUTURA, result);
    }
   
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è futura.
     */
    @Test
    public void testGetStato4()
    {
        System.out.println("Test di getStato: futura per l'ora");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 8, 29, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.FUTURA, result);
    }
    
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è in corso.
     */
    @Test
    public void testGetStato5()
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 8, 35, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.IN_CORSO, result);
    }
   
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è in corso.
     */
    @Test
    public void testGetStato6()
    {
        System.out.println("Test di getStato: in corso");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 8, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.IN_CORSO, result);
    }
  
    /**
     * @brief Test del metodo getStato.
     * @post Il test ha successo se lo stato riscontrato è passata.
     */
    @Test
    public void testGetStato7()
    {
        System.out.println("Test di getStato: passata");
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 10, 10, 30, 0).atZone(zonaRoma).toInstant();        
        Clock clock = Clock.fixed(istanteRoma, zonaRoma);

        StatoPrenotazione result = prenotazione.getStato(clock);
        assertEquals(StatoPrenotazione.PASSATA, result);
    }
    

    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone1() 
    {
        System.out.println("Test di siSovrappone: no sovrapposizione (giorni diversi)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,fasciaOraria,LocalDate.of(2026,12,11));
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertFalse(result);
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone2() 
    {
        System.out.println("Test di siSovrappone: no sovrapposizione (ore diverse a sinistra)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(6,30), LocalTime.of(8,30)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertFalse(result);
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se non viene rilevata alcuna sovrapposizione
     */
    @Test
    public void testSiSovrappone3() 
    {
        System.out.println("Test di siSovrappone: no sovrapposizione (ore diverse a destra)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(10,30), LocalTime.of(12,30)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertFalse(result);
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone4() 
    {
        System.out.println("Test di siSovrappone: sovrapposizione (a sinistra)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(7,30), LocalTime.of(9,30)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertTrue(result);
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone5() 
    {
        System.out.println("Test di siSovrappone: sovrapposizione (a destra)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(9,30), LocalTime.of(11,30)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertTrue(result);
    }
    
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone6() 
    {
        System.out.println("Test di siSovrappone: sovrapposizione (compresa)");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(aula,docente,tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(9,00), LocalTime.of(10,00)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertTrue(result);
    }
   
    /**
     * @brief Test del metodo siSovrappone
     * @post Il test è di successo se non viene rilevata una sovrapposizione
     */
    @Test
    public void testSiSovrappone7() 
    {
        System.out.println("Test di siSovrappone: docenti e aula diversi");
        
        PrenotazioneSingola otherPrenotazione = new PrenotazioneSingola(new Aula("Codice","Nome","Edificio",1,120),new Docente("Federico","Cavallini","f.cavallini@unisa.it"),tipoAttivita,denominazioneAttivita,new FasciaOraria(LocalTime.of(9,00), LocalTime.of(10,00)),dataInizio);
        boolean result = prenotazione.siSovrappone(otherPrenotazione);
        assertFalse(result);
    }
    
    /*
    Test dei metodi della superclasse astratta:
    */
    
    /**
     * @brief Test del metodo getAula
     * @post Il test è di successo se viene restituita l'aula corretta
     */
    @Test
    public void testGetAula() 
    {
        System.out.println("Test di getAula");
        
        Aula result = prenotazione.getAula();
        assertEquals(this.aula, result);
    }  
    
    /**
     * @brief Test del metodo getDocente
     * @post Il test è di successo se viene restituito il docente corretto
     */
    @Test
    public void testGetDocente() 
    {
        System.out.println("Test di getDocente");
        
        Docente result = prenotazione.getDocente();
        assertEquals(this.docente, result);
    }  
   
    /**
     * @brief Test del metodo getTipoAttivita
     * @post Il test è di successo se viene restituito il tipo di attività corretto
     */
    @Test
    public void testGetTipoAttivita() 
    {
        System.out.println("Test di getTipoAttivita");
        
        TipoAttivita result = prenotazione.getTipoAttivita();
        assertEquals(tipoAttivita, result);
    }  
    
    /**
     * @brief Test del metodo getDenominazioneAttività
     * @post Il test è di successo se viene restituita la denominazioneAttivita corretta
     */
    @Test
    public void testGetDenominazioneAttivita() 
    {
        System.out.println("Test di getDenominazioneAttivita");
        
        String result = prenotazione.getDenominazioneAttivita();
        assertEquals(denominazioneAttivita, result);
    }  
    
    /**
     * @brief Test del metodo getFasciaOraria
     * @post Il test è di successo se viene restituita la fasciaOraria corretta
     */
    @Test
    public void testGetFasciaOraria() 
    {
        System.out.println("Test di getFasciaOraria");
        
        FasciaOraria result = prenotazione.getFasciaOraria();
        assertEquals(fasciaOraria, result);
    }  
    
    /**
     * @brief Test del metodo getDataInizio
     * @post Il test è di successo se viene restituita la data di inizio corretta
     */
    @Test
    public void testGetDataInizio() 
    {
        System.out.println("Test di getDataInizio");
        
        LocalDate result = prenotazione.getDataInizio();
        assertEquals(dataInizio, result);
    }
    
    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verifica la riflessività.
     */
    @Test
    public void testEquals1()
    {
        System.out.println("Test di equals: riferimento identico");

        boolean result = prenotazione.equals(prenotazione);
        assertTrue(result);
    }

    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verifica la proprietà di nullità.
     */
    @Test
    public void testEquals2()
    {
        System.out.println("Test di equals: oggetto null");

        boolean result = prenotazione.equals(null);
        assertFalse(result);
    }

    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verificata la proprietà di simmetria.
     */
    @Test
    public void testEquals3()
    {
        System.out.println("Test di equals: simmetria");

        Object obj = "test";
        
        boolean result = prenotazione.equals(obj);
        assertFalse(result);
    }
    
    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è non è verificata l'uguaglianza.
     */
    @Test
    public void testEquals4()
    {
        System.out.println("Test di equals: prenotazione con stessi valori dei campi tranne id");
        
        boolean result = prenotazione.equals(new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio));
        assertFalse(result);
    }
}
