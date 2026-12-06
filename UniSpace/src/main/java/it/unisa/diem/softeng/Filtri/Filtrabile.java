package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Interfaccia funzionale per le ricerche tramite filtro sulle prenotazioni.
 * Applica il principio di inversione delle dipendenze (cfr. IF-3.7, IF-3.8).
 * @see FiltroAula
 * @see FiltroDocente
 * @see FiltroTipoAttivita
 * @see FiltroFasciaOraria
 * @see FiltroDataInizio
 * @see IF-3.7
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public interface Filtrabile
{
    /**
     * @brief Verifica se la prenotazione soddisfa il criterio definito dal filtro.
     * @param[in] p Prenotazione da verificare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input come parametro non viene modificato.
     * @return true se il criterio è soddisfatto; false altrimenti.
     */
    boolean checkFilter(Prenotazione p);
}