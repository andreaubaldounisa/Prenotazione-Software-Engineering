package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Con cui la configurazione chiede alle prenotazioni se un nuovo periodo è accettabile (IF-4.1 b).
 *
 * Implementata da GestorePrenotazioni, così GestoreConfigurazione non dipende dalla sua classe concreta.
 */
public interface ControlloCompatibilitaPeriodo {

    /** @return true se nessuna prenotazione non passata cade fuori dal periodo o in una festività */
    boolean isCompatibile(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita);
}
