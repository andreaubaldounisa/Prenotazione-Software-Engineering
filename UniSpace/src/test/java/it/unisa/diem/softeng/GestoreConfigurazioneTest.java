package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.ConfigurazioneNonValidaException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @brief Test di GestoreConfigurazione (UC-24, UC-30; DF-16.1; NFC-16, NFC-17).
 */
public class GestoreConfigurazioneTest {

    private static final LocalDate INIZIO = LocalDate.of(2027, 9, 27);
    private static final LocalDate FINE = LocalDate.of(2028, 1, 28);
    private static final List<LocalDate> FESTIVITA = Arrays.asList(LocalDate.of(2027, 11, 1));

    private ArchivioInMemoria<Configurazione> archivio;
    private Configurazione configurazione;
    // le prenotazioni non passate sono compatibili finché il test non cambia il valore
    private boolean prenotazioniCompatibili;
    private GestoreConfigurazione gestore;

    /** @brief Fixture: configurazione vuota, archivio in memoria e controllo di compatibilità simulato. */
    @BeforeEach
    public void setUp() throws ArchivioException {
        archivio = new ArchivioInMemoria<>();
        configurazione = new Configurazione();
        prenotazioniCompatibili = true;
        ControlloCompatibilitaPeriodo controllo = new ControlloCompatibilitaPeriodo() {
            @Override
            public boolean isCompatibile(LocalDate inizio, LocalDate fine, Collection<LocalDate> festivita) {
                return prenotazioniCompatibili;
            }
        };
        gestore = new GestoreConfigurazione(configurazione, archivio, controllo);
    }

    // ---------- periodo (UC-24) ----------

    /** @brief Il periodo salvato aggiorna configurazione e archivio. */
    @Test
    public void testSalvaPeriodo() throws ArchivioException {
        gestore.salvaPeriodo(INIZIO, FINE, FESTIVITA);

        assertEquals(INIZIO, configurazione.getInizioPeriodo());
        assertEquals(FINE, configurazione.getFinePeriodo());
        assertEquals(FESTIVITA, configurazione.getFestivita());
        assertEquals(INIZIO, archivio.salvato.getInizioPeriodo());
        assertEquals(1, archivio.numeroSalvataggi);
    }

    /** @brief Festività nulle equivalgono a nessuna festività. */
    @Test
    public void testSalvaPeriodoSenzaFestivita() throws ArchivioException {
        gestore.salvaPeriodo(INIZIO, FINE, null);

        assertTrue(configurazione.getFestivita().isEmpty());
    }

    /** @brief Date mancanti o festività nulle sono rifiutate senza salvare. */
    @Test
    public void testSalvaPeriodoDateMancanti() throws ArchivioException {
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaPeriodo(null, FINE, FESTIVITA));
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaPeriodo(INIZIO, null, FESTIVITA));
        assertThrows(ConfigurazioneNonValidaException.class,
                () -> gestore.salvaPeriodo(INIZIO, FINE, Arrays.asList((LocalDate) null)));
        assertEquals(0, archivio.numeroSalvataggi);
    }

    /** @brief La fine deve essere successiva all'inizio. */
    @Test
    public void testSalvaPeriodoFineNonSuccessiva() throws ArchivioException {
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaPeriodo(FINE, INIZIO, FESTIVITA));
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaPeriodo(INIZIO, INIZIO, FESTIVITA));
        assertFalse(configurazione.isPeriodoImpostato());
    }

    /** @brief Il periodo è rifiutato se prenotazioni non passate cadrebbero fuori (DF-16.1). */
    @Test
    public void testSalvaPeriodoIncompatibileConPrenotazioni() throws ArchivioException {
        prenotazioniCompatibili = false;

        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaPeriodo(INIZIO, FINE, FESTIVITA));

        assertFalse(configurazione.isPeriodoImpostato());
        assertEquals(0, archivio.numeroSalvataggi);
    }

    /** @brief Se il salvataggio fallisce la configurazione resta invariata (NFC-17). */
    @Test
    public void testSalvaPeriodoSalvataggioFallito() throws ArchivioException {
        gestore.salvaPeriodo(INIZIO, FINE, FESTIVITA);
        archivio.fallisce = true;
        LocalDate nuovaFine = LocalDate.of(2028, 2, 25);

        assertThrows(ArchivioException.class, () -> gestore.salvaPeriodo(INIZIO, nuovaFine, FESTIVITA));

        assertEquals(FINE, configurazione.getFinePeriodo());
    }

    /** @brief Salvare il periodo non cambia il dominio. */
    @Test
    public void testSalvaPeriodoMantieneIlDominio() throws ArchivioException {
        gestore.salvaDominioEmail("unisa.it");

        gestore.salvaPeriodo(INIZIO, FINE, FESTIVITA);

        assertEquals("unisa.it", configurazione.getDominioEmail());
        assertEquals("unisa.it", archivio.salvato.getDominioEmail());
    }

    // ---------- dominio (UC-30) ----------

    /** @brief Il dominio salvato aggiorna configurazione e archivio, normalizzato. */
    @Test
    public void testSalvaDominioEmail() throws ArchivioException {
        gestore.salvaDominioEmail("  UniSA.it ");

        assertEquals("unisa.it", configurazione.getDominioEmail());
        assertEquals("unisa.it", archivio.salvato.getDominioEmail());
    }

    /** @brief Domini non validi sono rifiutati senza salvare. */
    @Test
    public void testSalvaDominioEmailNonValido() throws ArchivioException {
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaDominioEmail("unisa"));
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaDominioEmail("  "));
        assertThrows(ConfigurazioneNonValidaException.class, () -> gestore.salvaDominioEmail(null));

        assertNull(configurazione.getDominioEmail());
        assertEquals(0, archivio.numeroSalvataggi);
    }

    /** @brief Se il salvataggio fallisce il dominio resta invariato (NFC-17). */
    @Test
    public void testSalvaDominioEmailSalvataggioFallito() throws ArchivioException {
        gestore.salvaDominioEmail("unisa.it");
        archivio.fallisce = true;

        assertThrows(ArchivioException.class, () -> gestore.salvaDominioEmail("altro.it"));

        assertEquals("unisa.it", configurazione.getDominioEmail());
    }

    /** @brief Salvare il dominio non cambia il periodo. */
    @Test
    public void testSalvaDominioEmailMantieneIlPeriodo() throws ArchivioException {
        gestore.salvaPeriodo(INIZIO, FINE, FESTIVITA);

        gestore.salvaDominioEmail("unisa.it");

        assertTrue(configurazione.isPeriodoImpostato());
        assertEquals(INIZIO, archivio.salvato.getInizioPeriodo());
    }
}
