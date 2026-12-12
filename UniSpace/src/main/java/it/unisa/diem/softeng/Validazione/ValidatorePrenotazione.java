package it.unisa.diem.softeng.Validazione;

import it.unisa.diem.softeng.Configurazione;
import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Prenotazione.*;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @brief Responsabile della validazione dei dati relativi alle prenotazioni. 
 * @see DF-14
 * @see DF-15
 * @see DF-15.1
 * @see DF-15.2
 * @see DF-15.3
 * @see DF-16
 * @see DF-19
 * @see A-6 
 * @author Andrea Ubaldo Buscetto
 */
public class ValidatorePrenotazione implements Validatore<Prenotazione>
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private Configurazione configurazione;
    private Clock clock;
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Costante per la definizione del formato delle date
    
    /**
     * @brief Costruttore con parametri per inizializzare il validatore.
     * @param[in] configurazione Configurazione contenente periodo accademico, festività e regole.
     * @param[in] clock Orologio di riferimento per i controlli temporali.
     * @pre configurazione != null && clock != null.
     * @post Viene creata e inizializzata un'istanza della classe. L'istanza è valorizzata con configurazione e clock forniti.
     * @throws IllegalArgumentException Viene sollevata se le precondizioni non sono soddisfatte.
     */
    public ValidatorePrenotazione(Configurazione configurazione, Clock clock)
    {
        if(configurazione == null || clock == null) throw new IllegalArgumentException("Gli argomenti devono essere tutti valorizzati!");
        this.configurazione = configurazione;
        this.clock = clock;
    }

    /**
     * @brief Verifica che la prenotazione rispetti le condizioni previste dall'SRS e dalla configurazione.
     * Per le serie ricorrenti valuta le occorrenze settimanali secondo A-6 (le sovrapposizioni sono invece gestite da RegistroPrenotazioni).
     * @param[in] p Prenotazione da validare.
     * @pre p != null && this.configurazione != null && this.clock != null.
     * @post Se p soddisfa DF-14, DF-15.1, DF-15.2, DF-15.3 e le regole del periodo accademico/festività/giorni lavorativi (Lunedì-Sabato) rispetto a clock (NFC-4), termina senza eccezioni; altrimenti solleva PrenotazioneNonValidaException.
     * @throws PrenotazioneNonValidaException Se la prenotazione non è valida.
     * @throws IllegalArgumentException Se p == null    
     */
    @Override
    public void valida(Prenotazione p) throws PrenotazioneNonValidaException
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione deve essere non nulla!");
        
        //Verifica che la prenotazione non inizi prima dell'istante corrente
        LocalDateTime inizio = LocalDateTime.of(p.getDataInizio(), p.getFasciaOraria().getOraInizio());
        if(inizio.isBefore(LocalDateTime.now(clock))) throw new PrenotazioneNonValidaException("La prenotazione non può iniziare nel passato!");
                
        //Verifica che le prenotazioni cadano nel periodo accademico, siano non festive e non di Domenica
        for(LocalDate data : p.getDateOccorrenze())
        {
            if (configurazione.isGiornoPrenotabile(data) == false) throw new PrenotazioneNonValidaException("Il giorno" + data.format(FORMATO_DATA) + "della prenotazione non è valido!");
        }
    }
}