package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import java.util.Collection;

/**
 * @brief Dati che la dashboard della Home legge dall'archivio (mock-up 01_home).
 *
 * La Home non dipende da RegistroPrenotazioni né da ArchivioAule: Main le fornisce
 * un'implementazione di questa interfaccia che legge da quelle classi (inversione delle dipendenze).
 * La dashboard si limita a leggere: nessun metodo modifica l'archivio.
 */
public interface FonteDashboard {

    /**
     * @return tutte le prenotazioni registrate, singole e ricorrenti
     *         (per esempio RegistroPrenotazioni.getElencoPrenotazioniOrdinate())
     * @post il risultato non è null
     */
    Collection<? extends Prenotazione> getPrenotazioni();

    /**
     * @return il numero di aule registrate (per esempio ArchivioAule.getTutteLeAule().size())
     * @post il risultato è >= 0
     */
    int getNumeroAule();
}
