package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalTime;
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
    
    private PrenotazioneSingola prenotazione;
    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;

    @BeforeEach
    public void setUp() 
    {
        configurazione = new ConfigurazioneMail();
        notificatore = new NotificaEmail(configurazione);
        
        aula = new Aula("001", "A", "E", 1,100);
        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        tipoAttivita = TipoAttivita.LEZIONE;
        denominazioneAttivita = "Attività ordinaria";
        fasciaOraria = new FasciaOraria(LocalTime.of(8,30), LocalTime.of(10,30));
        dataInizio = LocalDate.of(2026,12,10);
        this.prenotazione = new PrenotazioneSingola(aula, docente, tipoAttivita, denominazioneAttivita,fasciaOraria,dataInizio);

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
}
