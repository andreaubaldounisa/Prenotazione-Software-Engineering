package it.unisa.diem.softeng.Persistenza;

import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import java.util.Comparator;

/**
 *
 * @author Andrea Ubaldo Buscetto
 */
public class ComparatorePrenotazioniCronologicamente implements Comparator<Prenotazione>
{
    @Override
    public int compare(Prenotazione a, Prenotazione b)
    {
        if(a.getDataInizio().equals(b.getDataInizio()))
        {
            if(a.getFasciaOraria().equals(b.getFasciaOraria()))
            {
                return a.compareTo(b); //Se hanno stessa data di inizio e stessa fascia oraria ->
                 //Rimanda al confronto per id
            }

            return a.getFasciaOraria().getOraInizio().compareTo(b.getFasciaOraria().getOraInizio()); //Se hanno stessa data di inizio ma diversa fascia 
             //oraria -> rimanda al confronto per fascia oraria
        }
        return a.getDataInizio().compareTo(b.getDataInizio()); //Se hanno diverse date di inizio -> Rimanda al confronto per date di inizio
    }    
}
