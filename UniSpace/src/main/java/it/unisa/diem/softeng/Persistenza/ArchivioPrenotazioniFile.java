package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Prenotazione.*;
import it.unisa.diem.softeng.ArchivioAule;
import it.unisa.diem.softeng.ArchivioDocenti;
import java.io.File;
import java.util.Set;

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
 * @see NFC-21
 * @author Andrea Ubaldo Buscetto
 */
public class ArchivioPrenotazioniFile implements Archivio<Set<Prenotazione>>
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private File fileArchivio;
    private ArchivioAule archivioAule;
    private ArchivioDocenti archivioDocenti;

    /**
     * @brief Costruttore con parametri per inizializzare l'archivio su file.
     * @param[in] fileArchivio File utilizzato per la memorizzazione delle prenotazioni.
     * @param[in] archivioAule Archivio di riferimento per le aule.
     * @param[in] archivioDocenti Archivio di riferimento per i docenti.
     * @pre fileArchivio != null && archivioAule != null && archivioDocenti != null.
     * @post L'istanza è inizializzata con il file e gli archivi di riferimento indicati.
     */
    public ArchivioPrenotazioniFile(File fileArchivio, ArchivioAule archivioAule, ArchivioDocenti archivioDocenti)
    {
        
    }

    /*
    ===========================================
    Input/Output:
    ===========================================
    */
    /**
     * @brief Memorizza su file l'insieme delle prenotazioni in codifica UTF-8.
     * @param[in] dati Insieme delle prenotazioni da salvare.
     * @pre dati != null && this.fileArchivio != null.
     * @post Se l'operazione ha successo, il file è aggiornato in UTF-8, l'eventuale versione precedente è conservata in .bak (NFC-20) e non vi sono effetti parziali; se fallisce, il file sul disco resta invariato e viene sollevata ArchivioException (NFC-17, NFC-21).
     * @throws ArchivioException Se si verifica un errore di scrittura o I/O.
     */
    @Override
    public void salva(Set<Prenotazione> dati) throws ArchivioException
    {
        
    }

    /**
     * @brief Ricostruisce e restituisce l'insieme delle prenotazioni salvate su file.
     * @pre this.fileArchivio != null && this.archivioAule != null && this.archivioDocenti != null.
     * @post Lo stato dell'archivio non viene modificato.
     * @return Insieme delle prenotazioni caricate.
     * @throws ArchivioException Se si verifica un errore di lettura, incoerenza o parsing del file.
     */
    @Override
    public Set<Prenotazione> carica() throws ArchivioException
    {
        
    }
}