/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Esterno;

import static org.junit.jupiter.api.Assertions.*;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import it.unisa.diem.softeng.Eccezioni.AulaNonValidaException;
import it.unisa.diem.softeng.Eccezioni.ValidazioneException;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
/**
 *
 * @author Franc
 */
/**
 * @class ArchivioAuleTest
 * @brief Suite di test unitari per la classe ArchivioAule.
 * @see ArchivioAule
 * @see Aula
 */
class ArchivioAuleTest {

    /** @brief Directory temporanea gestita da JUnit per i file di archivio e backup. */
    @TempDir
    Path tempDir;

    /** @brief File principale dell'archivio aule per il test corrente. */
    private File fileArchivio;

    /** @brief Istanza sotto test di ArchivioAule. */
    private ArchivioAule archivio;

    /** @brief Aula di esempio riutilizzata nei casi di test. */
    private Aula aulaPrincipale;

    /**
     * @brief Fixture eseguita prima di ogni test.
     * @pre tempDir è inizializzata da JUnit.
     * @post fileArchivio e archivio sono pronti in una directory isolata.
     */
    @BeforeEach
    void setUp() {
        fileArchivio = tempDir.resolve("aule.txt").toFile();
        archivio = new ArchivioAule(fileArchivio);
        aulaPrincipale = new Aula("001", "Aula Magna", "Edificio F3", 1, 120);
    }

    /**
     * @brief Verifica che il costruttore rifiuti un file nullo.
     * @post Viene sollevata IllegalArgumentException.
     */
    @Test
    void testArchivioAuleFileNullo() {
        System.out.println("Test di ArchivioAule: fileArchivio nullo");
        assertThrows(IllegalArgumentException.class, () -> new ArchivioAule(null));
    }

    /**
     * @brief Verifica che collega() rifiuti un registro prenotazioni nullo.
     * @post Viene sollevata IllegalArgumentException.
     */
    @Test
    void testCollegaRegistroNullo() {
        System.out.println("Test di collega: registro nullo");
        assertThrows(IllegalArgumentException.class, () -> archivio.collega(null));
    }

    /**
     * @brief Verifica caricaDaFile() quando il file dell'archivio non esiste ancora.
     * @throws ArchivioException In caso di errore di I/O.
     * @post L'archivio rimane vuoto senza sollevare eccezioni.
     */
    @Test
    void testCaricaDaFileAssente() throws ArchivioException {
        System.out.println("Test di caricaDaFile: file assente");
        archivio.caricaDaFile();
        assertTrue(archivio.getTutteLeAule().isEmpty());
    }

    /**
     * @brief Verifica il ciclo salvaSuFile() e caricaDaFile() su file valido.
     * @throws Exception In caso di errore di I/O o validazione.
     * @post Le aule ricaricate corrispondono a quelle salvate.
     */
    @Test
    void testSalvaECaricaDaFile() throws Exception {
        System.out.println("Test di salvaSuFile e caricaDaFile: archivio valido");
        Aula lab = new Aula("L1", "Laboratorio 1", "Edificio F2", 0, 45);
        archivio.aggiungiAula(aulaPrincipale);
        archivio.aggiungiAula(lab);

        ArchivioAule nuovoArchivio = new ArchivioAule(fileArchivio);
        nuovoArchivio.caricaDaFile();

        List<Aula> caricate = nuovoArchivio.getTutteLeAule();
        assertEquals(2, caricate.size());
        assertEquals(aulaPrincipale, caricate.get(0));
        assertEquals(lab, caricate.get(1));
    }

    /**
     * @brief Verifica che caricaDaFile() sollevi ArchivioException se il file è malformato.
     * @throws Exception In caso di errore durante la scrittura del file di prova.
     * @post Viene sollevata ArchivioException.
     */
    @Test
    void testCaricaDaFileFormatoNonConforme() throws Exception {
        System.out.println("Test di caricaDaFile: formato non conforme");
        Files.write(fileArchivio.toPath(), Arrays.asList("2", "riga-incompleta"), StandardCharsets.UTF_8);

        assertThrows(ArchivioException.class, () -> archivio.caricaDaFile());
    }

    /**
     * @brief Verifica l'inserimento di una nuova aula valida.
     * @throws Exception In caso di errore di validazione o salvataggio.
     * @post L'aula è presente in archivio e il file esiste su disco.
     */
    @Test
    void testAggiungiAulaValida() throws Exception {
        System.out.println("Test di aggiungiAula: aula valida");
        archivio.aggiungiAula(aulaPrincipale);

        assertTrue(archivio.esisteCodice("001"));
        assertEquals(1, archivio.getTutteLeAule().size());
        assertTrue(fileArchivio.exists());
    }

    /**
     * @brief Verifica che aggiungiAula() rifiuti codici duplicati (anche con maiuscole/spazi) e capienze non valide.
     * @throws Exception In caso di errore nel primo inserimento.
     * @post Viene sollevata AulaNonValidaException nei casi non validi.
     */
    @Test
    void testAggiungiAulaNonValidaODuplicata() throws Exception {
        System.out.println("Test di aggiungiAula: codice duplicato o capienza non valida");
        archivio.aggiungiAula(aulaPrincipale);

        assertThrows(AulaNonValidaException.class,
                () -> archivio.aggiungiAula(new Aula("  001 ", "Duplicata", "F3", 1, 80)));
        assertThrows(AulaNonValidaException.class,
                () -> archivio.aggiungiAula(new Aula("002", "Capienza zero", "F3", 1, 0)));
    }

    /**
     * @brief Verifica che modificaAula() aggiorni l'istanza esistente senza perderne il riferimento.
     * @throws Exception In caso di errore di validazione o persistenza.
     * @post L'istanza originale risulta aggiornata e persistita su file.
     */
    @Test
    void testModificaAulaInPlace() throws Exception {
        System.out.println("Test di modificaAula: modifica in-place");
        archivio.aggiungiAula(aulaPrincipale);

        Aula aggiornata = new Aula("001-BIS", "Aula Magna Rinnovata", "Edificio F1", 2, 150);
        archivio.modificaAula("001", aggiornata);

        assertSame(aulaPrincipale, archivio.cercaPerCodice("001-BIS"));
        assertEquals("Aula Magna Rinnovata", aulaPrincipale.getNome());
        assertEquals(2, aulaPrincipale.getPiano());
        assertEquals(150, aulaPrincipale.getCapienza());
    }

    /**
     * @brief Verifica che modificaAula() rifiuti un nuovo codice già usato da un'altra aula.
     * @throws Exception In caso di errore nell'inserimento iniziale.
     * @post Viene sollevata AulaNonValidaException.
     */
    @Test
    void testModificaAulaCodiceInUso() throws Exception {
        System.out.println("Test di modificaAula: codice già in uso");
        archivio.aggiungiAula(aulaPrincipale);
        archivio.aggiungiAula(new Aula("002", "Aula B", "F3", 0, 60));

        Aula modifica = new Aula("002", "Nuovo Nome", "F3", 1, 100);
        assertThrows(AulaNonValidaException.class, () -> archivio.modificaAula("001", modifica));
    }

    /**
     * @brief Verifica rimuoviAula() su un'aula senza prenotazioni attive.
     * @throws Exception In caso di errore di validazione o persistenza.
     * @post L'aula viene rimossa dall'archivio.
     */
    @Test
    void testRimuoviAulaValida() throws Exception {
        System.out.println("Test di rimuoviAula: rimozione valida");
        archivio.aggiungiAula(aulaPrincipale);

        archivio.rimuoviAula("001");

        assertFalse(archivio.esisteCodice("001"));
        assertTrue(archivio.getTutteLeAule().isEmpty());
    }

    /**
     * @brief Verifica cercaAule() per codice, nome e capienza minima, inclusa capienza non numerica.
     * @throws Exception In caso di errore nell'inserimento iniziale.
     * @post I risultati corrispondono ai criteri attesi o sollevano AulaNonValidaException.
     */
    @Test
    void testCercaAule() throws Exception {
        System.out.println("Test di cercaAule: vari criteri");
        archivio.aggiungiAula(aulaPrincipale);
        archivio.aggiungiAula(new Aula("LAB2", "Lab Reti", "Edificio F2", -1, 35));

        assertEquals(1, archivio.cercaAule(CriterioRicercaAule.CODICE, "lab2").size());
        assertEquals(1, archivio.cercaAule(CriterioRicercaAule.NOME, "aula magna").size());
        assertEquals(1, archivio.cercaAule(CriterioRicercaAule.CAPIENZA_MINIMA, "100").size());
        assertThrows(AulaNonValidaException.class,
                () -> archivio.cercaAule(CriterioRicercaAule.CAPIENZA_MINIMA, "non-un-numero"));
    }

    /**
     * @brief Verifica cercaAuleDisponibili() sui vincoli di giorno (domenica) e fascia oraria.
     * @throws Exception In caso di errore nell'inserimento iniziale.
     * @post Vengono sollevate AulaNonValidaException per dati non validi e restituite le aule libere per data/ora valide.
     */
    @Test
    void testCercaAuleDisponibili() throws Exception {
        System.out.println("Test di cercaAuleDisponibili: validazione data e fascia");
        archivio.aggiungiAula(aulaPrincipale);

        LocalDate domenica = LocalDate.of(2026, 12, 20);
        assertThrows(AulaNonValidaException.class,
                () -> archivio.cercaAuleDisponibili(domenica, LocalTime.of(9, 0), LocalTime.of(10, 0)));

        LocalDate lunedi = LocalDate.of(2026, 12, 21);
        assertThrows(AulaNonValidaException.class,
                () -> archivio.cercaAuleDisponibili(lunedi, LocalTime.of(11, 0), LocalTime.of(9, 0)));

        List<Aula> libere = archivio.cercaAuleDisponibili(lunedi, LocalTime.of(9, 0), LocalTime.of(10, 0));
        assertEquals(1, libere.size());
        assertEquals(aulaPrincipale, libere.get(0));
    }

    /**
     * @brief Verifica che getTutteLeAule() restituisca una lista non modificabile.
     * @throws ValidazioneException Se l'inserimento fallisce.
     * @throws ArchivioException Se il salvataggio fallisce.
     * @post Il tentativo di modifica esterna solleva UnsupportedOperationException.
     */
    @Test
    void testGetTutteLeAuleNonModificabile() throws ValidazioneException, ArchivioException {
        System.out.println("Test di getTutteLeAule: lista non modificabile");
        archivio.aggiungiAula(aulaPrincipale);

        List<Aula> lista = archivio.getTutteLeAule();
        assertThrows(UnsupportedOperationException.class, () -> lista.add(aulaPrincipale));
    }
}