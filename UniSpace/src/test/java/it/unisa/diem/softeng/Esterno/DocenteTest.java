/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Esterno;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * @class DocenteTest
 * @brief Suite di test unitari per la classe Docente.
 * @see Docente
 */
class DocenteTest {

    @Test
    void testCostruttoreEAccessori() {
        Docente d = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        assertEquals("Mario", d.getNome());
        assertEquals("Rossi", d.getCognome());
        assertEquals("m.rossi@unisa.it", d.getEmail());

        d.setNome("Luigi");
        d.setCognome("Verdi");
        d.setEmail("l.verdi@unisa.it");
        assertEquals("Luigi", d.getNome());
        assertEquals("Verdi", d.getCognome());
        assertEquals("l.verdi@unisa.it", d.getEmail());
    }

    @Test
    void testEqualsEHashCodeNormalizzatiPerEmail() {
        Docente d1 = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        Docente d2 = new Docente("Altro", "Nome", "  M.ROSSI@UNISA.IT  ");
        Docente d3 = new Docente("Mario", "Rossi", "m.rossi2@unisa.it");

        assertEquals(d1, d2);
        assertEquals(d1.hashCode(), d2.hashCode());
        assertNotEquals(d1, d3);
        assertNotEquals(d1, null);
        assertNotEquals(d1, "m.rossi@unisa.it");
    }

    @Test
    void testToStringContieneCampi() {
        Docente d = new Docente("Anna", "Bianchi", "a.bianchi@unisa.it");
        String testo = d.toString();
        assertNotNull(testo);
        assertTrue(testo.contains("Anna"));
        assertTrue(testo.contains("Bianchi"));
        assertTrue(testo.contains("a.bianchi@unisa.it"));
    }
}
