package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Eccezioni.SovrapposizioneException;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Filtri.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.Validazione.*;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @brief Gestisce centralmente le prenotazioni in memoria e coordina validazione, sovrapposizioni e persistenza.
 * Copre inserimento, modifica, cancellazione, ricerca, ordinamento e verifiche sulle entità collegate (cfr. IF-3.1 - IF-3.8, NFC-2, NFC-3, NFC-4, DF-12, A-5, A-6).
 * @invariant registro != null && validatorePrenotazione != null && archivio != null && clock != null
 * @see IF-3.1
 * @see IF-3.2
 * @see IF-3.3
 * @see IF-3.4
 * @see IF-3.5
 * @see IF-3.6
 * @see IF-3.7
 * @see IF-3.8
 * @see IF-4.1
 * @see NFC-2
 * @see NFC-3
 * @see NFC-4
 * @see NFC-11
 * @see NFC-16
 * @see NFC-17
 * @see DF-12
 * @see DF-16
 * @see A-4
 * @see A-5
 * @see A-6
 * @see UI-3
 * @author Andrea Ubaldo Buscetto
 */
public class RegistroPrenotazioni
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private Set<Prenotazione> registro;
    private final Validatore<Prenotazione> validatorePrenotazione;
    private final Archivio<Set<Prenotazione>> archivio;
    private final Clock clock;

    /**
     * @brief Costruttore con parametri per inizializzare il registro delle prenotazioni.
     * @param[in] validatorePrenotazione Validatore da applicare alle prenotazioni.
     * @param[in] archivio Componente per la persistenza su archivio.
     * @param[in] clock Orologio di riferimento per i controlli temporali.
     * @pre validatorePrenotazione != null && archivio != null && clock != null.
     * @post L'istanza è inizializzata con validatore, archivio e clock indicati e con il registro caricato/pronto.
     * @throws IllegalArgumentException Se le precondizioni non sono verificate.
     * @throws ArchivioException In caso di eccezioni operando con l'archivio.
     */
    public RegistroPrenotazioni(Validatore<Prenotazione> validatorePrenotazione, ArchivioPrenotazioniFile archivio, Clock clock) throws ArchivioException
    {
        if(validatorePrenotazione == null | archivio == null || clock == null) throw new IllegalArgumentException("Tutti gli "
                + "argomenti devono essere valorizzati!");
        
        this.validatorePrenotazione = validatorePrenotazione;
        this.archivio = archivio;
        this.clock = clock;
        
        this.registro = this.archivio.carica();
        if(this.registro == null) this.registro = new HashSet<>();
    }

    /*
    ===========================================
    Inserimento e modifica:
    ===========================================
    */
    /**
     * @brief Valida, verifica i conflitti e aggiunge una nuova prenotazione al registro.
     * In caso di conflitto anche su una sola occorrenza, l'intera operazione viene rifiutata (A-6, IF-3.1, IF-3.2).
     * @param[in] p Nuova prenotazione da aggiungere.
     * @pre p != null && validatorePrenotazione != null && archivio != null.
     * @post In caso di successo, p è presente in registro e salvata su archivio (NFC-16); in caso di errore o conflitto, registro e archivio restano invariati (A-6, NFC-2, NFC-3, NFC-17).
     * @throws ValidazioneException Se i dati della prenotazione non sono validi.
     * @throws SovrapposizioneException Se esistono conflitti di aula o docente.
     * @throws ArchivioException Se il salvataggio in archivio fallisce.
     */
    public void aggiungiPrenotazione(Prenotazione p) throws ValidazioneException, SovrapposizioneException
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione da aggiungere deve essere != null!");

        //Verifica la correttezza della prenotazione
        validatorePrenotazione.valida(p);

        //Verifica le sovrapposizioni
        verificaConflitti(p, null);
        
        //Aggiungi la prenotazione al registro e salva su file
        this.registro.add(p);
        try 
        {
            this.archivio.salva(registro);
        }
        catch (ArchivioException ex) 
        {
            System.err.println(ex);
            this.registro.remove(p);
        }
    }

    /**
     * @brief Modifica una prenotazione già presente nel registro.
     * Ignora pOriginale nel controllo conflitti (IF-3.3). Per una serie ricorrente già iniziata,
     * conserva la versione originale come storico escludendo le occorrenze future/in corso e registra
     * una nuova versione con stesso idSerie e stessa dataInizio (per mantenere la cadenza settimanale),
     * escludendo le occorrenze passate e preservando le esclusioni manuali già presenti.
     * @param[in] pAggiornata Nuova configurazione della prenotazione.
     * @param[in] pOriginale Prenotazione originale da modificare.
     * @pre pAggiornata != null && pOriginale != null && pOriginale è presente in registro.
     * @post In caso di successo, le occorrenze ammesse (o le occorrenze future/in corso per serie già iniziate) sono aggiornate in registro e salvate su archivio (IF-3.3, NFC-16); in caso di prenotazione passata, non validità, conflitto o errore di salvataggio, registro e archivio restano invariati.
     * @throws ValidazioneException Se pAggiornata non supera la validazione.
     * @throws SovrapposizioneException Se la modifica genera sovrapposizioni.
     * @throws PrenotazionePassataException Se si tenta di modificare una prenotazione già passata.
     * @throws ArchivioException Se il salvataggio in archivio fallisce.
     */
    public void modifica(Prenotazione pAggiornata, Prenotazione pOriginale) throws ValidazioneException, SovrapposizioneException, PrenotazionePassataException, ArchivioException
    {
        if (pAggiornata == null || pOriginale == null) throw new IllegalArgumentException("Le prenotazioni non possono essere "
                + "nulle!");
        if (!this.registro.contains(pOriginale)) throw new IllegalArgumentException("La prenotazione originale non è presente "
                + "nel registro!");
        
        if (pOriginale.getStato(clock) == StatoPrenotazione.PASSATA) throw new PrenotazionePassataException("Impossibile "
                + "modificare una prenotazione già passata!");
        
        validatorePrenotazione.valida(pAggiornata);
        verificaConflitti(pAggiornata, pOriginale);
        
    }

    /*
    ===========================================
    Cancellazione:
    ===========================================
    */
    /**
     * @brief Rimuove una prenotazione singola dall'archivio e dal registro.
     * @param[in] p Prenotazione singola da rimuovere.
     * @pre p != null && p è presente in registro.
     * @post In caso di successo, p non è più presente in registro e l'archivio è aggiornato (IF-3.4, NFC-16); se p è passata solleva PrenotazionePassataException lasciando invariati registro e archivio.
     * @throws PrenotazionePassataException Se la prenotazione è già passata.
     * @throws ArchivioException Se l'aggiornamento dell'archivio fallisce.
     */
    public void rimuoviPrenotazioneSingola(Prenotazione p) throws PrenotazionePassataException, ArchivioException
    {
        if (p == null) throw new IllegalArgumentException("La prenotazione non può essere nulla!");
        
        if (!this.registro.contains(p)) throw new IllegalArgumentException("La prenotazione non è presente nel registro!");
        
        if (p.getStato(clock) == StatoPrenotazione.PASSATA) throw new PrenotazionePassataException("Impossibile "
                + "rimuovere una prenotazione già passata!");
        
        this.registro.remove(p);
        try 
        {
            this.archivio.salva(registro);
        }
        catch (ArchivioException ex) 
        {
            System.err.println(ex);
            this.registro.add(p);
        }
    }

    /**
     * @brief Rimuove l'occorrenza associata alla prenotazione nella data indicata aggiungendola alle date escluse.
     * @param[in] p Prenotazione su cui rimuovere l'occorrenza.
     * @param[in] dataOccorrenza Data dell'occorrenza da rimuovere.
     * @pre p != null && data != null && p è presente in registro.
     * @post In caso di successo, data è esclusa dalla serie e l'archivio è aggiornato (IF-3.4, NFC-16); se l'occorrenza è già passata solleva PrenotazionePassataException lasciando invariati registro e archivio.
     * @throws PrenotazionePassataException Se l'occorrenza è già passata.
     * @throws ArchivioException Se l'aggiornamento dell'archivio fallisce.
     */
    public void rimuoviPrenotazioneOccorrenza(PrenotazioneRicorrente p, LocalDate dataOccorrenza) throws PrenotazionePassataException, ArchivioException
    {
        if (p == null || dataOccorrenza == null) throw new IllegalArgumentException("Prenotazione e data "
                + "non possono essere nulle!");
        
        if (!this.registro.contains(p)) throw new IllegalArgumentException("La prenotazione non è presente nel registro!");
        
        if(p.getStato(dataOccorrenza, clock) == StatoPrenotazione.PASSATA) throw new PrenotazionePassataException("Impossibile rimuovere un'occorrenza già passata!");

        Set<Prenotazione> prossimoStato = new HashSet<>(this.registro);
        prossimoStato.remove(p);

        if (p instanceof PrenotazioneRicorrente)
        {
            Set<LocalDate> nuoveEscluse = new HashSet<>(p.getDateEscluse());
            nuoveEscluse.add(dataOccorrenza);
            prossimoStato.add(copiaRicorrenteConDateEscluse(
                    p,
                    p.getId(),
                    p.getIdSerie(),
                    p.getDataInizio(),
                    p.getDataTermine(),
                    nuoveEscluse
            ));
        }

        salvaStato(prossimoStato);   
    }

    /**
     * @brief Rimuove tutte le occorrenze future o in corso della serie ricorrente, preservando quelle passate (cfr. IF-3.4 e IF-3.5).
     * @param[in] p Serie ricorrente da aggiornare.
     * @pre p != null && p è presente in registro.
     * @post Tutte le occorrenze non passate (future o in corso rispetto a clock) di p sono rimosse, le occorrenze passate restano invariate e l'archivio è salvato (IF-3.5, NFC-4, NFC-16).
     * @throws ArchivioException Se l'aggiornamento dell'archivio fallisce.
     */
    public void rimuoviOccorrenzeNonPassate(PrenotazioneRicorrente p) throws ArchivioException
    {
        
    }

    /*
    ===========================================
    Visualizzazione, ricerca e controllo conflitti:
    ===========================================
    */
    /**
     * @brief Restituisce l'elenco delle prenotazioni ordinate cronologicamente.
     * @pre registro != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return Lista ordinata cronologicamente delle prenotazioni registrate in archivio (cfr. IF-3.6, UI-3).
     */
    public List<Prenotazione> getElencoPrenotazioniOrdinate()
    {
        List<Prenotazione> prenotazioni = new LinkedList<>();
        
        prenotazioni.addAll(this.registro);
        
        //Ordina
        prenotazioni.sort(new Comparator<Prenotazione>(){
           @Override
           public int compare(Prenotazione a, Prenotazione b)
           {
               if(a.getDataInizio().equals(b.getDataInizio()))
               {
                   if(a.getFasciaOraria().equals(b.getFasciaOraria()))
                   {
                       return a.compareTo(b); //Se hanno stessa data di inizio e stessa fascia oraria ->
                        //Rimanda al confronto per id
                   }
                   
                   return a.getFasciaOraria().getOraInizio().compareTo(b.getFasciaOraria().getOraInizio()); //Se hanno stessa data di inizio ma diversa fascia 
                    //oraria -> rimanda al confronto per fascia oraria
               }
               return a.getDataInizio().compareTo(b.getDataInizio()); //Se hanno diverse date di inizio -> Rimanda al confronto per date di inizio
           }
        });
        
        return prenotazioni;
    }

    /**
     * @brief Cerca e restituisce le prenotazioni che soddisfano il filtro specificato.
     * @param[in] filtro Criterio di ricerca.
     * @pre filtro != null && registro != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return Lista delle prenotazioni che verificano il filtro (cfr. IF-3.7, IF-3.8).
     */
    public List<Prenotazione> cerca(Filtrabile filtro)
    {
        if (filtro == null) throw new IllegalArgumentException("Il filtro non può essere nullo!");
        
        List<Prenotazione> lista = new LinkedList<>();
        
        for(Prenotazione p : this.registro)
        {
            if(filtro.checkFilter(p)) lista.add(p);
        }
        
        return lista;
    }

    /**
     * @brief Verifica se la prenotazione candidata è in conflitto con altre prenotazioni nel registro.
     * Controlla sovrapposizione temporale (escludendo fasce adiacenti) per stessa aula (NFC-2) o
     * stesso docente (NFC-3), ignorando l'eventuale prenotazione/occorrenza indicata in daIgnorare.
     * @param[in] candidata Prenotazione nuova o modificata da verificare.
     * @param[in] daIgnorare Prenotazione da escludere dal confronto (può essere null).
     * @pre candidata != null && registro != null.
     * @post Se esiste una prenotazione (diversa da daIgnorare o non già esclusa in modifica) che condivide aula o docente con candidata in una data con fasce orarie sovrapposte, solleva SovrapposizioneException; altrimenti termina regolarmente senza modificare registro.
     * @throws SovrapposizioneException Se viene rilevato almeno un conflitto.
     */
    private void verificaConflitti(Prenotazione candidata, Prenotazione daIgnorare) throws SovrapposizioneException
    {
        for (Prenotazione prenotazione : this.registro)
        {
            if (daIgnorare != null && prenotazione.equals(daIgnorare))
            {
                continue;
            }
            if (candidata.siSovrappone(prenotazione))
            {
                throw new SovrapposizioneException("Impossibile completare l'operazione: "
                        + "si verificherebbe una sovrapposizione con: " + prenotazione.toString());
            }
        }   
    }

    /*
    ===========================================
    Verifiche su aula, docente e periodo accademico:
    ===========================================
    */
    /**
     * @brief Verifica se esistono prenotazioni future o in corso associate all'aula indicata.
     * @param[in] aula Aula da controllare (cfr. DF-12, A-5).
     * @pre aula != null && registro != null && clock != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return true se esistono prenotazioni attive per l'aula; false altrimenti.
     */
    public boolean haPrenotazioniAttivePerAula(Aula aula)
    {
        
    }

    /**
     * @brief Verifica se esistono prenotazioni future o in corso associate al docente indicato.
     * @param[in] docente Docente da controllare (rif. DF-12, A-5).
     * @pre docente != null && registro != null && clock != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return true se esistono prenotazioni attive per il docente; false altrimenti.
     */
    public boolean haPrenotazioniAttivePerDocente(Docente docente)
    {
        
    }

    /**
     * @brief Verifica se esistono prenotazioni non passate che ricadono al di fuori del periodo indicato.
     * @param[in] inizio Data di inizio del periodo accademico.
     * @param[in] fine Data di fine del periodo accademico.
     * @pre inizio != null && fine != null && !fine.isBefore(inizio) && registro != null && clock != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return true se esistono prenotazioni non passate fuori dal periodo; false altrimenti.
     */
    public boolean haPrenotazioniNonPassateFuoriPeriodo(LocalDate inizio, LocalDate fine)
    {
        
    }
}