package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Esterno.ArchivioAule;
import it.unisa.diem.softeng.Esterno.ArchivioDocenti;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.SupportoFile;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @brief Implementa le operazioni di persistenza delle prenotazioni su file (cfr. DF-17).
 * Garantisce salvataggio immediato (NFC-16), assenza di effetti parziali in caso di errore (NFC-17),
 * copia di sicurezza del file precedente (NFC-20) e codifica UTF-8 (NFC-21).
 * @invariant fileArchivio != null && archivioAule != null && archivioDocenti != null
 * @see DF-17
 * @see NFC-14
 * @see NFC-16
 * @see NFC-17
 * @see NFC-19
 * @see NFC-20
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioPrenotazioniFile implements Archivio<Set<Prenotazione>>
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final File fileArchivio;
    private final ArchivioAule archivioAule;
    private final ArchivioDocenti archivioDocenti;
    
    /**
     * @brief Costruttore con parametri per inizializzare l'archivio su file.
     * @param[in] fileArchivio File utilizzato per la memorizzazione delle prenotazioni.
     * @param[in] archivioAule Archivio di riferimento per le aule.
     * @param[in] archivioDocenti Archivio di riferimento per i docenti.
     * @pre fileArchivio != null && archivioAule != null && archivioDocenti != null.
     * @post L'istanza è inizializzata con il file e gli archivi di riferimento indicati.
     * @throws IllegalArgumentException Se le precondizioni non sono verificate.
     */
    public ArchivioPrenotazioniFile(File fileArchivio, ArchivioAule archivioAule, ArchivioDocenti archivioDocenti) throws IllegalArgumentException
    {
        if(fileArchivio == null || archivioAule == null || archivioDocenti == null) throw new IllegalArgumentException("Tutti i campi in input devono essere valorizzati!");
        this.fileArchivio = fileArchivio;
        this.archivioAule = archivioAule;
        this.archivioDocenti = archivioDocenti;
    }

    /*
    ===========================================
    Input/Output:
    ===========================================
    */
    /**
     * @brief Memorizza su file l'insieme delle prenotazioni in codifica UTF-8.
     * @param[in] dati Insieme delle prenotazioni da salvare.
     * @pre dati != null && gli elementi dei dati != null.
     * @post Se l'operazione ha successo, il file è aggiornato e non vi sono effetti parziali; se fallisce, il file sul disco resta invariato e viene sollevata ArchivioException (NFC-17, NFC-21).
     * @throws ArchivioException Se si verifica un errore di scrittura o I/O.
     * @throws IllegalArgumentException Se le precondizioni non sono soddisfatte.ù
     * 
     */
    @Override
    public void salva(Set<Prenotazione> dati) throws ArchivioException, IllegalArgumentException
    {
        if(dati == null) throw new IllegalArgumentException("L'argomento deve essere valorizzato!");
        
        List<String> righe = new ArrayList<>(); //Righe da salvare su file
        righe.add(String.valueOf(dati.size())); //Numero di elementi da salvare
        
        for(Prenotazione p : dati) rigaPrenotazione(p, righe);
        
        SupportoFile.scriviInSicurezza(fileArchivio, righe);
    }
    
    /**
     * @brief Restituisce il contenuto da scrivere in una riga sul file.
     * Per le prenotazioni singole il campo Data termine non viene compilato; per quelle ricorrent si
     * @param p Prenotazione della quale leggere le informazioni per salvarle su file
     * @return Stringa da scrivere su file
     */
    private void rigaPrenotazione(Prenotazione p, List<String> righe) 
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione deve essere valorizzata!");
        
        righe.add(p.getId().toString());
        righe.add(p.getAula().getCodice());
        righe.add(p.getDocente().getEmail());
        righe.add(p.getTipoAttivita().toString());
        righe.add(p.getDenominazioneAttivita());
        righe.add(p.getFasciaOraria().toString());
        righe.add(p.getDataInizio().toString());
        if (p.getClass() == PrenotazioneRicorrente.class) 
        {
            righe.add(((PrenotazioneRicorrente)p).getDataTermine().toString());
            righe.add(((PrenotazioneRicorrente)p).getIdSerie().toString());
            righe.add(((PrenotazioneRicorrente)p).getDateEscluse().stream().map(LocalDate::toString).collect(Collectors.joining(",")));
        }
        else
        {
            righe.add("");
            righe.add("");
            righe.add("");
        }
    }
    
    /**
     * @brief Ricostruisce e restituisce l'insieme delle prenotazioni salvate su file.
     * @pre this.fileArchivio != null && this.archivioAule != null && this.archivioDocenti != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return Insieme delle prenotazioni caricate (o una lista vuota se è il primo accesso al sistema).
     * @throws ArchivioException Se si verifica un errore di lettura, incoerenza o parsing del file.
     */
    @Override
    public Set<Prenotazione> carica() throws ArchivioException
    {
        Set<Prenotazione> prenotazioni = new HashSet<>();
        
        if(!this.fileArchivio.exists()) return prenotazioni; //Se non c'è ancora un file di archivio

        List<String> righe = SupportoFile.leggi(fileArchivio);
        if (righe.isEmpty()) throw new ArchivioException("Il file è vuoto!");
        
        int numeroElementi = 0;
        try
        {
            numeroElementi = Integer.parseInt(righe.get(0).trim());
        }
        catch(NumberFormatException ex)
        {
            throw new ArchivioException("Il formato del file d'archivio non è coerente con quanto stabilito!");
        }
        
        if(numeroElementi < 0) throw new ArchivioException("Numero degli elementi non conforme con quanto atteso!");
            
        UUID id = null;
        String Codiceaula = null;
        String Emaildocente = null;
        TipoAttivita tipoAttivita = null;
        String denominazioneAttivita = null;
        FasciaOraria fasciaOraria = null;
        LocalDate dataInizio = null;
        LocalDate dataTermine = null;
        UUID idSerie = null;
        Set<LocalDate> dateEscluse = null;

        String orari[];
        
        int idx = 1;
        for(int n = 0; n < numeroElementi; n++) //Analizza tutte le righe del file
        {
            try {id = UUID.fromString(righe.get(idx).trim());}
            catch(IllegalArgumentException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: id!");}
            
            Codiceaula = righe.get(idx+1).trim();
            Emaildocente = righe.get(idx+2).trim();
            try{tipoAttivita = TipoAttivita.valueOf(righe.get(idx+3).trim());}
            catch(IllegalArgumentException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: tipo di attività!");}

            denominazioneAttivita = righe.get(idx+4).trim();

            orari = righe.get(idx+5).split("-");
            try {fasciaOraria = new FasciaOraria(LocalTime.parse(orari[0]), LocalTime.parse(orari[1]));}
            catch(DateTimeParseException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: fascia oraria!");}

            try{dataInizio = LocalDate.parse(righe.get(idx+6));}
            catch(DateTimeParseException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: data di inizio!");}

            String dataTermineColumn = righe.get(idx+7);
            
            List<Aula> aule = archivioAule.getTutteLeAule();
            int idAula = aule.indexOf(new Aula(Codiceaula,"","",0,0));
            if(idAula < 0 || idAula > aule.size()) throw new ArchivioException("Non è stata trovata un'aula col codice specificato");
            
            if(dataTermineColumn.isEmpty()) //Se singola -> Crea Prenotazione Singola; 
            {                
                PrenotazioneSingola prenotazione = new PrenotazioneSingola(id,aule.get(idAula),archivioDocenti.cercaPerEmail(Emaildocente), tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio);
                prenotazioni.add(prenotazione); //Aggiungi la prenotazione al Set
            }
            else //se Ricorrente crae Prenotazione ricorrente
            {
                try{dataTermine = LocalDate.parse(dataTermineColumn);}
                catch(DateTimeParseException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: data di termine!");}

                try{idSerie = UUID.fromString(righe.get(idx+8).trim());}
                catch(IllegalArgumentException ex) {throw new ArchivioException("Il formato dei dati in archivio non è conforme con quanto atteso: id serie!");}

                dateEscluse = new HashSet<>();
                for(String data : righe.get(idx+9).split(",")) if(!data.isEmpty()) dateEscluse.add(LocalDate.parse(data.trim()));

                PrenotazioneRicorrente prenotazione = new PrenotazioneRicorrente(id, idSerie, aule.get(idAula), archivioDocenti.cercaPerEmail(Emaildocente), tipoAttivita, denominazioneAttivita, fasciaOraria, dataInizio, dataTermine, dateEscluse);
                prenotazioni.add(prenotazione); //Aggiungi la prenotazione al Set
            }
            
            idx += 10; //numero dei campi degli elementi
        }
        return prenotazioni;
    }
}