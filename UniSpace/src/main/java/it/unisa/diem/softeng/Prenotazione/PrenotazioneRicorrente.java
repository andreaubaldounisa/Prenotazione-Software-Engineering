package it.unisa.diem.softeng.Prenotazione;

import Esterno.*;
import Esterno.Aula;
import Esterno.Docente;
import java.time.LocalDate;
import java.util.Set;
import java.util.SortedSet;
import java.util.UUID;

/**
 * @brief Specializzazione di Prenotazione: rappresenta una serie di prenotazioni con cadenza settimanale.
 * Ha occorrenze dalla dataInizio fino alla dataTermine inclusa; sono gestite le dateEscluse e l'identificativo
 * di serie idSerie per il versionamento delle modifiche (cfr. Glossario, DF-15.2, IF-3.2 - IF-3.4).
 * @invariant idSerie != null && dataTermine != null && dateEscluse != null && !dataTermine.isBefore(getDataInizio())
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
    private Set<LocalDate> dateEscluse;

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
     */
    public PrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio, LocalDate dataTermine)
    {
        super(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        this.idSerie = UUID.randomUUID();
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
     * @pre Valgono le precondizioni di Prenotazione e dataTermine != null && idSerie != null.
     * @post È creata una nuova versione con proprio id univoco, idSerie assegnato e insieme dateEscluse inizializzato.
     */
    public PrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipoAttivita, String denominazioneAttivita, FasciaOraria fasciaOraria, LocalDate dataInizio, LocalDate dataTermine, UUID idSerie)
    {
        super(aula, docente, tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
        this.idSerie = idSerie;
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
        
    }

    /**
     * @brief Getter dell'insieme delle date escluse dalla serie.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Insieme (non necessariamente ordinato) delle date cancellate/escluse.
     */
    public Set<LocalDate> getDateEscluse()
    {
        
    }

    /**
     * @brief Getter dell'identificativo di serie.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Identificativo di serie condiviso tra le versioni della serie.
     */
    public UUID getIdSerie()
    {
        
    }

    /**
     * @brief Aggiunge una data all'insieme delle occorrenze escluse dalla serie.
     * @param[in] dataEsclusa Data dell'occorrenza da escludere.
     * @pre dataEsclusa != null && getDateEscluse() != null.
     * @post dataEsclusa è presente in dateEscluse.
     */
    public void addDataEsclusa(LocalDate dataEsclusa)
    {
        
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
        
    }
}