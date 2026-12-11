package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Esterno.*;
import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Implementa un criterio di ricerca basato sul docente associato alla prenotazione (cfr. IF-3.7 e IF-3.8).
 * @invariant docente != null
 * @see IF-3.7
 * @see IF-3.8
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroDocente implements Filtrabile
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final Docente docente;

    /**
     * @brief Costruttore con parametro per inizializzare il filtro sul docente.
     * @param[in] docente Docente rispetto al quale filtrare le prenotazioni.
     * @pre docente != null.
     * @post Viene creata ed inizializzata un'istanza della classe. L'inizializzazione valorizza l'attributo docente con quanto passato in input.
     * @throws IllegalArgumentException Se l'argomento in input non verifica le precondizioni.
     */
    public FiltroDocente(Docente docente)
    {
        if(docente == null) throw new IllegalArgumentException("L'argomento in input deve essere != null!");
        this.docente = docente;
    }

    /**
     * @brief Verifica se il docente della prenotazione coincide (secondo equals()) con quello del filtro.
     * @param[in] p Prenotazione da valutare.
     * @pre p != null.
     * @post Lo stato dell'oggetto passato in input come parametro non viene modificato.
     * @return true se p.getDocente().equals(this.docente) == true; false altrimenti.
     * @throws IllegalArgumentException Se la prenotazione non verifica le precondizioni.
     */
    @Override
    public boolean checkFilter(Prenotazione p)
    {
        if(p == null) throw new IllegalArgumentException("La prenotazione in input deve essere != null!");
        return p.getDocente().equals(this.docente);
    }
}