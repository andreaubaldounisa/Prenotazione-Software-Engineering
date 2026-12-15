/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Esterno;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 *
 * @author Franc
 */
/**
 * @class AulaTest
 * @brief Suite di test unitari per la classe Aula.
 * @see Aula
 */
class AulaTest {

    /** @brief Istanza di Aula di riferimento creata in setUp(). */
    private Aula aula;

    /**
     * @brief Fixture eseguita prima di ogni caso di test.
     * @pre Nessuna.
     * @post aula è inizializzata con valori validi.
     */
    @BeforeEach
    void setUp() {
        aula = new Aula("001", "Aula Magna", "Edificio F3", 1, 120);
    }

    /**
     * @brief Verifica che il costruttore memorizzi i campi e applichi trim() alle stringhe.
     * @post I getter restituiscono i valori attesi senza spazi esterni.
     */
    @Test
    void testCostruttoreEGetter() {
        System.out.println("Test di Aula: costruttore e getter");
        Aula a = new Aula("  p3-01 ", "  Lab Informatica  ", "  Edificio F2  ", 0, 60);

        assertEquals("p3-01", a.getCodice());
        assertEquals("Lab Informatica", a.getNome());
        assertEquals("Edificio F2", a.getEdificio());
        assertEquals(0, a.getPiano());
        assertEquals(60, a.getCapienza());
    }

    /**
     * @brief Verifica che i setter aggiornino correttamente i campi e normalizzino il testo.
     * @post Tutti i campi riflettono i nuovi valori impostati.
     */
    @Test
    void testSetter() {
        System.out.println("Test di Aula: setter");
        aula.setCodice("  002  ");
        aula.setNome("  Aula Seminari  ");
        aula.setEdificio("  Edificio F1  ");
        aula.setPiano(-1);
        aula.setCapienza(85);

        assertEquals("002", aula.getCodice());
        assertEquals("Aula Seminari", aula.getNome());
        assertEquals("Edificio F1", aula.getEdificio());
        assertEquals(-1, aula.getPiano());
        assertEquals(85, aula.getCapienza());
    }

    /**
     * @brief Verifica che equals() e hashCode() confrontino il codice ignorando maiuscole e spazi esterni.
     * @post Due aule con stesso codice normalizzato risultano uguali e hanno lo stesso hashCode.
     */
    @Test
    void testEqualsEHashCode() {
        System.out.println("Test di Aula: equals e hashCode");
        Aula stessaAulaAltroCase = new Aula("  001  ", "Nome Diverso", "Altro Edificio", 2, 200);
        Aula aulaDiversa = new Aula("003", "Aula Magna", "Edificio F3", 1, 120);

        assertEquals(aula, stessaAulaAltroCase);
        assertEquals(aula.hashCode(), stessaAulaAltroCase.hashCode());
        assertNotEquals(aula, aulaDiversa);
        assertNotEquals(aula, null);
        assertNotEquals(aula, "001");
    }

    /**
     * @brief Verifica che toString() includa le informazioni principali dell'aula.
     * @post La stringa restituita non è nulla e contiene codice, nome, edificio, piano e capienza.
     */
    @Test
    void testToString() {
        System.out.println("Test di Aula: toString");
        String descrizione = aula.toString();

        assertNotNull(descrizione);
        assertTrue(descrizione.contains("001"));
        assertTrue(descrizione.contains("Aula Magna"));
        assertTrue(descrizione.contains("Edificio F3"));
        assertTrue(descrizione.contains("1"));
        assertTrue(descrizione.contains("120"));
    }
}