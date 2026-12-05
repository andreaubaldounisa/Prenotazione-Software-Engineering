package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Con cui la configurazione chiede alle prenotazioni se un nuovo periodo è accettabile (IF-4.1 b).
 *
 * Implementata da RegistroPrenotazioni, così GestoreConfigurazione non dipende dalla sua
 * classe concreta (principio di inversione delle dipendenze).
 */
public interface ControlloCompatibilitaPeriodo {

    /**
     * @param inizio data di inizio del nuovo periodo
     * @param fine data di fine del nuovo periodo
     * @param festivita festività del nuovo periodo
     * @return true se nessuna prenotazione non passata (futura o in corso) cade fuori dal periodo
     *         o in una festività (UC-24 4b)
     */
    boolean isCompatibile(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita);
}
