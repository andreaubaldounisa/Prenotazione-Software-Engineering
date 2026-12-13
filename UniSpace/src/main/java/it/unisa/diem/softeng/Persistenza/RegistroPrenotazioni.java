package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.ControlloCompatibilitaPeriodo;
import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Filtri.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.Validazione.*;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @brief Gestisce centralmente le prenotazioni in memoria e coordina validazione, sovrapposizioni e persistenza.
 * Copre inserimento, modifica, cancellazione, ricerca, ordinamento e verifiche sulle entità collegate (cfr. IF-3.1 - IF-3.8, NFC-2, NFC-3, NFC-4, DF-12, A-5, A-6).
 * Ogni modifica è atomica: il registro in memoria cambia solo se il salvataggio va a buon fine.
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
public class RegistroPrenotazioni implements ControlloCompatibilitaPeriodo
{
    /** @brief Ordine cronologico: data di inizio, ora di inizio, ordine naturale (id). */
    private static final Comparator<Prenotazione> ORDINE_CRONOLOGICO =
            Comparator.comparing((Prenotazione p) -> p.getDataInizio())
                    .thenComparing(p -> p.getFasciaOraria().getOraInizio())
                    .thenComparing((a, b) -> a.compareTo(b));

    private Set<Prenotazione> registro;
    private final Validatore<Prenotazione> validatorePrenotazione;
    private final Archivio<Set<Prenotazione>> archivio;
    private final Clock clock;

    /**
     * @brief Inizializza il registro caricando le prenotazioni dall'archivio.
     * @param[in] validatorePrenotazione Validatore da applicare alle prenotazioni.
     * @param[in] archivio Componente per la persistenza.
     * @param[in] clock Orologio di riferimento per i controlli temporali.
     * @pre validatorePrenotazione != null && archivio != null && clock != null.
     * @post Il registro contiene le prenotazioni caricate (vuoto se l'archivio non ne ha).
     * @throws IllegalArgumentException Se le precondizioni non sono verificate.
     * @throws ArchivioException Se il caricamento fallisce.
     */
    public RegistroPrenotazioni(Validatore<Prenotazione> validatorePrenotazione,
            Archivio<Set<Prenotazione>> archivio, Clock clock) throws ArchivioException
    {
        if (validatorePrenotazione == null || archivio == null || clock == null)
            throw new IllegalArgumentException("Tutti gli argomenti devono essere valorizzati!");

        this.validatorePrenotazione = validatorePrenotazione;
        this.archivio = archivio;
        this.clock = clock;

        Set<Prenotazione> caricate = archivio.carica();
        this.registro = (caricate == null) ? new HashSet<>() : caricate;
    }

    /*
    ===========================================
    Inserimento e modifica
    ===========================================
    */
    /**
     * @brief Valida, verifica i conflitti e aggiunge una nuova prenotazione (IF-3.1, IF-3.2, A-6).
     * @param[in] p Nuova prenotazione.
     * @pre p != null.
     * @post In caso di successo p è nel registro e nell'archivio; altrimenti entrambi restano invariati.
     * @throws ValidazioneException Se i dati non sono validi.
     * @throws SovrapposizioneException Se esistono conflitti di aula o docente.
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void aggiungiPrenotazione(Prenotazione p)
            throws ValidazioneException, SovrapposizioneException, ArchivioException
    {
        if (p == null) throw new IllegalArgumentException("La prenotazione da aggiungere non può essere nulla!");

        validatorePrenotazione.valida(p);
        verificaConflitti(p, null);

        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        prossimoStato.add(p);
        salvaStato(prossimoStato);
    }

    /**
     * @brief Modifica una prenotazione presente nel registro (IF-3.3).
     * La modifica riguarda solo le occorrenze non ancora iniziate. Per una serie già iniziata conserva
     * l'originale come storico (occorrenze passate o in corso) e registra una nuova versione con stesso
     * idSerie e stessa dataInizio, per mantenere la cadenza. Le esclusioni manuali sono preservate.
     * @param[in] pAggiornata Nuova configurazione.
     * @param[in] pOriginale Prenotazione da modificare.
     * @pre pAggiornata != null && pOriginale != null && pOriginale è nel registro &&
     *      le due prenotazioni sono dello stesso tipo (la ricorrenza non è modificabile).
     * @post In caso di successo registro e archivio sono aggiornati; altrimenti restano invariati.
     * @throws ValidazioneException Se la nuova versione non è valida.
     * @throws SovrapposizioneException Se la modifica genera sovrapposizioni.
     * @throws PrenotazionePassataException Se pOriginale è passata.
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void modifica(Prenotazione pAggiornata, Prenotazione pOriginale)
            throws ValidazioneException, SovrapposizioneException, PrenotazionePassataException, ArchivioException
    {
        if (pAggiornata == null || pOriginale == null)
            throw new IllegalArgumentException("Le prenotazioni non possono essere nulle!");
        verificaPresenza(pOriginale);
        if (pAggiornata.isRicorrente() != pOriginale.isRicorrente())
            throw new IllegalArgumentException("La ricorrenza di una prenotazione non è modificabile!");
        if (pOriginale.getStato(clock) == StatoPrenotazione.PASSATA)
            throw new PrenotazionePassataException("Impossibile modificare una prenotazione già passata!");

        Prenotazione nuova = pAggiornata;
        PrenotazioneRicorrente storico = null;

        if (pOriginale.isRicorrente()) //Se la prenotazione è ricorrente
        {
            PrenotazioneRicorrente originale = (PrenotazioneRicorrente) pOriginale;
            PrenotazioneRicorrente aggiornata = (PrenotazioneRicorrente) pAggiornata;
            boolean iniziata = originale.getStato(clock) != StatoPrenotazione.FUTURA;

            Set<LocalDate> escluse = new HashSet<>(originale.getDateEscluse());
            LocalDate inizio = aggiornata.getDataInizio();
            if (iniziata)
            {
                storico = storicizza(originale);
                inizio = originale.getDataInizio();
                for (LocalDate d : originale.getDateOccorrenze())
                {
                    if (!isFutura(originale, d)) escluse.add(d); //Aggiungi alle date escluse quelle passate
                }
                //Date future secondo il nuovo orario ma già trascorse nella cadenza: non vanno ricreate
                LocalDate oggi = LocalDate.now(clock);
                for (LocalDate d = inizio; !d.isAfter(oggi); d = d.plusWeeks(1))
                {
                    if (!d.atTime(aggiornata.getFasciaOraria().getOraInizio()).isAfter(LocalDateTime.now(clock)))
                        escluse.add(d);
                }
            }
            if (!aggiornata.getDataTermine().isAfter(inizio))
                throw new PrenotazioneNonValidaException("La data di termine deve essere successiva a quella di inizio!");

            //La versione storica conserva l'id originale: la nuova ne riceve uno diverso
            UUID id = iniziata ? UUID.randomUUID() : originale.getId();
            nuova = new PrenotazioneRicorrente(id, originale.getIdSerie(), aggiornata.getAula(), aggiornata.getDocente(),
                    aggiornata.getTipoAttivita(), aggiornata.getDenominazioneAttivita(), aggiornata.getFasciaOraria(),
                    inizio, aggiornata.getDataTermine(), escluse);
        }

        validatorePrenotazione.valida(nuova);
        verificaConflitti(nuova, pOriginale);

        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        prossimoStato.remove(pOriginale);
        if (storico != null) prossimoStato.add(storico);
        prossimoStato.add(nuova);
        salvaStato(prossimoStato);
    }

    /*
    ===========================================
    Cancellazione
    ===========================================
    */
    /**
     * @brief Rimuove una prenotazione singola (IF-3.4).
     * @param[in] p Prenotazione da rimuovere.
     * @pre p != null && p è nel registro.
     * @post In caso di successo p non è più nel registro; altrimenti registro e archivio restano invariati.
     * @throws PrenotazionePassataException Se la prenotazione è passata.
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void rimuoviPrenotazioneSingola(PrenotazioneSingola p)
            throws PrenotazionePassataException, ArchivioException
    {
        verificaPresenza(p);
        if (p.getStato(clock) == StatoPrenotazione.PASSATA)
            throw new PrenotazionePassataException("Impossibile rimuovere una prenotazione già passata!");

        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        prossimoStato.remove(p);
        salvaStato(prossimoStato);
    }

    /**
     * @brief Rimuove una singola occorrenza di una serie, aggiungendola alle date escluse (IF-3.4).
     * Se non restano occorrenze, la serie viene eliminata.
     * @param[in] p Serie ricorrente.
     * @param[in] dataOccorrenza Data dell'occorrenza da rimuovere.
     * @pre p != null && dataOccorrenza != null && p è nel registro && dataOccorrenza è un'occorrenza di p.
     * @post In caso di successo la data è esclusa; altrimenti registro e archivio restano invariati.
     * @throws PrenotazionePassataException Se l'occorrenza è passata.
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void rimuoviPrenotazioneOccorrenza(PrenotazioneRicorrente p, LocalDate dataOccorrenza)
            throws PrenotazionePassataException, ArchivioException
    {
        verificaPresenza(p);
        if (dataOccorrenza == null || !p.getDateOccorrenze().contains(dataOccorrenza))
            throw new IllegalArgumentException("La data indicata non è un'occorrenza della serie!");
        if (isPassata(p, dataOccorrenza))
            throw new PrenotazionePassataException("Impossibile rimuovere un'occorrenza già passata!");

        Set<LocalDate> escluse = new HashSet<>(p.getDateEscluse());
        escluse.add(dataOccorrenza);
        PrenotazioneRicorrente aggiornata = conEscluse(p, escluse);

        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        prossimoStato.remove(p);
        if (!aggiornata.getDateOccorrenze().isEmpty()) prossimoStato.add(aggiornata);
        salvaStato(prossimoStato);
    }

    /**
     * @brief Rimuove le occorrenze future o in corso di una serie, preservando quelle passate (IF-3.5).
     * @param[in] p Serie ricorrente.
     * @pre p != null && p è nel registro.
     * @post Restano solo le occorrenze passate (se non ce ne sono la serie è eliminata).
     * @throws ArchivioException Se il salvataggio fallisce.
     */
    public void rimuoviOccorrenzeNonPassate(PrenotazioneRicorrente p) throws ArchivioException
    {
        verificaPresenza(p);

        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        prossimoStato.remove(p);
        if (haOccorrenzePassate(p))
        {
            Set<LocalDate> escluse = new HashSet<>(p.getDateEscluse());
            for (LocalDate d : p.getDateOccorrenze())
            {
                if (!isPassata(p, d)) escluse.add(d);
            }
            prossimoStato.add(conEscluse(p, escluse));
        }
        salvaStato(prossimoStato);
    }

    /*
    ===========================================
    Visualizzazione e ricerca
    ===========================================
    */
    /**
     * @brief Restituisce le prenotazioni in ordine cronologico (IF-3.6, UI-3).
     * @post Il registro non viene modificato.
     * @return Nuova lista ordinata.
     */
    public List<Prenotazione> getElencoPrenotazioniOrdinate()
    {
        List<Prenotazione> lista = new ArrayList<>(registro);
        lista.sort(ORDINE_CRONOLOGICO);
        return lista;
    }

    /**
     * @brief Restituisce, in ordine cronologico, le prenotazioni che soddisfano il filtro (IF-3.7, IF-3.8).
     * @param[in] filtro Criterio di ricerca.
     * @pre filtro != null.
     * @post Il registro non viene modificato.
     * @return Nuova lista, vuota se nessuna prenotazione soddisfa il filtro.
     */
    public List<Prenotazione> cerca(Filtrabile filtro)
    {
        if (filtro == null) throw new IllegalArgumentException("Il filtro non può essere nullo!");

        List<Prenotazione> lista = new ArrayList<>();
        for (Prenotazione p : registro)
        {
            if (filtro.checkFilter(p)) lista.add(p);
        }
        lista.sort(ORDINE_CRONOLOGICO);
        return lista;
    }

    /*
    ===========================================
    Verifiche su aula, docente e periodo accademico
    ===========================================
    */
    /**
     * @brief Verifica se l'aula ha prenotazioni future o in corso (DF-12, A-5).
     * @param[in] aula Aula da controllare.
     * @pre aula != null.
     * @return true se esistono prenotazioni attive per l'aula.
     */
    public boolean haPrenotazioniAttivePerAula(Aula aula)
    {
        if (aula == null) throw new IllegalArgumentException("L'aula non può essere nulla!");

        return registro.stream()
                .anyMatch(p -> p.getAula().equals(aula) && p.getStato(clock) != StatoPrenotazione.PASSATA);
    }

    /**
     * @brief Verifica se il docente ha prenotazioni future o in corso (DF-12, A-5).
     * @param[in] docente Docente da controllare.
     * @pre docente != null.
     * @return true se esistono prenotazioni attive per il docente.
     */
    public boolean haPrenotazioniAttivePerDocente(Docente docente)
    {
        if (docente == null) throw new IllegalArgumentException("Il docente non può essere nullo!");

        return registro.stream()
                .anyMatch(p -> p.getDocente().equals(docente) && p.getStato(clock) != StatoPrenotazione.PASSATA);
    }

    /**
     * @brief Controlla che un nuovo periodo accademico sia compatibile con le prenotazioni (IF-4.1 b).
     * @param[in] inizio Inizio del periodo.
     * @param[in] fine Fine del periodo.
     * @param[in] festivita Date festive del periodo.
     * @pre inizio != null && fine != null && !fine.isBefore(inizio) && festivita != null.
     * @return true se nessuna occorrenza non passata cade fuori dal periodo o in una festività.
     */
    @Override
    public boolean isCompatibile(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita)
    {
        if (inizio == null || fine == null || fine.isBefore(inizio) || festivita == null)
            throw new IllegalArgumentException("Periodo non valido!");

        for (Prenotazione p : registro)
        {
            for (LocalDate d : p.getDateOccorrenze())
            {
                if ((d.isBefore(inizio) || d.isAfter(fine) || festivita.contains(d)) && !isPassata(p, d)) return false;
            }
        }
        return true;
    }

    /*
    ===========================================
    Allineamento con aule e docenti
    ===========================================
    */
    /**
     * @brief Elimina le prenotazioni di un'aula che viene cancellata (IF-1.3, A-5).
     * @pre aula != null && !haPrenotazioniAttivePerAula(aula).
     * @throws ArchivioException Se il salvataggio fallisce; il registro resta invariato.
     */
    public void rimuoviPrenotazioniPerAula(Aula aula) throws ArchivioException
    {
        if (haPrenotazioniAttivePerAula(aula)) throw new IllegalStateException("L'aula ha prenotazioni attive!");
        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        if (prossimoStato.removeIf(p -> p.getAula().equals(aula))) salvaStato(prossimoStato);
    }

    /**
     * @brief Elimina le prenotazioni passate di un docente che viene cancellato.
     * @pre docente != null && !haPrenotazioniAttivePerDocente(docente).
     * @throws ArchivioException Se il salvataggio fallisce; il registro resta invariato.
     */
    public void rimuoviPrenotazioniPerDocente(Docente docente) throws ArchivioException
    {
        if (haPrenotazioniAttivePerDocente(docente)) throw new IllegalStateException("Il docente ha prenotazioni attive!");
        Set<Prenotazione> prossimoStato = new HashSet<>(registro);
        if (prossimoStato.removeIf(p -> p.getDocente().equals(docente))) salvaStato(prossimoStato);
    }
    
    /*
    ===========================================
    Metodi di supporto
    ===========================================
    */
    /** @brief Salva il nuovo stato e solo dopo lo rende effettivo in memoria (NFC-16, NFC-17). */
    private void salvaStato(Set<Prenotazione> prossimoStato) throws ArchivioException
    {
        archivio.salva(prossimoStato);
        registro = prossimoStato;
    }

    private void verificaPresenza(Prenotazione p)
    {
        if (p == null || !registro.contains(p))
            throw new IllegalArgumentException("La prenotazione non è presente nel registro!");
    }

    /** @brief Solleva un'eccezione se candidata condivide aula o docente in fasce sovrapposte (NFC-2, NFC-3). */
    private void verificaConflitti(Prenotazione candidata, Prenotazione daIgnorare) throws SovrapposizioneException
    {
        for (Prenotazione p : registro)
        {
            if (!p.equals(daIgnorare) && candidata.siSovrappone(p))
                throw new SovrapposizioneException("Impossibile completare l'operazione: "
                        + "si verificherebbe una sovrapposizione con: " + p);
        }
    }

    private boolean isPassata(Prenotazione p, LocalDate data)
    {
        return p.getStato(data, clock) == StatoPrenotazione.PASSATA;
    }

    private boolean isFutura(Prenotazione p, LocalDate data)
    {
        return p.getStato(data, clock) == StatoPrenotazione.FUTURA;
    }

    private boolean haOccorrenzePassate(PrenotazioneRicorrente p)
    {
        for (LocalDate d : p.getDateOccorrenze())
        {
            if (isPassata(p, d)) return true;
        }
        return false;
    }

    /** @brief Versione storica della serie: restano le occorrenze già iniziate (passate o in corso). */
    private PrenotazioneRicorrente storicizza(PrenotazioneRicorrente p)
    {
        Set<LocalDate> escluse = new HashSet<>(p.getDateEscluse());
        for (LocalDate d : p.getDateOccorrenze())
        {
            if (isFutura(p, d)) escluse.add(d);
        }
        return conEscluse(p, escluse);
    }

    /** @brief Copia della serie, con stesso id e idSerie, e le date escluse indicate. */
    private PrenotazioneRicorrente conEscluse(PrenotazioneRicorrente p, Set<LocalDate> escluse)
    {
        return new PrenotazioneRicorrente(p.getId(), p.getIdSerie(), p.getAula(), p.getDocente(), p.getTipoAttivita(),
                p.getDenominazioneAttivita(), p.getFasciaOraria(), p.getDataInizio(), p.getDataTermine(), escluse);
    }
}
