package it.unisa.diem.softeng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @brief Test di Configurazione (DF-5, DF-15.2, DF-16).
 *
 * Periodo: dal 27-09-2027 (lunedì) al 28-01-2028, con Ognissanti (lunedì 01-11-2027) festivo.
 */
public class ConfigurazioneTest {

    private static final LocalDate INIZIO = LocalDate.of(2027, 9, 27);
    private static final LocalDate FINE = LocalDate.of(2028, 1, 28);
    private static final LocalDate FESTIVO = LocalDate.of(2027, 11, 1);

    private Configurazione configurazione;

    /** @brief Fixture: configurazione vuota, come al primo avvio. */
    @BeforeEach
    public void setUp() {
        configurazione = new Configurazione();
    }

    /** @brief Al primo avvio non sono impostati né il periodo né il dominio. */
    @Test
    public void testConfigurazionePrimoAvvio() {
        assertNull(configurazione.getDominioEmail());
        assertFalse(configurazione.isPeriodoImpostato());
        assertFalse(configurazione.isNelPeriodo(INIZIO));
        assertFalse(configurazione.isGiornoPrenotabile(INIZIO));
    }

    /** @brief Le festività sono memorizzate senza duplicati e in ordine crescente. */
    @Test
    public void testImpostaPeriodoFestivitaOrdinateSenzaDuplicati() {
        LocalDate natale = LocalDate.of(2027, 12, 25);

        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(natale, FESTIVO, natale));

        assertEquals(Arrays.asList(FESTIVO, natale), configurazione.getFestivita());
    }

    /** @brief Fine non successiva all'inizio, date o festività nulle violano la precondizione. */
    @Test
    public void testImpostaPeriodoPrecondizioniViolate() {
        assertThrows(IllegalArgumentException.class,
                () -> configurazione.impostaPeriodo(FINE, INIZIO, Arrays.<LocalDate>asList()));
        assertThrows(IllegalArgumentException.class,
                () -> configurazione.impostaPeriodo(INIZIO, INIZIO, Arrays.<LocalDate>asList()));
        assertThrows(IllegalArgumentException.class,
                () -> configurazione.impostaPeriodo(null, FINE, Arrays.<LocalDate>asList()));
        assertThrows(IllegalArgumentException.class,
                () -> configurazione.impostaPeriodo(INIZIO, FINE, null));
        assertThrows(IllegalArgumentException.class,
                () -> configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(FESTIVO, null)));
        assertFalse(configurazione.isPeriodoImpostato());
    }

    /** @brief Gli estremi del periodo sono inclusi. */
    @Test
    public void testIsNelPeriodoEstremiInclusi() {
        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.<LocalDate>asList());

        assertTrue(configurazione.isNelPeriodo(INIZIO));
        assertTrue(configurazione.isNelPeriodo(FINE));
        assertFalse(configurazione.isNelPeriodo(INIZIO.minusDays(1)));
        assertFalse(configurazione.isNelPeriodo(FINE.plusDays(1)));
        assertFalse(configurazione.isNelPeriodo(null));
    }

    /** @brief Si prenota da lunedì a sabato, nel periodo e fuori dalle festività. */
    @Test
    public void testIsGiornoPrenotabile() {
        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(FESTIVO));

        assertTrue(configurazione.isGiornoPrenotabile(LocalDate.of(2027, 9, 27)));   // lunedì
        assertTrue(configurazione.isGiornoPrenotabile(LocalDate.of(2027, 10, 2)));   // sabato
        assertFalse(configurazione.isGiornoPrenotabile(LocalDate.of(2027, 10, 3)));  // domenica
        assertFalse(configurazione.isGiornoPrenotabile(FESTIVO));                   // festivo
        assertFalse(configurazione.isGiornoPrenotabile(LocalDate.of(2028, 2, 7)));   // fuori dal periodo
    }

    /** @brief isFestivo riconosce solo le date dell'elenco delle festività. */
    @Test
    public void testIsFestivo() {
        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(FESTIVO));

        assertTrue(configurazione.isFestivo(FESTIVO));
        assertFalse(configurazione.isFestivo(FESTIVO.plusDays(1)));
        assertFalse(configurazione.isFestivo(null));
    }

    /** @brief L'elenco delle festività non è modificabile dall'esterno. */
    @Test
    public void testGetFestivitaNonModificabile() {
        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(FESTIVO));

        assertThrows(UnsupportedOperationException.class, () -> configurazione.getFestivita().clear());
        assertEquals(1, configurazione.getFestivita().size());
    }

    /** @brief Il dominio è memorizzato senza spazi esterni e in minuscolo. */
    @Test
    public void testImpostaDominioEmailNormalizzato() {
        configurazione.impostaDominioEmail("  UniSA.it ");

        assertEquals("unisa.it", configurazione.getDominioEmail());
    }

    /** @brief Un dominio non valido viola la precondizione e lascia il dominio invariato. */
    @Test
    public void testImpostaDominioEmailNonValido() {
        assertThrows(IllegalArgumentException.class, () -> configurazione.impostaDominioEmail("unisa"));
        assertNull(configurazione.getDominioEmail());
    }

    /** @brief Il dominio dell'e-mail deve coincidere esattamente, ignorando le maiuscole. */
    @Test
    public void testIsEmailIstituzionale() {
        configurazione.impostaDominioEmail("unisa.it");

        assertTrue(configurazione.isEmailIstituzionale("mario.rossi@unisa.it"));
        assertTrue(configurazione.isEmailIstituzionale("mario.rossi@UNISA.IT"));
        assertFalse(configurazione.isEmailIstituzionale("mario.rossi@gmail.com"));
        assertFalse(configurazione.isEmailIstituzionale("mario.rossi@mail.unisa.it"));
        assertFalse(configurazione.isEmailIstituzionale("@unisa.it"));
        assertFalse(configurazione.isEmailIstituzionale(null));
    }

    /** @brief Con il dominio non impostato il controllo non si applica. */
    @Test
    public void testIsEmailIstituzionaleSenzaDominio() {
        assertTrue(configurazione.isEmailIstituzionale("mario.rossi@gmail.com"));
    }

    /** @brief Domini validi, anche con spazi esterni e sottodomini. */
    @Test
    public void testIsDominioValidoDominiValidi() {
        assertTrue(Configurazione.isDominioValido("unisa.it"));
        assertTrue(Configurazione.isDominioValido("  studenti.unisa.it "));
    }

    /** @brief Domini non validi. */
    @Test
    public void testIsDominioValidoDominiNonValidi() {
        assertFalse(Configurazione.isDominioValido(null));
        assertFalse(Configurazione.isDominioValido("   "));
        assertFalse(Configurazione.isDominioValido("unisa"));           // nessun punto
        assertFalse(Configurazione.isDominioValido("uni sa.it"));       // spazio interno
        assertFalse(Configurazione.isDominioValido(".unisa.it"));       // punto iniziale
        assertFalse(Configurazione.isDominioValido("unisa.it."));       // punto finale
        assertFalse(Configurazione.isDominioValido("unisa..it"));       // punti consecutivi
        assertFalse(Configurazione.isDominioValido("@unisa.it"));       // contiene la @
        assertFalse(Configurazione.isDominioValido("unisa.\tit"));     // tabulazione interna
    }

    /** @brief Il riepilogo usa il formato gg-mm-aaaa e indica i valori non impostati. */
    @Test
    public void testToString() {
        assertEquals("Periodo: non impostato; festività: 0; dominio: non impostato", configurazione.toString());

        configurazione.impostaPeriodo(INIZIO, FINE, Arrays.asList(FESTIVO));
        configurazione.impostaDominioEmail("unisa.it");

        assertEquals("Periodo: 27-09-2027 - 28-01-2028; festività: 1; dominio: unisa.it", configurazione.toString());
    }
}
