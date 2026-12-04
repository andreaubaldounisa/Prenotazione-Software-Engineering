package it.unisa.diem.softeng.gruppo4;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Modifica e salva la configurazione (UC-24, UC-30).
 *
 * Dipende dall'interfaccia ControlloCompatibilitaPeriodo e non da GestorePrenotazioni.
 * Ogni modifica si applica a una copia; la configurazione cambia solo se il salvataggio riesce (NFC-17).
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
     * @brief Valida il periodo, controlla le prenotazioni non passate (IF-4.1 b) e salva (NFC-16).
     * @throws IllegalArgumentException se manca una data, fine non è successiva a inizio
     *         o il periodo non è compatibile con le prenotazioni
     * @throws IOException se il salvataggio non riesce; la configurazione resta invariata
     */
    public void salvaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita) throws IOException {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Valida il dominio (IF-4.2) e lo salva (NFC-16).
     * @throws IllegalArgumentException se il dominio non rispetta il formato di DF-4
     * @throws IOException se il salvataggio non riesce; la configurazione resta invariata
     */
    public void salvaDominioEmail(String dominio) throws IOException {
        throw new UnsupportedOperationException("Da implementare");
    }
}
