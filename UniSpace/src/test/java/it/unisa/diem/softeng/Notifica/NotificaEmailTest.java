package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test di NotificaEmail
 * @author Andrea Ubaldo Buscetto
 */
public class NotificaEmailTest 
{
    private ConfigurazioneMail configurazione;
    private NotificaEmail notificatore;
    
    private PrenotazioneRicorrente prenotazione;
    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private LocalDate dataTermine;
    private UUID idSerie;
    
    @BeforeEach
    public void setUp() throws IOException 
    {
        ScriviConfigurazioneMail.salvaConfigurazioneMail("smtp.gmail.com", 587,"unispaceemail@gmail.com",
            "unispaceemail@gmail.com", "password");
        
        configurazione = new ConfigurazioneMail();
        notificatore = new NotificaEmail(configurazione);
        
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "andreaubaldo@outlook.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(12,30));
        dataInizio = LocalDate.of(2026,12,10);
        dataTermine = LocalDate.of(2027,3,12);
        idSerie = UUID.randomUUID();
        this.prenotazione = new PrenotazioneRicorrente(aula, docente, tipoAttivita, denominazioneAttivita,fasciaOraria,dataInizio, dataTermine, idSerie);
        this.prenotazione.addDataEsclusa(LocalDate.of(2016,12,12));
        this.prenotazione.addDataEsclusa(LocalDate.of(2016,3,15));
    }
    
    /**
     * @brief Verifica di NotificaEmail().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void NotificaEmail() 
    {
        System.out.println("Test di NotificaEmail: configurazione nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new NotificaEmail(null));
    }

    /**
     * @brief Verifica id inviaRicevuta().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void inviaRicevuta1() 
    {
        System.out.println("Test di NotificaEmail: prenotazione nulla");
        
        assertThrows(IllegalArgumentException.class,() -> notificatore.inviaRicevuta(null, ""));
    }
    
    /**
     * @brief Verifica id inviaRicevuta().
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    void inviaRicevuta2() 
    {
        System.out.println("Test di NotificaEmail: valida");
        
        assertDoesNotThrow(() -> notificatore.inviaRicevuta(prenotazione, ""));
    }
}
