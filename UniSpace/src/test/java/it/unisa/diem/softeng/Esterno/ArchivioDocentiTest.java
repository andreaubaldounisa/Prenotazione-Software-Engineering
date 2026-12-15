/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Esterno;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.diem.softeng.Configurazione;
import it.unisa.diem.softeng.CriterioOrdinamento;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.DocenteNonValidoException;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * @class ArchivioDocentiTest
 * @brief Suite di test unitari per la classe ArchivioDocenti.
 * @see ArchivioDocenti
 * @see Docente
 */
class ArchivioDocentiTest {

    @TempDir
    Path tempDir;

    private File fileArchivio;
    private Configurazione configurazione;
    private ArchivioDocenti archivio;
    private Docente docentePrincipale;

    @BeforeEach
    void setUp() {
        fileArchivio = tempDir.resolve("docenti.bin").toFile();
        configurazione = new Configurazione();
        archivio = new ArchivioDocenti(fileArchivio, configurazione);
        docentePrincipale = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
    }

    @Test
    void testCostruttoreArgomentiNulli() {
        assertThrows(IllegalArgumentException.class, () -> new ArchivioDocenti(null, configurazione));
        assertThrows(IllegalArgumentException.class, () -> new ArchivioDocenti(fileArchivio, null));
    }

    @Test
    void testCaricaDaFileAssente() throws ArchivioException {
        archivio.caricaDaFile();
        assertTrue(archivio.getListaDocenti(CriterioOrdinamento.COGNOME).isEmpty());
    }

    @Test
    void testSalvaECaricaDaFile() throws Exception {
        Docente secondo = new Docente("Luca", "Bianchi", "l.bianchi@unisa.it");
        archivio.aggiungiDocente(docentePrincipale);
        archivio.aggiungiDocente(secondo);

        ArchivioDocenti ricaricato = new ArchivioDocenti(fileArchivio, configurazione);
        ricaricato.caricaDaFile();

        List<Docente> caricati = ricaricato.getListaDocenti(CriterioOrdinamento.COGNOME);
        assertEquals(2, caricati.size());
        assertEquals(secondo, caricati.get(0));
        assertEquals(docentePrincipale, caricati.get(1));
    }

    @Test
    void testCaricaDaFileFormatoNonConforme() throws Exception {
        Files.write(fileArchivio.toPath(), Arrays.asList("2", "riga-incompleta"), StandardCharsets.UTF_8);
        assertThrows(ArchivioException.class, () -> archivio.caricaDaFile());
    }

    @Test
    void testAggiungiDocenteValido() throws Exception {
        archivio.aggiungiDocente(docentePrincipale);
        assertNotNull(archivio.cercaPerEmail("M.ROSSI@UNISA.IT"));
        assertEquals(1, archivio.getListaDocenti(CriterioOrdinamento.COGNOME).size());
        assertTrue(fileArchivio.exists());
    }

    @Test
    void testAggiungiDocenteDuplicatoONonValido() throws Exception {
        archivio.aggiungiDocente(docentePrincipale);
        assertThrows(DocenteNonValidoException.class,
                () -> archivio.aggiungiDocente(new Docente("Luigi", "Rossi", "  m.rossi@unisa.it ")));
        assertThrows(DocenteNonValidoException.class,
                () -> archivio.aggiungiDocente(new Docente("", "Verdi", "l.verdi@unisa.it")));
        assertThrows(DocenteNonValidoException.class,
                () -> archivio.aggiungiDocente(new Docente("Luca", "", "l.verdi@unisa.it")));
    }

    @Test
    void testModificaDocenteCambioEmail() throws Exception {
        archivio.aggiungiDocente(docentePrincipale);
        Docente aggiornato = new Docente("Mario", "Rossi", "mario.rossi@unisa.it");
        archivio.modificaDocente("m.rossi@unisa.it", aggiornato);

        assertNull(archivio.cercaPerEmail("m.rossi@unisa.it"));
        assertSame(docentePrincipale, archivio.cercaPerEmail("mario.rossi@unisa.it"));
        assertEquals("mario.rossi@unisa.it", docentePrincipale.getEmail());
    }

    @Test
    void testModificaDocenteEmailInUso() throws Exception {
        archivio.aggiungiDocente(docentePrincipale);
        archivio.aggiungiDocente(new Docente("Anna", "Bianchi", "a.bianchi@unisa.it"));

        Docente modifica = new Docente("Mario", "Rossi", "a.bianchi@unisa.it");
        assertThrows(DocenteNonValidoException.class,
                () -> archivio.modificaDocente("m.rossi@unisa.it", modifica));
    }

    @Test
    void testRimuoviDocente() throws Exception {
        archivio.aggiungiDocente(docentePrincipale);
        archivio.rimuoviDocente("m.rossi@unisa.it");

        assertNull(archivio.cercaPerEmail("m.rossi@unisa.it"));
        assertTrue(archivio.getListaDocenti(CriterioOrdinamento.COGNOME).isEmpty());
        assertThrows(DocenteNonValidoException.class,
                () -> archivio.rimuoviDocente("m.rossi@unisa.it"));
    }

    @Test
    void testOrdinamentoERicerca() throws Exception {
        Docente bianchi = new Docente("Zeno", "Bianchi", "z.bianchi@unisa.it");
        Docente verdi = new Docente("Anna", "Verdi", "a.verdi@unisa.it");
        archivio.aggiungiDocente(verdi);
        archivio.aggiungiDocente(bianchi);

        List<Docente> perCognome = archivio.getListaDocenti(CriterioOrdinamento.COGNOME);
        assertEquals(bianchi, perCognome.get(0));
        assertEquals(verdi, perCognome.get(1));

        List<Docente> perNome = archivio.getListaDocenti(CriterioOrdinamento.NOME);
        assertEquals(verdi, perNome.get(0));
        assertEquals(bianchi, perNome.get(1));

        List<Docente> trovati = archivio.cercaPerCognome("  VERDI ");
        assertEquals(1, trovati.size());
        assertEquals(verdi, trovati.get(0));
    }
}
