package it.unisa.diem.softeng.Prenotazione;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.UUID;

/**
 * @brief Specializzazione di Prenotazione: rappresenta una serie di prenotazioni con cadenza settimanale.
 * Ha occorrenze dalla dataInizio fino alla dataTermine inclusa; sono gestite le dateEscluse e l'identificativo
 * di serie idSerie per il versionamento delle modifiche (cfr. Glossario, DF-15.2, IF-3.2 - IF-3.4).
 * @invariant idSerie != null && dataTermine != null && dateEscluse != null && dataTermine.isAfter(getDataInizio())
 * @see DF-13
 * @see DF-14
 * @see DF-15.2
 * @see IF-3.2
 * @see IF-3.3
 * @see IF-3.4
 * @see IF-3.5
 * @see A-6 
 * @author Andrea Ubaldo Buscetto
 */
public class PrenotazioneRicorrente extends Prenotazione
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final UUID idSerie;
    private LocalDate dataTermine;
    private final Set<LocalDate> dateEscluse;

    /**
     * @brief Costruttore per una nuova serie ricorrente (genera un nuovo idSerie).
     * @param[in] aula Aula assegnata alla serie.
     * @param[in] docente Docente responsabile della serie.
     * @param[in] tipoAttivita Tipologia di attività svolta.
     * @param[in] denominazioneAttivita Dettagli aggiuntivi sull'attività.
     * @param[in] fasciaOraria Fascia oraria settimanale.
     * @param[in] dataInizio Data della prima occorrenza.
     * @param[in] dataTermine Data limite superiore (inclusa) della serie.
     * @pre Valgono le precondizioni di Prenotazione e dataTermine != null && dataTermine.isAfter(dataInizio) (DF-14, DF-15.2).
     * @post È creata una nuova serie ricorrente con nuovo id e nuovo idSerie univoci e insieme dateEscluse vuoto.
     * @throws IllegalArgumentException Se dataTermine == null || dataTermine < dataInizio.
     */
    public PrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio, LocalDate dataTermine) throws IllegalArgumentException //E' una scelta di stile dichiarare le eccezioni non controllate
    {
        super(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        if(dataTermine == null || !dataTermine.isAfter(dataInizio)) throw new IllegalArgumentException("Tutti gli argomenti (inclusa la data di termine) devono essere valorizzati. La data di termine deve seguire quella di inizio!");
        this.dataTermine = dataTermine;
        this.idSerie = UUID.randomUUID();
        this.dateEscluse = new HashSet<>();
    }

    /**
     * @brief Costruttore per creare una nuova versione di una serie mantenendo l'identità logica (idSerie).
     * @param[in] aula Aula assegnata alla serie.
     * @param[in] docente Docente responsabile della serie.
     * @param[in] tipoAttivita Tipologia di attività svolta.
     * @param[in] denominazioneAttivita Dettagli aggiuntivi sull'attività.
     * @param[in] fasciaOraria Fascia oraria settimanale.
     * @param[in] dataInizio Data di riferimento della cadenza settimanale.
     * @param[in] dataTermine Data di termine della versione.
     * @param[in] idSerie Identificativo logico comune alle versioni della stessa serie.
     * @pre Valgono le precondizioni di Prenotazione e dataTermine != null && dataTermine.isAfter(getDataInizio()) && idSerie != null. 
     * @post È creata una nuova versione con proprio id univoco, idSerie assegnato e insieme dateEscluse inizializzato.
     * @throws IllegalArgumentException Se dataTermine == null || dataTermine < dataInizio.
     */
    public PrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio, LocalDate dataTermine, UUID idSerie)
    {
        super(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        if(dataTermine == null || !dataTermine.isAfter(dataInizio) || idSerie == null) throw new IllegalArgumentException("Tutti gli argomenti devono essere valorizzati. La data di termine deve seguirequella di inizio!");
        this.dataTermine = dataTermine;
        this.idSerie = idSerie;
        this.dateEscluse = new HashSet<>();
    }

    public PrenotazioneRicorrente(UUID id, UUID idSerie, Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio, LocalDate dataTermine, Set<LocalDate> dateEscluse) 
    {
        super(id, aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        if(dataTermine == null || !dataTermine.isAfter(dataInizio) || idSerie == null) throw new IllegalArgumentException("Tutti gli argomenti devono essere valorizzati. La data di termine deve seguirequella di inizio!");
        this.dataTermine = dataTermine;
        this.idSerie = idSerie;
        this.dateEscluse = dateEscluse;
    }

    /*
    ===========================================
    Getter e Setter degli attributi della classe:
    ===========================================
    */
    /**
     * @brief Getter della data di termine della serie.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Data limite superiore (inclusa) della serie.
     */
    public LocalDate getDataTermine()
    {
        return this.dataTermine;
    }

    /**
     * @brief Getter dell'insieme delle date escluse dalla serie.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Insieme non modificabile dall'esterno (non necessariamente ordinato) delle date cancellate/escluse.
     */
    public Set<LocalDate> getDateEscluse()
    {
        return Collections.unmodifiableSet(dateEscluse);
    }

    /**
     * @brief Getter dell'identificativo di serie.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Identificativo di serie condiviso tra le versioni della serie.
     */
    public UUID getIdSerie()
    {
        return this.idSerie;
    }

    /**
     * @brief Aggiunge una data all'insieme delle occorrenze escluse dalla serie.
     * @param[in] dataEsclusa Data dell'occorrenza da escludere.
     * @pre dataEsclusa != null.
     * @post dataEsclusa è presente in dateEscluse.
     * @throws IllegalArgumentException Se dataEsclusa == null
     */
    public void addDataEsclusa(LocalDate dataEsclusa)
    {
        if(dataEsclusa != null) this.dateEscluse.add(dataEsclusa);
        else throw new IllegalArgumentException("La data esclusa deve essere valorizzata!");
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Indica se la prenotazione è ricorrente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true.
     */
    @Override
    public boolean isRicorrente()
    {
        return true;
    }

    /**
     * @brief Restituisce l'insieme (cronologicamente ordinato) delle date attive delle occorrenze.
     * Comprende le date settimanali da dataInizio a dataTermine inclusa, escludendo quelle in dateEscluse.
     * @pre getDataInizio() != null && dataTermine != null && dateEscluse != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Set ordinato delle date attive della serie: data_i = dataInizio + 7*k <= dataTermine : !dateEscluse.contains(d)
     */
    @Override
    public SortedSet<LocalDate> getDateOccorrenze()
    {
        SortedSet<LocalDate> occorrenze = new TreeSet<>();
        
        //Dalla data di inizio, salta di una settimana finché non raggiungi la data di termine
        for(int i = 0; !(this.getDataInizio().plusWeeks(i)).isAfter(this.getDataTermine()); i++)
        {
            occorrenze.add(this.getDataInizio().plusWeeks(i));
        }
        
        //Rimuovi le date escluse
        occorrenze.removeAll(dateEscluse);
        return occorrenze;
    }

    /**
     * @brief Determina lo stato della prenotazione intesa nel suo complesso.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre clock != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato complessivo della prenotazione.
     */
    @Override
    public StatoPrenotazione getStato(Clock clock) 
    {
        SortedSet<LocalDate> occorrenze = this.getDateOccorrenze();
        if(occorrenze.isEmpty()) throw new RuntimeException("Non ci sono occorrenze per la serie!"); //TODO: Da specializzare!
        
        //Leggi la prima e l'ultima occorrenza 
        PrenotazioneSingola primaOccorrenza = new PrenotazioneSingola(this.getAula(), this.getDocente(), this.getTipoAttivita(), this.getDenominazioneAttivita(), this.getFasciaOraria(), occorrenze.first());
        PrenotazioneSingola ultimaOccorrenza = new PrenotazioneSingola(this.getAula(), this.getDocente(), this.getTipoAttivita(), this.getDenominazioneAttivita(), this.getFasciaOraria(), occorrenze.last());
        
        if(primaOccorrenza.getStato(clock) == StatoPrenotazione.FUTURA) return StatoPrenotazione.FUTURA; //Se la prima occorrenza non è ancora passata
        else if(ultimaOccorrenza.getStato(clock) == StatoPrenotazione.PASSATA) return StatoPrenotazione.PASSATA; //Se l'ultima occorrenza è passata
        return StatoPrenotazione.IN_CORSO; 
    }

    /**
     * @brief Determina lo stato di una occorrenza specificandone la data.
     * @param[in] data Data dell'occorrenza da valutare.
     * @param[in] clock Orologio di riferimento per la valutazione temporale (NFC-04).
     * @pre data != null && clock != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Stato dell'occorrenza.
     * @throws IllegalArgumentException Se la data non è tra le occorrenze della prenotazione.
     */
    public StatoPrenotazione getStato(LocalDate data, Clock clock)
    {
        //Se la data non identifica alcuna occorrenza
        if(!this.getDateOccorrenze().contains(data)) throw new IllegalArgumentException("La data indicata non indica alcuna occorrenza della prenotazione");
        
        //Crea una prenotazione fantoccio sulla data indicata
        PrenotazioneSingola occorrenza = new PrenotazioneSingola(this.getAula(), this.getDocente(), this.getTipoAttivita(), this.getDenominazioneAttivita(), this.getFasciaOraria(), data);    
        
        return occorrenza.getStato(clock);
    }
    
    /**
     * @brief Verifica se la prenotazione corrente si sovrappone temporalmente (data e ora) con un'altra.
     * @param[in] otherPrenotazione Prenotazione con la quale verificare la sovrapposizione.
     * @pre otherPrenotazione != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se esiste almeno una data in comune tra le occorrenze delle due prenotazioni con fasce orarie sovrapposte (NFC-2, NFC-3); false altrimenti.
     */
    @Override
    public boolean siSovrappone(Prenotazione otherPrenotazione) 
    {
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
    
    /**
     * @brief Override della toString della super classe
     */
    @Override
    public String toString()
    {
        return super.toString() + "Id serie: " + this.getIdSerie().toString() + "\n" + "Data termine: " + this.getDataTermine().toString() + "\nDate escluse: " + this.dateEscluse.toString();
    }
}