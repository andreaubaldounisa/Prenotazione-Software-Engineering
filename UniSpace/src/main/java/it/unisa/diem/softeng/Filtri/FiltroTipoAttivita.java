package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Implementa un criterio di ricerca basato sul tipo di attività associato alla prenotazione (cfr. IF-3.8).
 * @invariant tipoAttivita != null
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroTipoAttivita implements Filtrabile
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final TipoAttivita tipoAttivita;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sul tipo di attività.
     * @param[in] tipoAttivita Tipo di attività rispetto al quale filtrare le prenotazioni.
     * @pre tipoAttivita != null.
     * @post Viene creata ed inizializzata un'istanza della classe. Il valore dell'attributo viene valorizzato con quanto riportato in input.
     * @throws IllegalArgumentException Se l'argomento in input non verifica le precondizioni.
     */
    public FiltroTipoAttivita(TipoAttivita tipoAttivita)
    {
        if(tipoAttivita == null) throw new IllegalArgumentException("L'argomento in input deve essere != null!");
        this.tipoAttivita = tipoAttivita;
    }

    /**
     * @brief Verifica se il tipo di attività della prenotazione coincide (secondo equals()) con quello del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input come parametro non viene modificato.
     * @return true se p.getTipoAttivita().equals(this.tipoAttivita) == true; false altrimenti.
     * @throws IllegalArgumentException Se la prenotazione non verifica le precondizioni.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione in input deve essere != null!");
        return p.getTipoAttivita().equals(this.tipoAttivita);
    }
}