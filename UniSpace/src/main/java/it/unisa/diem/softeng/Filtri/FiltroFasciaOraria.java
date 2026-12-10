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
    private final FasciaOraria fasciaOraria;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sulla fascia oraria.
     * @param[in] fasciaOraria Fascia oraria rispetto alla quale filtrare le prenotazioni.
     * @pre fasciaOraria != null.
     * @post Viene creata ed inizializzata un'istanza della classe. L'attributo viene valorizzato con la fascia oraria indicata in input.
     * @throws IllegalArgumentException Se l'argomento in input non verifica le precondizioni.
    */
    public FiltroFasciaOraria(FasciaOraria fasciaOraria)
    {
        if(fasciaOraria == null) throw new IllegalArgumentException("L'argomento in input deve essere != null!");
        this.fasciaOraria = fasciaOraria;
    }

    /**
     * @brief Verifica se la fascia oraria della prenotazione corrisponde (secondo equals()) a quella del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input come parametro non viene modificato.
     * @return true se p.getFasciaOraria().equals(this.fasciaOraria) == true; false altrimenti.
     * @throws IllegalArgumentException Se la prenotazione non verifica le precondizioni.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione in input deve essere != null!");
        return p.getFasciaOraria().equals(this.fasciaOraria);
    }
}