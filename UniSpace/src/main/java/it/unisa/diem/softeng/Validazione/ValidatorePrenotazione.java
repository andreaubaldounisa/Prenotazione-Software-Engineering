package it.unisa.diem.softeng.Validazione;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Prenotazione.*;
import java.time.Clock;

/**
 * @brief Responsabile della validazione dei dati relativi alle prenotazioni.
 * Verifica dati obbligatori, tipo di attività, date di inizio/termine, periodo accademico,
 * festività, giorni lavorativi e fascia oraria (cfr. DF-14, DF-15, DF-15.1 - DF-15.3, DF-16, DF-19, A-6).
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

    /**
     * @brief Costruttore con parametri per inizializzare il validatore.
     * @param[in] configurazione Configurazione contenente periodo accademico, festività e regole.
     * @param[in] clock Orologio di riferimento per i controlli temporali.
     * @pre configurazione != null && clock != null.
     * @post Viene creata e inizializzata un'istanza della classe. L'istanza è valorizzata con configurazione e clock forniti.
     */
    public ValidatorePrenotazione(Configurazione configurazione, Clock clock)
    {
        
    }

    /**
     * @brief Verifica che la prenotazione rispetti le condizioni previste dall'SRS e dalla configurazione.
     * Per le serie ricorrenti valuta le occorrenze settimanali secondo A-6 (le sovrapposizioni sono invece gestite da RegistroPrenotazioni).
     * @param[in] p Prenotazione da validare.
     * @pre p != null && this.configurazione != null && this.clock != null.
     * @post Se p soddisfa DF-14, DF-15.1, DF-15.2, DF-15.3 e le regole del periodo accademico/festività/giorni lavorativi (Lunedì-Sabato) rispetto a clock (NFC-4), termina senza eccezioni; altrimenti solleva PrenotazioneNonValidaException.
     * @throws PrenotazioneNonValidaException Se la prenotazione non è valida.
     */
    @Override
    public void valida(Prenotazione p) throws PrenotazioneNonValidaException
    {
        
    }
}