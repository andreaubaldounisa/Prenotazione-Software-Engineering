package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ConfigurazioneNonValidaException;
import it.unisa.diem.softeng.Persistenza.Archivio;
import java.time.LocalDate;
import java.util.ArrayList;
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
     * @throws IllegalArgumentException se una precondizione è violata
     */
    public GestoreConfigurazione(Configurazione configurazione, Archivio<Configurazione> archivio,
            ControlloCompatibilitaPeriodo controlloPrenotazioni) {
        if (configurazione == null || archivio == null || controlloPrenotazioni == null) {
            throw new IllegalArgumentException("Configurazione, archivio e controllo sono obbligatori");
        }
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
     * @param festivita date festive; null equivale a nessuna festività
     * @throws ConfigurazioneNonValidaException se una data manca, se fine non è successiva a inizio
     *         (DF-16.1) o se una prenotazione futura o in corso cadrebbe fuori dal periodo o in una
     *         festività (UC-24 4b)
     * @throws ArchivioException se il salvataggio fallisce; la configurazione resta invariata (NFC-17)
     * @post la configurazione ha il nuovo periodo e le nuove festività, salvati su file
     */
    public void salvaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita) throws ArchivioException {
        if (inizio == null || fine == null) {
            throw new ConfigurazioneNonValidaException("Inserire la data di inizio e la data di fine del periodo");
        }
        if (!fine.isAfter(inizio)) {
            throw new ConfigurazioneNonValidaException("La data di fine deve essere successiva alla data di inizio");
        }
        Collection<LocalDate> nuoveFestivita = festivita == null ? new ArrayList<LocalDate>() : festivita;
        if (nuoveFestivita.contains(null)) {
            throw new ConfigurazioneNonValidaException("Una festività non ha la data");
        }
        // il controllo più costoso, che scorre le prenotazioni, viene dopo quelli sulle date (UC-24)
        if (!controlloPrenotazioni.isCompatibile(inizio, fine, nuoveFestivita)) {
            throw new ConfigurazioneNonValidaException(
                    "Esistono prenotazioni future o in corso che cadrebbero fuori dal periodo o in una festività");
        }

        // si salva una candidata: la configurazione in uso cambia solo se il salvataggio riesce (NFC-17)
        Configurazione candidata = new Configurazione();
        candidata.impostaPeriodo(inizio, fine, nuoveFestivita);
        if (configurazione.getDominioEmail() != null) {
            candidata.impostaDominioEmail(configurazione.getDominioEmail());
        }
        archivio.salva(candidata);
        configurazione.impostaPeriodo(inizio, fine, nuoveFestivita);
    }

    /**
     * @brief Valida il dominio (IF-4.2) e lo salva.
     * @param dominio nuovo dominio (es. «unisa.it»)
     * @throws ConfigurazioneNonValidaException se il dominio non è valido secondo
     *         Configurazione.isDominioValido() (UC-30 5a)
     * @throws ArchivioException se il salvataggio fallisce; il dominio resta invariato (NFC-17)
     * @post la configurazione ha il nuovo dominio, salvato su file
     */
    public void salvaDominioEmail(String dominio) throws ArchivioException {
        if (!Configurazione.isDominioValido(dominio)) {
            throw new ConfigurazioneNonValidaException("Il dominio non è valido (esempio: unisa.it)");
        }

        // candidata con il periodo attuale e il nuovo dominio (UC-30, NFC-17)
        Configurazione candidata = new Configurazione();
        if (configurazione.isPeriodoImpostato()) {
            candidata.impostaPeriodo(configurazione.getInizioPeriodo(), configurazione.getFinePeriodo(),
                    configurazione.getFestivita());
        }
        candidata.impostaDominioEmail(dominio);
        archivio.salva(candidata);
        configurazione.impostaDominioEmail(dominio);
    }
}
