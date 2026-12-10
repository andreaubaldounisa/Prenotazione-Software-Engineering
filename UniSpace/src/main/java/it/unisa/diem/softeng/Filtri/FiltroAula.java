package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Implementa un criterio di ricerca basato sull'aula associata alla prenotazione (cfr. IF-3.7 e IF-3.8).
 * @invariant aula != null
 * @see Filtrabile
 * @see IF-3.7
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroAula implements Filtrabile
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final Aula aula;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sull'aula.
     * @param[in] aula Aula rispetto alla quale filtrare le prenotazioni.
     * @pre aula != null.
     * @post viene creata un'istanza della classe e viene inizializzata con l'aula indicata.
     * @throws IllegalArgumentException Se l'argomento in input non verifica le precondizioni.
     */
    public FiltroAula(Aula aula)
    {
        if(aula == null) throw new IllegalArgumentException("L'argomento in input deve essere != null!");
        this.aula = aula;
    }

    /**
     * @brief Verifica se l'aula della prenotazione coincide (secondo equals()) con quella del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input non viene modificato.
     * @return true se p.getAula.equals(this.aula) == true; false altrimenti.
     * @throws IllegalArgumentException Se la prenotazione non verifica le precondizioni.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione in input deve essere != null!");
        return p.getAula().equals(this.aula);
    }
}