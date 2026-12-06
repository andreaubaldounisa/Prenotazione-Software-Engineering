package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Prenotazione.*;
import java.time.LocalDate;

/**
 * @brief Implementa un criterio di ricerca basato sulla data di inizio della prenotazione (cfr. IF-3.8).
 * @invariant dataInizio != null
 * @see Filtrabile
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroDataInizio implements Filtrabile
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private LocalDate dataInizio;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sulla data di inizio.
     * @param[in] dataInizio Data di inizio rispetto alla quale filtrare le prenotazioni.
     * @pre dataInizio != null.
     * @post Viene creata ed inizializzata un'istanza della classe. L'attributo viene valorizzato con la data di inizio indicata in input.
     */
    public FiltroDataInizio(LocalDate dataInizio)
    {
        
    }

    /**
     * @brief Verifica se la data di inizio della prenotazione coincide (secondo equals()) con quella del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto ricevuto in input come parametro non viene modificato.
     * @return true se p.getDataInizio().equals(this.dataInizio) == true; false altrimenti.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        
    }
}