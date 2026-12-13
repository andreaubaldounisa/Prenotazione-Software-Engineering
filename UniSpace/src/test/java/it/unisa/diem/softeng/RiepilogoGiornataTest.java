package it.unisa.diem.softeng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneRicorrente;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @brief Test di RiepilogoGiornata: i numeri della dashboard (mock-up 01_home).
 *
 * «Oggi» è lunedì 14 dicembre 2026; l'istante di riferimento è alle 10:00.
 */
public class RiepilogoGiornataTest {

    private static final LocalDate OGGI = LocalDate.of(2026, 12, 14);
    private static final LocalDate IERI = OGGI.minusDays(1);
    private static final LocalDateTime ALLE_DIECI = OGGI.atTime(10, 0);

    private Aula p301;
    private Aula lab1;
    private Aula sem2;
    private Docente bianchi;
    private Docente rossi;
    private List<Prenotazione> prenotazioni;

    @BeforeEach
    public void setUp() {
        p301 = new Aula("P3-01", "Aula P3-01", "Edificio E", 3, 120);
        lab1 = new Aula("LAB-1", "Laboratorio 1", "Edificio F", 0, 40);
        sem2 = new Aula("SEM-2", "Seminari 2", "Edificio E", 1, 60);
        bianchi = new Docente("Laura", "Bianchi", "l.bianchi@unisa.it");
        rossi = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        prenotazioni = new ArrayList<>();
    }

    private static FasciaOraria fascia(int daOra, int daMinuti, int aOra, int aMinuti) {
        return new FasciaOraria(LocalTime.of(daOra, daMinuti), LocalTime.of(aOra, aMinuti));
    }

    private static PrenotazioneSingola singola(Aula aula, Docente docente, FasciaOraria fascia, LocalDate data) {
        return new PrenotazioneSingola(aula, docente, TipoAttivita.LEZIONE, "Basi di Dati", fascia, data);
    }

    // ==================================================================
    // PRECONDIZIONI
    // ==================================================================

    @Test
    public void testCostruttoreRifiutaParametriNonValidi() {
        assertThrows(IllegalArgumentException.class, () -> new RiepilogoGiornata(null, 5, ALLE_DIECI));
        assertThrows(IllegalArgumentException.class, () -> new RiepilogoGiornata(prenotazioni, -1, ALLE_DIECI));
        assertThrows(IllegalArgumentException.class, () -> new RiepilogoGiornata(prenotazioni, 5, null));
        assertThrows(IllegalArgumentException.class,
                () -> new RiepilogoGiornata(Arrays.asList((Prenotazione) null), 5, ALLE_DIECI));
    }

    // ==================================================================
    // ARCHIVIO VUOTO (come prima dell'integrazione)
    // ==================================================================

    @Test
    public void testArchivioVuotoTuttoAZero() {
        RiepilogoGiornata r = new RiepilogoGiornata(Collections.<Prenotazione>emptyList(), 0, ALLE_DIECI);
        assertEquals(0, r.getNumeroPrenotazioniOggi());
        assertEquals(0, r.getVariazioneRispettoAIeri());
        assertEquals(0, r.getAuleOccupateOra());
        assertEquals(0, r.getAuleLibereOra());
        assertEquals(0, r.getPercentualeOccupazione());
        assertEquals(0, r.getPercentualeDisponibilita());
        assertEquals(0, r.getDocentiCoinvoltiOggi());
        assertTrue(r.getPrenotazioniDiOggi().isEmpty());
    }

    @Test
    public void testAuleSenzaPrenotazioniTutteLibere() {
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI);
        assertEquals(5, r.getAuleLibereOra());
        assertEquals(0, r.getPercentualeOccupazione());
        assertEquals(100, r.getPercentualeDisponibilita());
    }

    // ==================================================================
    // PRENOTAZIONI DI OGGI E VARIAZIONE RISPETTO A IERI
    // ==================================================================

    @Test
    public void testContaSoloLePrenotazioniDiOggi() {
        prenotazioni.add(singola(p301, bianchi, fascia(8, 30, 10, 30), OGGI));
        prenotazioni.add(singola(lab1, rossi, fascia(14, 0, 16, 0), OGGI));
        prenotazioni.add(singola(sem2, rossi, fascia(9, 0, 11, 0), OGGI.plusDays(1)));
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI);
        assertEquals(2, r.getNumeroPrenotazioniOggi());
    }

    @Test
    public void testVariazionePositivaENegativa() {
        prenotazioni.add(singola(p301, bianchi, fascia(8, 30, 10, 30), OGGI));
        prenotazioni.add(singola(lab1, rossi, fascia(14, 0, 16, 0), OGGI));
        prenotazioni.add(singola(sem2, rossi, fascia(9, 0, 11, 0), IERI));
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getVariazioneRispettoAIeri());

        prenotazioni.add(singola(p301, rossi, fascia(9, 0, 11, 0), IERI));
        prenotazioni.add(singola(lab1, rossi, fascia(11, 0, 12, 0), IERI));
        assertEquals(-1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getVariazioneRispettoAIeri());
    }

    @Test
    public void testRicorrenteContaNelGiornoDellaSettimana() {
        // ogni lunedì dal 7 dicembre al 21 dicembre: oggi (lunedì 14) c'è, ieri (domenica) no
        prenotazioni.add(new PrenotazioneRicorrente(p301, bianchi, TipoAttivita.LEZIONE, "Ingegneria del Software",
                fascia(9, 0, 11, 0), OGGI.minusWeeks(1), OGGI.plusWeeks(1)));
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI);
        assertEquals(1, r.getNumeroPrenotazioniOggi());
        assertEquals(1, r.getVariazioneRispettoAIeri());
    }

    @Test
    public void testRicorrenteConOggiEsclusoNonConta() {
        PrenotazioneRicorrente serie = new PrenotazioneRicorrente(p301, bianchi, TipoAttivita.LEZIONE,
                "Ingegneria del Software", fascia(9, 0, 11, 0), OGGI.minusWeeks(1), OGGI.plusWeeks(1));
        serie.addDataEsclusa(OGGI);
        prenotazioni.add(serie);
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI);
        assertEquals(0, r.getNumeroPrenotazioniOggi());
        assertEquals(0, r.getAuleOccupateOra());
    }

    @Test
    public void testOrdinePerOraDiInizioPoiCodiceAula() {
        Prenotazione pomeriggio = singola(lab1, rossi, fascia(14, 0, 16, 0), OGGI);
        Prenotazione nove = singola(sem2, rossi, fascia(9, 0, 11, 0), OGGI);
        Prenotazione noveLab = singola(lab1, bianchi, fascia(9, 0, 13, 0), OGGI);
        Prenotazione otto = singola(p301, bianchi, fascia(8, 30, 10, 30), OGGI);
        prenotazioni.addAll(Arrays.asList(pomeriggio, nove, noveLab, otto));
        List<Prenotazione> ordinate = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getPrenotazioniDiOggi();
        assertSame(otto, ordinate.get(0));
        assertSame(noveLab, ordinate.get(1));
        assertSame(nove, ordinate.get(2));
        assertSame(pomeriggio, ordinate.get(3));
    }

    @Test
    public void testElencoDiOggiNonModificabile() {
        List<Prenotazione> elenco = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getPrenotazioniDiOggi();
        assertThrows(UnsupportedOperationException.class,
                () -> elenco.add(singola(p301, bianchi, fascia(8, 0, 9, 0), OGGI)));
    }

    // ==================================================================
    // AULE OCCUPATE ORA (inizio incluso, fine esclusa)
    // ==================================================================

    @Test
    public void testAulaOccupataNellIntervallo() {
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), OGGI));
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getAuleOccupateOra());
    }

    @Test
    public void testValoriLimiteDellaFascia() {
        prenotazioni.add(singola(p301, bianchi, fascia(10, 0, 11, 0), OGGI));
        prenotazioni.add(singola(lab1, rossi, fascia(9, 0, 10, 0), OGGI));
        // alle 10:00 la prima è appena iniziata (occupata), la seconda è appena finita (libera)
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getAuleOccupateOra());
        // alle 9:59 vale il contrario
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, OGGI.atTime(9, 59)).getAuleOccupateOra());
    }

    @Test
    public void testStessaAulaContaUnaVolta() {
        // dati incoerenti (sovrapposizione): l'aula è comunque una sola
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), OGGI));
        prenotazioni.add(singola(new Aula("p3-01", "x", "y", 3, 10), rossi, fascia(9, 30, 10, 30), OGGI));
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getAuleOccupateOra());
    }

    @Test
    public void testPrenotazioneDiAltroGiornoNonOccupaLAula() {
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), IERI));
        assertEquals(0, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getAuleOccupateOra());
    }

    // ==================================================================
    // PERCENTUALI E AULE LIBERE
    // ==================================================================

    @Test
    public void testPercentualiComeNelMockUp() {
        // 3 aule occupate su 5: 60% di occupazione, 40% di disponibilità, 2 libere
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), OGGI));
        prenotazioni.add(singola(lab1, rossi, fascia(9, 0, 11, 0), OGGI));
        prenotazioni.add(singola(sem2, new Docente("Giulia", "Ferrari", "g.ferrari@unisa.it"), fascia(9, 0, 13, 0), OGGI));
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI);
        assertEquals(3, r.getAuleOccupateOra());
        assertEquals(2, r.getAuleLibereOra());
        assertEquals(60, r.getPercentualeOccupazione());
        assertEquals(40, r.getPercentualeDisponibilita());
    }

    @Test
    public void testPercentualeArrotondata() {
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), OGGI));
        // 1 su 3 = 33,3% -> 33
        assertEquals(33, new RiepilogoGiornata(prenotazioni, 3, ALLE_DIECI).getPercentualeOccupazione());
        // 1 su 6 = 16,7% -> 17
        assertEquals(17, new RiepilogoGiornata(prenotazioni, 6, ALLE_DIECI).getPercentualeOccupazione());
    }

    @Test
    public void testPiuAuleOccupateCheRegistrateNonDaNumeriImpossibili() {
        prenotazioni.add(singola(p301, bianchi, fascia(9, 0, 11, 0), OGGI));
        prenotazioni.add(singola(lab1, rossi, fascia(9, 0, 11, 0), OGGI));
        RiepilogoGiornata r = new RiepilogoGiornata(prenotazioni, 1, ALLE_DIECI);
        assertEquals(0, r.getAuleLibereOra());
        assertEquals(100, r.getPercentualeOccupazione());
        assertEquals(0, r.getPercentualeDisponibilita());
    }

    // ==================================================================
    // DOCENTI COINVOLTI OGGI
    // ==================================================================

    @Test
    public void testDocentiDistintiDiOggi() {
        prenotazioni.add(singola(p301, bianchi, fascia(8, 30, 10, 30), OGGI));
        prenotazioni.add(singola(lab1, bianchi, fascia(14, 0, 16, 0), OGGI));
        prenotazioni.add(singola(sem2, new Docente("Laura", "Bianchi", " L.Bianchi@UNISA.it "), fascia(16, 0, 17, 0), OGGI));
        prenotazioni.add(singola(sem2, rossi, fascia(9, 0, 11, 0), IERI));
        // Bianchi conta una volta (stessa e-mail); Rossi ha prenotazioni solo ieri
        assertEquals(1, new RiepilogoGiornata(prenotazioni, 5, ALLE_DIECI).getDocentiCoinvoltiOggi());
    }
}
