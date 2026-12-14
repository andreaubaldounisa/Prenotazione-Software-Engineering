package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Esterno.ArchivioAule;
import it.unisa.diem.softeng.Esterno.ArchivioDocenti;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test per ArchivioPrenotazioniFile
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioPrenotazioniFileTest 
{
    private File fileArchivio;
    private ArchivioAule archivioAule;
    private ArchivioDocenti archivioDocenti;
    private ArchivioPrenotazioniFile archivio;

    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private LocalDate dataTermine;
    private UUID idSerie;
    
    private PrenotazioneSingola singola;
    private PrenotazioneRicorrente prenotazioneConID;
    
    /**@brief Crea una directory temporanea.*/
    @TempDir
    Path tempDir;
    
    /**
     * @brief Fixture da eseguire prima di ogni caso di test.
     * Crea una nuova istanza dell'archivio.
     */
    @BeforeEach
    public void setUp() 
    {
        fileArchivio = tempDir.resolve("prenotazioni.txt").toFile();

        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(12,30));
        dataInizio = LocalDate.of(2026,12,10);
        dataTermine = LocalDate.of(2027,3,12);
        idSerie = UUID.randomUUID();

        singola = new PrenotazioneSingola(aula, docente, TipoAttivita.LEZIONE, "Analisi Matematica",
            fasciaOraria,dataInizio);

        prenotazioneConID = new PrenotazioneRicorrente(aula, docente, tipoAttivita, 
                denominazioneAttivita, fasciaOraria, dataInizio, dataTermine,idSerie);
        
        prenotazioneConID.addDataEsclusa(LocalDate.of(2026,12,24));

        archivioAule = new ArchivioAule(new File("aule.bin"));

        archivioDocenti = new ArchivioDocenti();

        archivio = new ArchivioPrenotazioniFile(fileArchivio, archivioAule, archivioDocenti);
    }
   
    
    /**
     * @brief Verifica di ArchivioPrenotazioniFile().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testArchivioPrenotazioniFile1()
    {
        System.out.println("Test di ArchivioPrenotazioniFile: fileArchivio nullo");
        
        assertThrows(IllegalArgumentException.class,() -> new ArchivioPrenotazioniFile(null, archivioAule, archivioDocenti));
    }
    
    /**
     * @brief Verifica di ArchivioPrenotazioniFile().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testArchivioPrenotazioniFile2()
    {
        System.out.println("Test di ArchivioPrenotazioniFile: archivioAule nullo");
        
        assertThrows(IllegalArgumentException.class,() -> new ArchivioPrenotazioniFile(fileArchivio, null, archivioDocenti));
    }
    
    /**
     * @brief Verifica di ArchivioPrenotazioniFile().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testArchivioPrenotazioniFile3()
    {
        System.out.println("Test di ArchivioPrenotazioniFile: archivioDocenti nullo");
        
        assertThrows(IllegalArgumentException.class,() -> new ArchivioPrenotazioniFile(fileArchivio, archivioAule,null));
    }
    
    /**
     * @brief Verifica di carica()
     * @post Il test ha successo se viene restituito un set vuoto
     */
    @Test
    void carica1() throws ArchivioException 
    {
        System.out.println("Test di carica: archivio vuoto");

        Set<Prenotazione> prenotazioni =  archivio.carica();
        assertNotNull(prenotazioni);
        assertTrue(prenotazioni.isEmpty());
    }
   
    /**
     * @brief Verifica di carica()
     * @post Il test ha successo se viene restituito un set contenente le prenotazioni salvate
     */
    @Test
    void carica2() throws ArchivioException 
    {        
        System.out.println("Test di carica: archivio non vuoto");

        //Salvataggio delle prenotazioni
        Set<Prenotazione> daSalvare = new HashSet<>();
        daSalvare.add(singola);
        daSalvare.add(prenotazioneConID);
        
        archivio.salva(daSalvare);
        archivioAule.aggiungiAula(aula);
        archivioDocenti.aggiungiDocente(docente);
        
        assertTrue(fileArchivio.exists());
        Set<Prenotazione> caricate = archivio.carica();
        
        assertEquals(daSalvare, caricate);    
    }
    
    /**
     * @brief Verifica di carica().
     * @post Il test ha successo se viene creato un file di backup.
     */
    @Test
    void carica3() throws ArchivioException, IOException 
    {    
        System.out.println("Test di carica: archivio vuoto");

        Set<Prenotazione> daSalvare = new HashSet<>();
        daSalvare.add(singola);
        archivio.salva(daSalvare); //Crea il .bak dopo il primo salvataggio

        daSalvare.add(prenotazioneConID);
        archivio.salva(daSalvare);

        
        File bak = new File(fileArchivio.getAbsolutePath() + ".bak");
        assertTrue(bak.exists());
    }
    
    /**
     * @brief test di carica
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void carica4() throws ArchivioException 
    {
        System.out.println("Test di carica: inserimento di un'aula non presente nel corrispondente archivio");
   
        Aula aulaInesistente = new Aula("105", "B", "K", 2,100);
        Prenotazione p = new PrenotazioneSingola(aulaInesistente, docente, TipoAttivita.LEZIONE, "Analisi Matematica",
            fasciaOraria,dataInizio);

        Set<Prenotazione> dati = new HashSet<>();
        dati.add(p);
        archivio.salva(dati);
        
        assertThrows(ArchivioException.class, () -> archivio.carica());
    }
    
    /**
     * @brief Test di salva()
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void salva1() throws IllegalArgumentException
    {
        System.out.println("Test di salva: dati null");
        
        assertThrows(IllegalArgumentException.class, () -> archivio.salva(null));
    }
    
    /**
     * @brief Test di salva()
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void salva2() throws IllegalArgumentException
    {
        System.out.println("Test di salva: prenotazione nulla");
        
        Set<Prenotazione> dati = new HashSet<>();
        dati.add(singola);
        dati.add(null);
        
        assertThrows(IllegalArgumentException.class, () -> archivio.salva(dati));
    }
}
