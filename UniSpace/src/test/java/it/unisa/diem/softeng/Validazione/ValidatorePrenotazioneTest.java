package it.unisa.diem.softeng.Validazione;

import it.unisa.diem.softeng.Configurazione;
import it.unisa.diem.softeng.Eccezioni.PrenotazioneNonValidaException;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe ValidatorePrenotazione
 * @author Andrea Ubaldo Buscetto
 */
public class ValidatorePrenotazioneTest 
{
    private ValidatorePrenotazione validatore;
    private Configurazione configurazione;
    private Clock clock;
    
    private LocalDate inizioPeriodo;
    private LocalDate finePeriodo;
    private LocalDate festivitaSingola;
    private LocalDate festivitaRicorrente;

    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private LocalDate dataTermine;
    
    /**
     * @brief Fixture da eseguire prima di ogni caso di test.
     * Crea un'istanza del validatore
     */
    @BeforeEach
    public void setUp() 
    {
        configurazione = new Configurazione();
        
        ZoneId zonaRoma = ZoneId.of("Europe/Rome");
        Instant istanteRoma = LocalDateTime.of(2026, 12, 8, 8, 30, 0).atZone(zonaRoma).toInstant();        
        this.clock = Clock.fixed(istanteRoma, zonaRoma);

        inizioPeriodo = LocalDate.of(2026, 12, 7); // Lunedì
        finePeriodo = LocalDate.of(2026, 12, 19); // Sabato
        festivitaSingola = LocalDate.of(2026, 12, 15); // Martedì
        festivitaRicorrente = LocalDate.of(2026, 12, 18); // Venerdì (occorrenza settimanale dopo 11-12-2026)
        List<LocalDate> festivita = new ArrayList<>();
        festivita.add(festivitaSingola);
        festivita.add(festivitaRicorrente);
        
        configurazione.impostaPeriodo(inizioPeriodo, finePeriodo, festivita);
        
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(10,30));
        dataInizio = LocalDate.of(2026,12,10);
        dataTermine = LocalDate.of(2026,12,20);

        validatore = new ValidatorePrenotazione(configurazione,this.clock);
    }
    
    /**
     * @brief Verifica di ValidatorePrenotazione.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValidatorePrenotazione1()
    {
        System.out.println("Test di ValidatorePrenotazione: configurazione nulla");
        assertThrows(IllegalArgumentException.class,() -> new ValidatorePrenotazione(null, clock));
    }
   
    /**
     * @brief Verifica di ValidatorePrenotazione.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValidatorePrenotazione2()
    {
        System.out.println("Test di ValidatorePrenotazione: clock nullo");
        assertThrows(IllegalArgumentException.class, () -> new ValidatorePrenotazione(configurazione, null));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida1() 
    {
        System.out.println("Test di valida: prenotazione nulla");

        assertThrows(IllegalArgumentException.class, () -> validatore.valida(null));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida2() 
    {
        System.out.println("Test di valida: data di inizio < inizio periodo accademico");
        
        PrenotazioneSingola p = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, this.inizioPeriodo.minusDays(1));
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida3() 
    {
        System.out.println("Test di valida: data di inizio < inizio periodo accademico");
        
        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, this.inizioPeriodo.minusDays(1),dataTermine);
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida4() 
    {
        System.out.println("Test di valida: data di inizio > fine periodo accademico");

        PrenotazioneSingola p = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, this.finePeriodo.plusDays(1));
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida5() 
    {
        System.out.println("Test di valida: data di inizio > fine periodo accademico");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, this.finePeriodo.plusDays(1), this.finePeriodo.plusDays(2));
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida6() 
    {
        System.out.println("Test di valida: data di inizio di domenica");

        PrenotazioneSingola p = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, LocalDate.of(2026,12,13));
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida7() 
    {
        System.out.println("Test di valida: data di inizio di domenica");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, LocalDate.of(2026,12,13), dataTermine);
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida8() 
    {
        System.out.println("Test di valida: data inizio festiva");

        PrenotazioneSingola p = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, festivitaSingola);
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida9() 
    {
        System.out.println("Test di valida: data inizio festiva");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, festivitaSingola, dataTermine);
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testValida10() 
    {
        System.out.println("Test di valida: data occorrenza festiva");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, LocalDate.of(2026,12,11), dataTermine);
        assertThrows(PrenotazioneNonValidaException.class, () -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se non viene sollevata alcuna eccezione.
     */
    @Test
    public void testValida11() 
    {
        System.out.println("Test di valida: ricorrente con festiva esclusa");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, LocalDate.of(2026,12,11), dataTermine);
        p.addDataEsclusa(this.festivitaRicorrente);
        assertDoesNotThrow(() -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se non viene sollevata alcuna eccezione.
     */
    @Test
    public void testValida12() 
    {
        System.out.println("Test di valida: singola valida");

        PrenotazioneSingola p = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        assertDoesNotThrow(() -> validatore.valida(p));
    }
    
    /**
     * @brief Verifica di valida.
     * @post Il test ha successo se non viene sollevata alcuna eccezione.
     */
    @Test
    public void testValida13() 
    {
        System.out.println("Test di valida: ricorrente valida");

        PrenotazioneRicorrente p = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio, dataTermine);
        assertDoesNotThrow(() -> validatore.valida(p));
    }
}
