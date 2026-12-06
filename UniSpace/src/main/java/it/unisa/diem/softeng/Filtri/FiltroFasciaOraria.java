package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Implementa un criterio di ricerca basato sulla fascia oraria associata alla prenotazione (cfr. IF-3.8).
 * @invariant fasciaOraria != null
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroFasciaOraria implements Filtrabile
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private FasciaOraria fasciaOraria;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sulla fascia oraria.
     * @param[in] fasciaOraria Fascia oraria rispetto alla quale filtrare le prenotazioni.
     * @pre fasciaOraria != null.
     * @post Viene creata ed inizializzata un'istanza della classe. L'attributo viene valorizzato con la fascia oraria indicata in input.
     */
    public FiltroFasciaOraria(FasciaOraria fasciaOraria)
    {
        
    }

    /**
     * @brief Verifica se la fascia oraria della prenotazione corrisponde (secondo equals()) a quella del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input come parametro non viene modificato.
     * @return true se p.getFasciaOraria().equals(this.fasciaOraria) == true; false altrimenti.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        
    }
}