package it.unisa.diem.softeng.Prenotazione;

import Esterno.*;
import java.time.Clock;
import java.time.LocalDate;
import java.util.SortedSet;
import java.util.UUID;

/**
 * @brief Classe astratta che rappresenta il prototipo di una prenotazione.
 * Il suo contenuto è esteso dalle sue due specializzazioni: PrenotazioneSingola e PrenotazioneRicorrente.
 * @invariant id != null && denominazioneAttivita != null && !denominazioneAttivita.trim().isEmpty() && dataInizio != null
 * @see DF-13
 * @see DF-14
 * @see IF-3.1
 * @see IF-3.2
 * @see NFC-2
 * @see NFC-3
 * @see NFC-4
 * @author Andrea Ubaldo Buscetto
 */
public abstract class Prenotazione
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con quanto richiesto dal principio di information-hiding.
     */
    private Aula aula;
    private Docente docente;
    private TipoAttivita tipoAttivita;
    private String denominazioneAttivita;
    private FasciaOraria fasciaOraria;
    private LocalDate dataInizio;
    private final UUID id;

    /**
     * @brief Costruttore con parametri per inizializzare gli attributi comuni di una prenotazione.
     * @param[in] aula Aula da prenotare.
     * @param[in] docente Docente richiedente la prenotazione.
     * @param[in] tipoAttivita Tipologia di attività che verrà svolta dal docente nell'aula prenotata.
     * @param[in] denominazioneAttivita Dettagli aggiuntivi circa l'attività che verrà svolta in aula.
     * @param[in] fasciaOraria Fascia oraria giornaliera dell'attività.
     * @param[in] dataInizio Data nella quale verrà svolta la prenotazione; per le serie ricorrenti indica la data della prima occorrenza.
     * @pre aula != null && docente != null && tipoAttivita != null && denominazioneAttivita != null && !denominazioneAttivita.trim().isEmpty() && fasciaOraria != null && dataInizio != null (rif. DF-13, DF-14).
     * @post Viene creata un'istanza della classa inizializzata con i parametri forniti e con un id univoco e non nullo.
     */
    public Prenotazione(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio)
    {
        
    }

    /*
    ===========================================
    Getter degli attributi della classe:
    ===========================================
    */
    /**
     * @brief Getter dell'aula associata alla prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Aula associata alla prenotazione.
     */
    public Aula getAula()
    {
        
    }

    /**
     * @brief Getter del docente associato alla prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Docente associato alla prenotazione.
     */
    public Docente getDocente()
    {
        
    }

    /**
     * @brief Getter del tipo di attività che verrà svolta.
     * @pre Nessuna.
     * @post Restituisce il tipo di attività associato alla prenotazione senza modificare lo stato dell'oggetto.
     * @return Tipo di attività associata alla prenotazione.
     */
    public TipoAttivita getTipoAttivita()
    {
        
    }

    /**
     * @brief Getter della denominazione dell'attività.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Dettagli aggiuntivi sull'attività che verrà svolta in aula.
     */
    public String getDenominazioneAttivita()
    {
        
    }

    /**
     * @brief Getter della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Fascia oraria giornaliera nella quale l'aula sarà impegnata.
     */
    public FasciaOraria getFasciaOraria()
    {
        
    }

    /**
     * @brief Getter della data di inizio prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Data di svolgimento della prenotazione (o della prima occorrenza).
     */
    public LocalDate getDataInizio()
    {
        
    }

    /**
     * @brief Getter dell'id associato alla prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Id della prenotazione.
     */
    public UUID getId()
    {
        
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Indica se una prenotazione è ricorrente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se la prenotazione è ricorrente; false altrimenti.
     */
    public abstract boolean isRicorrente();

    /**
     * @brief Restituisce l'insieme (cronologicamente ordinato) delle date in cui si svolgono le occorrenze.
     * Per una prenotazione singola l'insieme è costituito da un unico elemento: la data di inizio;
     * per una prenotazione ricorrente, l'insieme è costituito dalle date di svolgimento di tutte le sue occorrenze attive.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Set ordinato delle date in cui si svolgeranno le occorrenze.
     */
    public abstract SortedSet<LocalDate> getDateOccorrenze();

    /**
     * @brief Determina lo stato della prenotazione intesa nel suo complesso.
     * Per una prenotazione singola tale valore coincide con quello restituito dal metodo sovraccarico;
     * per una prenotazione ricorrente differisce in quanto legato all'intera serie.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre clock != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato complessivo della prenotazione.
     */
    public StatoPrenotazione getStato(Clock clock)
    {
        
    }

    /**
     * @brief Determina lo stato della prenotazione o di una singola occorrenza.
     * Per una prenotazione singola coincide con lo stato complessivo;
     * per una prenotazione ricorrente è relativo alla sola occorrenza nella data indicata.
     * @param[in] data Data dell'occorrenza da valutare.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre data != null && clock != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato della prenotazione o dell'occorrenza.
     */
    public StatoPrenotazione getStato(LocalDate data, Clock clock)
    {
        
    }

    /**
     * @brief Verifica se la prenotazione corrente si sovrappone temporalmente (data e ora) con un'altra.
     * @param[in] otherPrenotazione Prenotazione con la quale verificare la sovrapposizione.
     * @pre otherPrenotazione != null && this.getFasciaOraria() != null && otherPrenotazione.getFasciaOraria() != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se esiste almeno una data in comune tra le occorrenze delle due prenotazioni con fasce orarie sovrapposte (NFC-2, NFC-3); false altrimenti.
     */
    public boolean siSovrappone(Prenotazione otherPrenotazione)
    {
        
    }

    /*
    ===========================================
    Metodi di confronto:
    ===========================================
    */
    /**
     * @brief Verifica se la prenotazione corrente è uguale, secondo l'id, con l'oggetto passato in input.
     * @param[in] obj Oggetto da confrontare.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se obj è una prenotazione con lo stesso id dell'istanza corrente; false altrimenti.
     */
    @Override
    public boolean equals(Object obj)
    {
        
    }

    /**
     * @brief Restituisce l'hash code della prenotazione corrente basato sull'id.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Hash code della prenotazione.
     */
    @Override
    public int hashCode()
    {
        
    }

    /*
    ===========================================
    toString:
    ===========================================
    */
    /**
     * @brief Produce una rappresentazione testuale della prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Descrizione testuale della prenotazione.
     */
    @Override
    public String toString()
    {
        
    }
}