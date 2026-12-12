package it.unisa.diem.softeng.Prenotazione;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.UUID;

/**
 * @brief Specializzazione di Prenotazione: rappresenta una prenotazione valida una tantum (IF-3.1 e DF-13).
 * @invariant !isRicorrente() && getDateOccorrenze().size() <= 1
 * @see DF-13
 * @see DF-14
 * @see IF-3.1
 * @see IF-3.4 
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneSingola extends Prenotazione
{
    /**
     * @brief Costruttore con parametri per una prenotazione singola.
     * @param[in] aula Aula da prenotare.
     * @param[in] docente Docente richiedente la prenotazione.
     * @param[in] tipoAttivita Tipologia di attività svolta.
     * @param[in] denominazioneAttivita Dettagli aggiuntivi sull'attività.
     * @param[in] fasciaOraria Fascia oraria della prenotazione.
     * @param[in] dataInizio Data di svolgimento della prenotazione.
     * @pre Valgono le precondizioni del costruttore di Prenotazione (DF-13, DF-14).
     * @post L'istanza di PrenotazioneSingola è inizializzata con i dati forniti e un proprio id univoco.
     */
    public PrenotazioneSingola(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio)
    {
        super(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
    }

    public PrenotazioneSingola(UUID id, Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio)
    {
        super(id, aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Indica se la prenotazione è ricorrente. E' l'override del metodo della superclasse.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return false.
     */
    @Override
    public boolean isRicorrente()
    {
        return false;
    }

    /**
     * @brief Restituisce l'insieme ordinato contenente esclusivamente la data di inizio. E' l'override del metodo della superclasse.
     * @invariant getDateOccorrente().size() == 1
     * @pre getDataInizio() != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Set ordinato con la sola dataInizio.
     */
    @Override
    public SortedSet<LocalDate> getDateOccorrenze()
    {
        SortedSet<LocalDate> setOccorrenze = new TreeSet<>();
        setOccorrenze.add(this.getDataInizio());
        return setOccorrenze;
    }

    @Override
    /**
     * @brief Determina lo stato della prenotazione intesa nel suo complesso.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre clock != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato complessivo della prenotazione.
     */
    public StatoPrenotazione getStato(Clock clock) 
    {
        LocalDateTime ora = LocalDateTime.now(clock);
        LocalDateTime tempoPrenotazioneInizio = LocalDateTime.of(this.getDataInizio().getYear(), this.getDataInizio().getMonth(), this.getDataInizio().getDayOfMonth(), this.getFasciaOraria().getOraInizio().getHour(), this.getFasciaOraria().getOraInizio().getMinute());
        LocalDateTime tempoPrenotazioneFine = LocalDateTime.of(this.getDataInizio().getYear(), this.getDataInizio().getMonth(), this.getDataInizio().getDayOfMonth(), this.getFasciaOraria().getOraFine().getHour(), this.getFasciaOraria().getOraFine().getMinute());
        
        if(tempoPrenotazioneInizio.isAfter(ora)) return StatoPrenotazione.FUTURA;
        else if((tempoPrenotazioneInizio.isBefore(ora) || tempoPrenotazioneInizio.isEqual(ora)) && tempoPrenotazioneFine.isAfter(ora)) return StatoPrenotazione.IN_CORSO;
        else return StatoPrenotazione.PASSATA;
    }

    @Override
    /**
     * @brief Verifica se la prenotazione corrente si sovrappone temporalmente (data e ora) con un'altra.
     * @param[in] otherPrenotazione Prenotazione con la quale verificare la sovrapposizione.
     * @pre otherPrenotazione != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se la data  è in comune tra le due prenotazioni  e le fascie orarie sono sovrapposte, docenti in comune o aule in comune  (NFC-2, NFC-3); false altrimenti.
     */
    public boolean siSovrappone(Prenotazione otherPrenotazione)
    {
        boolean sovrapposizioneDateeOre = this.getDataInizio().equals(otherPrenotazione.getDataInizio()) && this.getFasciaOraria().siSovrappone(otherPrenotazione.getFasciaOraria());
        boolean sovrapposizioneAule = this.getAula().equals(otherPrenotazione.getAula());
        boolean sovrapposizioneDocenti = this.getDocente().equals(otherPrenotazione.getDocente());
        return sovrapposizioneDateeOre && (sovrapposizioneAule || sovrapposizioneDocenti);
    }
}