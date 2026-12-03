package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Modifica e salva la configurazione (UC-24, UC-30).
 *
 * Dipende dall'interfaccia ControlloCompatibilitaPeriodo e non da GestorePrenotazioni.
 */
public class GestoreConfigurazione {

    private final Configurazione configurazione;
    private final Archivio archivio;
    private final ControlloCompatibilitaPeriodo controlloPrenotazioni;

    public GestoreConfigurazione(Configurazione configurazione, Archivio archivio,
            ControlloCompatibilitaPeriodo controlloPrenotazioni) {
        this.configurazione = configurazione;
        this.archivio = archivio;
        this.controlloPrenotazioni = controlloPrenotazioni;
    }

    public Configurazione getConfigurazione() {
        return configurazione;
    }

    /**
     * @brief Valida il periodo, controlla le prenotazioni non passate (IF-4.1 b) e salva (NFC-16, NFC-17).
     * Se il salvataggio fallisce la configurazione resta invariata.
     */
    public void salvaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Valida il dominio (IF-4.2) e lo salva (NFC-16, NFC-17). */
    public void salvaDominioEmail(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
