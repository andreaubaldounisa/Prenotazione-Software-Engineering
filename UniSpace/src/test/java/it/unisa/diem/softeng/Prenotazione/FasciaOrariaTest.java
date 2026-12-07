package it.unisa.diem.softeng.Prenotazione;

import java.time.LocalTime;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Andrea Ubaldo Buscetto
 */
public class FasciaOrariaTest
{
    private FasciaOraria fasciaOraria;
    
    @BeforeEach
    /**
     * @brief Fixture da eseguire prima di ogni test: crea una nuova istanza della FasciaOraria
     */
    public void setUp() 
    {
        fasciaOraria = new FasciaOraria(LocalTime.of(10,22), LocalTime.of(13,25)); //[10:22,13:25]
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (ora di inizio nulla).
     */
    @Test
    public void testFasciaOraria1()
    {
        System.out.println("Test di FasciaOraria: ora di inizio nulla");
        
        try
        {
            FasciaOraria f = new FasciaOraria(null,LocalTime.of(13,25));
        }
        catch(IllegalArgumentException ex)
        {
            assertTrue(true);
            return;
        }
        fail();
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (ora di fine nulla).
     */
    @Test
    public void testFasciaOraria2()
    {
        System.out.println("Test di FasciaOraria: ora di fine nulla");
        
        try
        {
            FasciaOraria f = new FasciaOraria(LocalTime.of(13,25),null);
        }
        catch(IllegalArgumentException ex)
        {
            assertTrue(true);
            return;
        }
        fail();
    }
   
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (entrambe le ore nulle).
     */
    @Test
    public void testFasciaOraria3()
    {
        System.out.println("Test di FasciaOraria: entrambe le ore nulle");
        
        try
        {
            FasciaOraria f = new FasciaOraria(null,null);
        }
        catch(IllegalArgumentException ex)
        {
            assertTrue(true);
            return;
        }
        fail();
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (ora fine < ora inizio).
     */
    @Test
    public void testFasciaOraria4()
    {
        System.out.println("Test di FasciaOraria: ora fine < ora inizio");
        
        try
        {
            FasciaOraria f = new FasciaOraria(LocalTime.of(13,25),LocalTime.of(10,22));
        }
        catch(IllegalArgumentException ex)
        {
            assertTrue(true);
            return;
        }
        fail();
    }
    
    
    /**
     * @brief Verifica del metodo getOraInizio()
     * @post Il test ha successo se l'ora di inizio == 10:22.
     */
    @Test
    public void testGetOraInizio()
    {
        System.out.println("Test di getOraInizio");
        
        LocalTime expResult = LocalTime.of(10,22);
        
        LocalTime result = fasciaOraria.getOraInizio();
        assertEquals(expResult, result);
    }

    /**
     * @brief Verifica del metodo getOraFine()
     * @post Il test ha successo se l'ora di fine == 13:25
     */
    @Test
    public void testGetOraFine()
    {
        System.out.println("Test di getOraFine");
        
        LocalTime expResult = LocalTime.of(13,25);
        LocalTime result = fasciaOraria.getOraFine();
        assertEquals(expResult, result);
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata una sovrapposizione con [10:22,10:25] (stessa ora di inizio)
     */
    @Test
    public void testSiSovrappone1()
    {
        System.out.println("Test di siSovrappone: stessa ora di inizio");
        
        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(10,22),LocalTime.of(10,25)); //[10:22,10:25]
        
        boolean result = fasciaOraria.siSovrappone(otherFasciaOraria);
        assertTrue(result);
    }
    
    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata una sovrapposizione con [10:45,11:35] (fascia contenuta nell'altra)
     */
    @Test
    public void testSiSovrappone2()
    {
        System.out.println("Test di siSovrappone: fascia contenuta nell'altra");
        
        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(10,45),LocalTime.of(11,35));
        
        boolean result = fasciaOraria.siSovrappone(otherFasciaOraria);
        assertTrue(result);
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se non viene rilevata una sovrapposizione con [13:25,15:21] (ora di inizio = ora di fine)
     */
    @Test
    public void testSiSovrappone3()
    {
        System.out.println("Test di siSovrappone: ora di inizio = ora di fine");
        
        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(13,25),LocalTime.of(15,21));
        
        boolean result = fasciaOraria.siSovrappone(otherFasciaOraria);
        assertFalse(result);
    }
    
    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata la sovrapposizione (contenimento completo).
     */
    @Test
    public void testSiSovrappone4()
    {
        System.out.println("Test di siSovrappone: contenimento completo");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(9, 0), LocalTime.of(14, 0));

        assertTrue(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata la sovrapposizione (sovrapposizione a sinistra).
     */
    @Test
    public void testSiSovrappone5()
    {
        System.out.println("Test di siSovrappone: sovrapposizione a sinistra");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(9, 0),LocalTime.of(11, 0));

        assertTrue(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata la sovrapposizione (sovrapposizione a destra).
     */
    @Test
    public void testSiSovrappone6()
    {
        System.out.println("Test di siSovrappone: sovrapposizione a destra");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(12, 0),LocalTime.of(14, 0));

        assertTrue(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione (disgiunzione a sinistra).
     */
    @Test
    public void testSiSovrappone7()
    {
        System.out.println("Test di siSovrappone: disgiunzione a sinistra");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(8, 0),LocalTime.of(9, 0));

        assertFalse(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se non viene rilevata alcuna sovrapposizione (disgiunzione a destra).
     */
    @Test
    public void testSiSovrappone8()
    {
        System.out.println("Test di siSovrappone: disgiunzione a destra");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(14, 0),LocalTime.of(15, 0));

        assertFalse(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se viene rilevata la sovrapposizione (contenimento dell'altra fascia).
     */
    @Test
    public void testSiSovrappone9()
    {
        System.out.println("Test di siSovrappone: contenimento dell'altra fascia");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(11, 0),LocalTime.of(12, 0));

        assertTrue(fasciaOraria.siSovrappone(otherFasciaOraria));
    }

    /**
     * @brief Verifica del metodo siSovrappone()
     * @post Il test ha successo se entrambe le fasce rilevano la sovrapposizione (simmetria).
     */
    @Test
    public void testSiSovrappone10()
    {
        System.out.println("Test di siSovrappone: simmetria");

        FasciaOraria otherFasciaOraria = new FasciaOraria(LocalTime.of(12, 0),LocalTime.of(14, 0));

        assertEquals(fasciaOraria.siSovrappone(otherFasciaOraria),otherFasciaOraria.siSovrappone(fasciaOraria));
    }

    /**
     * @brief Verifica del metodo Equals()
     * @post Il test ha successo se viene rilevata l'uguaglianza.
     */
    @Test
    public void testEquals1() 
    {
        System.out.println("Testi di equals");
        
        Object obj = new FasciaOraria(LocalTime.of(10,22), LocalTime.of(13,25));
        boolean result = fasciaOraria.equals(obj);
        assertTrue(result);
    }

    /**
     * @brief Verifica del metodo Equals()
     * @post Il test ha successo se non viene rilevata l'uguaglianza (inizio uguale, fine diversa).
     */
    @Test
    public void testEquals2() 
    {
        System.out.println("Testi di equals: inizio uguale, fine diversa");
        
        Object obj = new FasciaOraria(LocalTime.of(10,22), LocalTime.of(12,25));
        boolean result = fasciaOraria.equals(obj);
        assertFalse(result);
    }
    
    /**
     * @brief Verifica del metodo Equals()
     * @post Il test ha successo se non viene rilevata l'uguaglianza (inizio diverso, fine uguale).
     */
    @Test
    public void testEquals3() 
    {
        System.out.println("Testi di equals: inizio diverso, fine uguale");
        
        Object obj = new FasciaOraria(LocalTime.of(9,45), LocalTime.of(13,25));
        boolean result = fasciaOraria.equals(obj);
        assertFalse(result);
    }
    
    /**
     * @brief Verifica del metodo Equals()
     * @post Il test ha successo se non viene rilevata l'uguaglianza (inizio diverso, fine diversa).
     */
    @Test
    public void testEquals4() 
    {
        System.out.println("Testi di equals: inizio diverso, fine diversa");
        
        Object obj = new FasciaOraria(LocalTime.of(9,45), LocalTime.of(15,21));
        boolean result = fasciaOraria.equals(obj);
        assertFalse(result);
    }

    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verifica la riflessività.
     */
    @Test
    public void testEquals5()
    {
        System.out.println("Test di equals: riferimento identico");

        boolean result = fasciaOraria.equals(fasciaOraria);
        assertTrue(result);
    }

    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verifica la proprietà di nullità.
     */
    @Test
    public void testEquals6()
    {
        System.out.println("Test di equals: oggetto null");

        boolean result = fasciaOraria.equals(null);
        assertFalse(result);
    }

    /**
     * @brief Verifica del metodo equals().
     * @post Il test ha successo se è verificata la proprietà di simmetria.
     */
    @Test
    public void testEquals7()
    {
        System.out.println("Test di equals: simmetria");

        Object obj = "test";
        
        boolean result = fasciaOraria.equals(obj);
        assertFalse(result);
    }


    /**
     * @brief Verifica del metodo HashCode()
     * @post Il test ha successo se calcola il codice hash come atteso
     */
    @Test
    public void testHashCode()
    {
        System.out.println("Test di hashCode");
        
        int result = fasciaOraria.hashCode();
        //LocalTime calcola il numero di nanosecondi dell'ora, ne fa lo xor rispetto allo stesso valore traslato a destra di 32 posizioni
        //Noi operiamo con tale valore aggiungendolo ad hash * 31
        //(Si può verificare overflow sul risultato)
        assertEquals(637411309,result);
    }   
}
