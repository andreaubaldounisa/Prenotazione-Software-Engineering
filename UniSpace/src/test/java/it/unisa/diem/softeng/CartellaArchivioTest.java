package it.unisa.diem.softeng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test di CartellaArchivio: posizione dei file e controlli all'avvio (NFC-14, NFC-18, NFC-19).
 *
 * Ogni test lavora in una cartella temporanea creata da JUnit, mai nella home dell'utente.
 */
public class CartellaArchivioTest {

    @TempDir
    File cartellaTemporanea;

    private File cartellaUniSpace;
    private CartellaArchivio cartella;
    private File fileAccount;
    private File fileConfigurazione;
    private List<File> fileArchivio;

    @BeforeEach
    public void setUp() {
        cartellaUniSpace = new File(cartellaTemporanea, CartellaArchivio.NOME_CARTELLA);
        cartella = new CartellaArchivio(cartellaUniSpace);
        fileAccount = cartella.file("account.txt");
        fileConfigurazione = cartella.file("configurazione.txt");
        fileArchivio = Arrays.asList(fileAccount, fileConfigurazione);
    }

    private static void scrivi(File file, String contenuto) throws IOException {
        Files.write(file.toPath(), contenuto.getBytes(StandardCharsets.UTF_8));
    }

    // ==================================================================
    // COSTRUTTORE E POSIZIONE DEI FILE
    // ==================================================================

    @Test
    public void testCostruttoreRifiutaCartellaNull() {
        assertThrows(IllegalArgumentException.class, () -> new CartellaArchivio(null));
    }

    @Test
    public void testPredefinitaStaNellaHomeDellUtente() {
        File attesa = new File(System.getProperty("user.home"), "UniSpace");
        assertEquals(attesa, CartellaArchivio.predefinita().getCartella());
    }

    @Test
    public void testFileStaNellaCartella() {
        assertEquals(new File(cartellaUniSpace, "account.txt"), fileAccount);
    }

    @Test
    public void testFileRifiutaNomeNullOVuoto() {
        assertThrows(IllegalArgumentException.class, () -> cartella.file(null));
        assertThrows(IllegalArgumentException.class, () -> cartella.file("   "));
    }

    // ==================================================================
    // PRIMO AVVIO (NFC-14, NFC-18)
    // ==================================================================

    @Test
    public void testPrimoAvvioSenzaCartellaLaCreaERestituisceTrue() throws ArchivioException {
        assertFalse(cartellaUniSpace.exists());
        assertTrue(cartella.preparaAvvio(fileArchivio));
        assertTrue(cartellaUniSpace.isDirectory());
    }

    @Test
    public void testPrimoAvvioConCartellaVuotaRestituisceTrue() throws ArchivioException {
        assertTrue(cartellaUniSpace.mkdirs());
        assertTrue(cartella.preparaAvvio(fileArchivio));
    }

    @Test
    public void testPrimoAvvioNonCreaFile() throws ArchivioException {
        cartella.preparaAvvio(fileArchivio);
        assertFalse(fileAccount.exists());
        assertFalse(fileConfigurazione.exists());
    }

    // ==================================================================
    // ARCHIVIO COMPLETO
    // ==================================================================

    @Test
    public void testArchivioCompletoRestituisceFalse() throws ArchivioException, IOException {
        assertTrue(cartellaUniSpace.mkdirs());
        scrivi(fileAccount, "0\n");
        scrivi(fileConfigurazione, "\n\n\n0\n");
        assertFalse(cartella.preparaAvvio(fileArchivio));
    }

    @Test
    public void testArchivioCompletoNonModificaIFile() throws ArchivioException, IOException {
        assertTrue(cartellaUniSpace.mkdirs());
        scrivi(fileAccount, "0\n");
        scrivi(fileConfigurazione, "\n\n\n0\n");
        byte[] primaAccount = Files.readAllBytes(fileAccount.toPath());
        byte[] primaConfigurazione = Files.readAllBytes(fileConfigurazione.toPath());

        cartella.preparaAvvio(fileArchivio);

        assertTrue(Arrays.equals(primaAccount, Files.readAllBytes(fileAccount.toPath())));
        assertTrue(Arrays.equals(primaConfigurazione, Files.readAllBytes(fileConfigurazione.toPath())));
    }

    // ==================================================================
    // ARCHIVIO INCOMPLETO (NFC-19)
    // ==================================================================

    @Test
    public void testMancaIlFileAccountLanciaEccezioneConIlNome() throws IOException {
        assertTrue(cartellaUniSpace.mkdirs());
        scrivi(fileConfigurazione, "\n\n\n0\n");

        ArchivioException e = assertThrows(ArchivioException.class, () -> cartella.preparaAvvio(fileArchivio));
        assertTrue(e.getMessage().contains("account.txt"));
        assertFalse(e.getMessage().contains("configurazione.txt"));
    }

    @Test
    public void testArchivioIncompletoNonCreaIlFileMancante() throws IOException {
        assertTrue(cartellaUniSpace.mkdirs());
        scrivi(fileAccount, "0\n");

        assertThrows(ArchivioException.class, () -> cartella.preparaAvvio(fileArchivio));
        assertFalse(fileConfigurazione.exists());
    }

    @Test
    public void testUnaCartellaAlPostoDelFileContaComeMancante() throws IOException {
        assertTrue(cartellaUniSpace.mkdirs());
        scrivi(fileAccount, "0\n");
        assertTrue(fileConfigurazione.mkdir());

        ArchivioException e = assertThrows(ArchivioException.class, () -> cartella.preparaAvvio(fileArchivio));
        assertTrue(e.getMessage().contains("configurazione.txt"));
    }

    @Test
    public void testPercorsoCheNonECartellaLanciaEccezione() throws IOException {
        scrivi(cartellaUniSpace, "non sono una cartella");
        assertThrows(ArchivioException.class, () -> cartella.preparaAvvio(fileArchivio));
    }

    // ==================================================================
    // PRECONDIZIONI
    // ==================================================================

    @Test
    public void testPreparaAvvioRifiutaElencoNonValido() {
        assertThrows(IllegalArgumentException.class, () -> cartella.preparaAvvio(null));
        assertThrows(IllegalArgumentException.class, () -> cartella.preparaAvvio(Collections.<File>emptyList()));
        assertThrows(IllegalArgumentException.class, () -> cartella.preparaAvvio(Arrays.asList(fileAccount, null)));
    }
}
