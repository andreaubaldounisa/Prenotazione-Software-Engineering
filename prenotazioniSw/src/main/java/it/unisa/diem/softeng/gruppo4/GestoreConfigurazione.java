package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Modifica e salva la configurazione (UC-24, UC-30).
 *
 * Dipende dall'interfaccia ControlloCompatibilitaPeriodo e non da RegistroPrenotazioni.
 * Ogni modifica è salvata prima di restituire il controllo (NFC-16); se il salvataggio
 * fallisce la configurazione torna ai valori precedenti (NFC-17).
 * Le operazioni sono consentite a ogni Segretario (UC-24, UC-30, tabella degli attori).
 */
public class GestoreConfigurazione {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // configurazione condivisa con il resto dell'applicazione
    private final Configurazione configurazione;
    // persistenza della configurazione (DF-17)
    private final Archivio<Configurazione> archivio;
    // controllo delle prenotazioni non passate (IF-4.1 b), fornito da RegistroPrenotazioni
    private final ControlloCompatibilitaPeriodo controlloPrenotazioni;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @param configurazione configurazione caricata dall'archivio
     * @param archivio archivio su cui salvare le modifiche
     * @param controlloPrenotazioni controllo fornito da RegistroPrenotazioni (IF-4.1 b)
     * @pre nessun parametro null
     */
    public GestoreConfigurazione(Configurazione configurazione, Archivio<Configurazione> archivio,
            ControlloCompatibilitaPeriodo controlloPrenotazioni) {
        this.configurazione = configurazione;
        this.archivio = archivio;
        this.controlloPrenotazioni = controlloPrenotazioni;
    }

    // ==================================================================
    // GETTER
    // ==================================================================

    /** @return la configurazione corrente (i suoi valori si modificano solo tramite questo gestore) */
    public Configurazione getConfigurazione() {
        return configurazione;
    }

    // ==================================================================
    // OPERAZIONI
    // ==================================================================

    /**
     * @brief Valida il periodo, controlla le prenotazioni non passate (IF-4.1 b) e salva.
     * @param inizio primo giorno del periodo
     * @param fine ultimo giorno del periodo
     * @param festivita date festive
     * @throws ConfigurazioneNonValidaException se una data manca, se fine non è successiva a inizio
     *         (DF-16.1) o se una prenotazione futura o in corso cadrebbe fuori dal periodo o in una
     *         festività (UC-24 4b)
     * @throws ArchivioException se il salvataggio fallisce; la configurazione resta invariata (NFC-17)
     * @post la configurazione ha il nuovo periodo e le nuove festività, salvati su file
     */
    public void salvaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Valida il dominio (IF-4.2) e lo salva.
     * @param dominio nuovo dominio (es. «unisa.it»)
     * @throws ConfigurazioneNonValidaException se il dominio non è valido secondo
     *         Configurazione.isDominioValido() (UC-30 5a)
     * @throws ArchivioException se il salvataggio fallisce; il dominio resta invariato (NFC-17)
     * @post la configurazione ha il nuovo dominio, salvato su file
     */
    public void salvaDominioEmail(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
