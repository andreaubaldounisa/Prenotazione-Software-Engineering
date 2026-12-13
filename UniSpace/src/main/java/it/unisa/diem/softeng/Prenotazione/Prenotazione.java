package it.unisa.diem.softeng.Prenotazione;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
public abstract class Prenotazione implements Comparable<Prenotazione>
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
     * @throws IllegalArgumentException In caso di argomenti non valorizzati correttamente
     */
    public Prenotazione(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio) throws IllegalArgumentException //E' una scelta di stile specificare la throws per le unchecked exception
    {
        this(UUID.randomUUID(), aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        
    }
    
    /**
     * @brief Costruttore con identificatore già assegnato, serve per mantenere coerenza con le operazioni di lettura/scrittura 
     * su archivi.
     * @pre Tutti gli argomenti sono valorizzati e denominazioneAttivita non è vuota.
     * @throws IllegalArgumentException Se le precondizioni non sono verificate.
     */
    public Prenotazione(UUID id, Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio) throws IllegalArgumentException //E' una scelta di stile specificare la throws per le unchecked exception
    {
        //Verifica dei parametri: (trim su una stringa elimina gli spazi)
        if(id == null || aula == null || docente == null || tipoAttivita == null || denominazioneAttivita == null || denominazioneAttivita.trim().isEmpty() || fasciaOraria == null || dataInizio == null) throw new IllegalArgumentException("Tutti gli argomenti forniti devono essere valorizzati != null!");
        
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita;
        this.denominazioneAttivita = denominazioneAttivita;
        this.fasciaOraria = fasciaOraria;
        this.dataInizio = dataInizio;
        
        this.id = id;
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
        return this.aula;
    }

    /**
     * @brief Getter del docente associato alla prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Docente associato alla prenotazione.
     */
    public Docente getDocente()
    {
        return this.docente;
    }

    /**
     * @brief Getter del tipo di attività che verrà svolta.
     * @pre Nessuna.
     * @post Restituisce il tipo di attività associato alla prenotazione senza modificare lo stato dell'oggetto.
     * @return Tipo di attività associata alla prenotazione.
     */
    public TipoAttivita getTipoAttivita()
    {
        return this.tipoAttivita;
    }

    /**
     * @brief Getter della denominazione dell'attività.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Dettagli aggiuntivi sull'attività che verrà svolta in aula.
     */
    public String getDenominazioneAttivita()
    {
        return this.denominazioneAttivita;
    }

    /**
     * @brief Getter della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Fascia oraria giornaliera nella quale l'aula sarà impegnata.
     */
    public FasciaOraria getFasciaOraria()
    {
        return this.fasciaOraria;
    }

    /**
     * @brief Getter della data di inizio prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Data di svolgimento della prenotazione (o della prima occorrenza).
     */
    public LocalDate getDataInizio()
    {
        return this.dataInizio;
    }

    /**
     * @brief Getter dell'id associato alla prenotazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Id della prenotazione.
     */
    public UUID getId()
    {
        return this.id;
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
        SortedSet<LocalDate> occorrenze = this.getDateOccorrenze();
        if(occorrenze.isEmpty())  return StatoPrenotazione.PASSATA; //Se non ci sono occorrenze, considera la prenotazione come passata
        
        if(this.getStato(occorrenze.first(),clock) == StatoPrenotazione.FUTURA) return StatoPrenotazione.FUTURA; //Se la prima occorrenza non è ancora passata
        else if(this.getStato(occorrenze.last(),clock) == StatoPrenotazione.PASSATA) return StatoPrenotazione.PASSATA; //Se l'ultima occorrenza è passata
        return StatoPrenotazione.IN_CORSO; 

    }
    
    /**
     * @brief Determina lo stato di una occorrenza che si svolge nella data specificata.
     * @param[in] data Data dell'occorrenza da valutare.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre data != null && clock != null && data è una data contenuta in getDateOccorrenze().
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato dell'occorrenza.
     * @throws IllegalArgumentException Se le precondizioni non sono soddisfatte.
     */
    public StatoPrenotazione getStato(LocalDate data, Clock clock)
    {
        //Se la data non identifica alcuna occorrenza
        if(!this.getDateOccorrenze().contains(data) || data == null) throw new IllegalArgumentException("La data indicata non indica alcuna occorrenza della prenotazione");
        if(clock == null) throw new IllegalArgumentException("L'orologio deve essere valorizzato!");
        
        if(data.atTime(fasciaOraria.getOraInizio()).isAfter(LocalDateTime.now(clock))) return StatoPrenotazione.FUTURA; //Se l'ora di inizio > ora -> futura
        if(data.atTime(fasciaOraria.getOraFine()).isAfter(LocalDateTime.now(clock))) return StatoPrenotazione.IN_CORSO; //Se l'ora di fine > ora -> In corso
        return StatoPrenotazione.PASSATA;
    }
    
    /**
     * @brief Verifica se la prenotazione corrente si sovrappone temporalmente (data e ora) con un'altra.
     * @param[in] otherPrenotazione Prenotazione con la quale verificare la sovrapposizione.
     * @pre otherPrenotazione != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se esiste almeno una data in comune tra le occorrenze delle due prenotazioni con fasce orarie sovrapposte, docenti in comune o aule in comune (NFC-2, NFC-3); false altrimenti.
     */
    public boolean siSovrappone(Prenotazione otherPrenotazione) 
    {
        if (otherPrenotazione == null) throw new IllegalArgumentException("La prenotazione non può essere nulla!");

        // Se le fasce orarie non si sovrappongono, non può esserci sovrapposizione
        if (!this.getFasciaOraria().siSovrappone(otherPrenotazione.getFasciaOraria())) return false;
        

        boolean sovrapposizioneAule = this.getAula().equals(otherPrenotazione.getAula());
        boolean sovrapposizioneDocenti = this.getDocente().equals(otherPrenotazione.getDocente());

        // Se né l'aula né il docente coincidono, non c'è conflitto su alcuna data
        if (!sovrapposizioneAule && !sovrapposizioneDocenti) return false;
        

        SortedSet<LocalDate> mieDate = this.getDateOccorrenze();
        SortedSet<LocalDate> altreDate = otherPrenotazione.getDateOccorrenze();

        if (mieDate == null || altreDate == null) return false;
        

        // Cerca almeno una data in comune
        for (LocalDate data : mieDate) {
            if (altreDate.contains(data)) {
                return true;
            }
        }

        return false;    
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
        if(obj == null) return false; //Nullità
        if(this == obj) return true; //Riflessività
        if(this.getClass() != obj.getClass()) return false; //Simmetria
        
        Prenotazione p = (Prenotazione) obj;
        return this.getId().equals(p.getId());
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
        int hash = 17; ///Per migliorare l'uniforme distribuzione dei codici hash è consigliato avere come base un numero primo
        hash = 31 * hash + this.getId().hashCode(); ///Stesse considerazioni espresse sopra con l'aggiunta che il 31, essendo 2^5 - 1 è efficientemente risolvibile dai calcolatori
        
        return hash;
    }

    /**
     * @brief Confronta per id.
     * @return Esito del confronto
     */
    @Override
    public int compareTo(Prenotazione b)
    {
        return this.getId().compareTo(b.getId());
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
        StringBuilder sb = new StringBuilder();
        sb.append("Prenotazione: ").append("\n");
        sb.append("Id: ").append(this.getId().toString()).append("\n");
        sb.append("Aula: ").append(this.getAula().toString()).append("\n");
        sb.append("Docente: ").append(this.getDocente().toString()).append("\n");
        sb.append("Tipo attività: ").append(this.getTipoAttivita().toString()).append("\n");
        sb.append("Denominazione attività: ").append(this.getDenominazioneAttivita()).append("\n");
        sb.append("Fascia oraria: ").append(this.getFasciaOraria().toString()).append("\n");
        sb.append("Data inizio: ").append(this.getDataInizio().toString()).append("\n");
        
        return sb.toString();
    }
}