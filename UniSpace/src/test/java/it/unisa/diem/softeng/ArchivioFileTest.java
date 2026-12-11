package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test di ArchivioAccountFile, ArchivioConfigurazioneFile e SupportoFile
 *        (DF-17; NFC-14, NFC-17, NFC-19, NFC-20, NFC-21, NFC-22).
 *
 * Ogni test lavora in una cartella temporanea creata e cancellata da JUnit.
 */
public class ArchivioFileTest {

    @TempDir
    public File cartellaTemporanea;

    // ---------- metodi di utilità ----------

    private File file(String nome) {
        return new File(cartellaTemporanea, nome);
    }

    private static Account account(String nome, Ruolo ruolo) {
        String sale = HashPassword.generaSale();
        return new Account(nome, ruolo, sale, HashPassword.calcolaHash("segreta12!", sale));
    }

    // scrive direttamente il contenuto di un file, per simulare file preesistenti o danneggiati
    private static void scrivi(File file, String... righe) throws IOException {
        try (BufferedWriter scrittore = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            for (String riga : righe) {
                scrittore.write(riga);
                scrittore.newLine();
            }
        }
    }

    // legge tutte le righe di un file in UTF-8
    private static List<String> leggi(File file) throws IOException {
        List<String> righe = new ArrayList<>();
        try (BufferedReader lettore = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String riga = lettore.readLine();
            while (riga != null) {
                righe.add(riga);
                riga = lettore.readLine();
            }
        }
        return righe;
    }

    // ---------- account ----------

    /** @brief Gli account salvati e poi caricati hanno gli stessi dati. */
    @Test
    public void testAccountSalvaECarica() throws ArchivioException {
        ArchivioAccountFile archivio = new ArchivioAccountFile(file("account.txt"));
        List<Account> originali = Arrays.asList(
                account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE), account("Nicolò", Ruolo.SEGRETARIO));

        archivio.salva(originali);
        List<Account> caricati = archivio.carica();

        assertEquals(2, caricati.size());
        for (int i = 0; i < 2; i++) {
            assertEquals(originali.get(i).getNomeUtente(), caricati.get(i).getNomeUtente());
            assertEquals(originali.get(i).getRuolo(), caricati.get(i).getRuolo());
            assertEquals(originali.get(i).getSale(), caricati.get(i).getSale());
            assertEquals(originali.get(i).getHashPassword(), caricati.get(i).getHashPassword());
        }
    }

    /** @brief Il file è in UTF-8 e non contiene la password in chiaro. */
    @Test
    public void testAccountSalvaInUtf8SenzaPasswordInChiaro() throws IOException , ArchivioException{
        File fileAccount = file("account.txt");
        new ArchivioAccountFile(fileAccount).salva(Arrays.asList(account("Nicolò", Ruolo.SEGRETARIO)));

        List<String> righe = leggi(fileAccount);

        assertTrue(righe.contains("Nicolò"));
        assertFalse(righe.contains("segreta12!"));
    }

    /** @brief Un file mancante dà un elenco vuoto (primo avvio). */
    @Test
    public void testAccountCaricaFileMancante() throws ArchivioException {
        assertTrue(new ArchivioAccountFile(file("account.txt")).carica().isEmpty());
    }

    /** @brief Il salvataggio crea la cartella se non esiste. */
    @Test
    public void testAccountSalvaCreaCartella() throws ArchivioException {
        File fileAccount = new File(new File(cartellaTemporanea, "UniSpace"), "account.txt");

        new ArchivioAccountFile(fileAccount).salva(new ArrayList<Account>());

        assertTrue(fileAccount.exists());
    }

    /** @brief Un file incompleto dà un errore che nomina il file. */
    @Test
    public void testAccountCaricaFileIncompleto() throws IOException {
        File fileAccount = file("account.txt");
        scrivi(fileAccount, "2", "admin");

        ArchivioException ecc = assertThrows(ArchivioException.class,
                () -> new ArchivioAccountFile(fileAccount).carica());
        assertTrue(ecc.getMessage().contains("account.txt"));
    }

    /** @brief Un numero di account non numerico o negativo rende il file non conforme. */
    @Test
    public void testAccountCaricaNumeroNonValido() throws IOException {
        File fileAccount = file("account.txt");
        scrivi(fileAccount, "molti");
        assertThrows(ArchivioException.class, () -> new ArchivioAccountFile(fileAccount).carica());

        scrivi(fileAccount, "-1");
        assertThrows(ArchivioException.class, () -> new ArchivioAccountFile(fileAccount).carica());
    }

    /** @brief Un ruolo sconosciuto rende il file non conforme. */
    @Test
    public void testAccountCaricaRuoloSconosciuto() throws IOException {
        File fileAccount = file("account.txt");
        scrivi(fileAccount, "1", "admin", "CAPO", "sale", "hash");

        assertThrows(ArchivioException.class, () -> new ArchivioAccountFile(fileAccount).carica());
    }

    /** @brief Righe in eccesso rendono il file non conforme. */
    @Test
    public void testAccountCaricaRigheInEccesso() throws IOException {
        File fileAccount = file("account.txt");
        scrivi(fileAccount, "0", "avanzo");

        assertThrows(ArchivioException.class, () -> new ArchivioAccountFile(fileAccount).carica());
    }

    /** @brief Nomi utente duplicati (anche con maiuscole diverse) rendono il file non conforme. */
    @Test
    public void testAccountCaricaNomiDuplicati() throws IOException {
        File fileAccount = file("account.txt");
        scrivi(fileAccount, "2",
                "admin", "SEGRETARIO_AMMINISTRATORE", "sale", "hash",
                "ADMIN", "SEGRETARIO", "sale", "hash");

        assertThrows(ArchivioException.class, () -> new ArchivioAccountFile(fileAccount).carica());
    }

    // ---------- copia di sicurezza e salvataggio sicuro ----------

    /** @brief Il secondo salvataggio conserva la versione precedente nel file .bak. */
    @Test
    public void testSalvaConservaVersionePrecedenteInBak() throws IOException , ArchivioException{
        File fileAccount = file("account.txt");
        ArchivioAccountFile archivio = new ArchivioAccountFile(fileAccount);
        archivio.salva(Arrays.asList(account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE)));
        List<String> dopoIlPrimo = leggi(fileAccount);

        archivio.salva(Arrays.asList(
                account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE), account("mario", Ruolo.SEGRETARIO)));

        assertEquals(dopoIlPrimo, leggi(file("account.txt.bak")));
        assertEquals(2, archivio.carica().size());
    }

    /** @brief Un salvataggio fallito lascia il file invariato. */
    @Test
    public void testSalvaFallitoLasciaFileInvariato() throws IOException , ArchivioException{
        File fileAccount = file("account.txt");
        ArchivioAccountFile archivio = new ArchivioAccountFile(fileAccount);
        archivio.salva(Arrays.asList(account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE)));
        List<String> dopoIlPrimo = leggi(fileAccount);
        // una cartella al posto del file temporaneo impedisce la scrittura
        assertTrue(file("account.txt.tmp").mkdir());

        assertThrows(ArchivioException.class, () -> archivio.salva(Arrays.asList(
                account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE), account("mario", Ruolo.SEGRETARIO))));

        assertEquals(dopoIlPrimo, leggi(fileAccount));
    }

    // ---------- configurazione ----------

    /** @brief La configurazione salvata e poi caricata ha gli stessi dati. */
    @Test
    public void testConfigurazioneSalvaECarica() throws ArchivioException {
        ArchivioConfigurazioneFile archivio = new ArchivioConfigurazioneFile(file("configurazione.txt"));
        Configurazione originale = new Configurazione();
        originale.impostaPeriodo(LocalDate.of(2027, 9, 27), LocalDate.of(2028, 1, 28),
                Arrays.asList(LocalDate.of(2027, 12, 25), LocalDate.of(2027, 11, 1)));
        originale.impostaDominioEmail("unisa.it");

        archivio.salva(originale);
        Configurazione caricata = archivio.carica();

        assertEquals(originale.getInizioPeriodo(), caricata.getInizioPeriodo());
        assertEquals(originale.getFinePeriodo(), caricata.getFinePeriodo());
        assertEquals(originale.getFestivita(), caricata.getFestivita());
        assertEquals("unisa.it", caricata.getDominioEmail());
    }

    /** @brief Una configurazione con il solo dominio si carica come salvata. */
    @Test
    public void testConfigurazioneSalvaECaricaSoloDominio() throws ArchivioException {
        ArchivioConfigurazioneFile archivio = new ArchivioConfigurazioneFile(file("configurazione.txt"));
        Configurazione soloDominio = new Configurazione();
        soloDominio.impostaDominioEmail("unisa.it");
        archivio.salva(soloDominio);

        Configurazione caricata = archivio.carica();

        assertFalse(caricata.isPeriodoImpostato());
        assertEquals("unisa.it", caricata.getDominioEmail());
    }

    /** @brief Una configurazione senza festività né dominio si carica come salvata. */
    @Test
    public void testConfigurazioneSalvaECaricaSoloPeriodo() throws ArchivioException {
        ArchivioConfigurazioneFile archivio = new ArchivioConfigurazioneFile(file("configurazione.txt"));
        Configurazione soloPeriodo = new Configurazione();
        soloPeriodo.impostaPeriodo(LocalDate.of(2027, 9, 27), LocalDate.of(2028, 1, 28), new ArrayList<LocalDate>());
        archivio.salva(soloPeriodo);

        Configurazione caricata = archivio.carica();

        assertTrue(caricata.isPeriodoImpostato());
        assertTrue(caricata.getFestivita().isEmpty());
        assertNull(caricata.getDominioEmail());
    }

    /** @brief Un file mancante dà una configurazione vuota (primo avvio). */
    @Test
    public void testConfigurazioneCaricaFileMancante() throws ArchivioException {
        Configurazione caricata = new ArchivioConfigurazioneFile(file("configurazione.txt")).carica();

        assertFalse(caricata.isPeriodoImpostato());
        assertNull(caricata.getDominioEmail());
    }

    /** @brief Una data inesistente dà un errore che nomina il file. */
    @Test
    public void testConfigurazioneCaricaDataNonValida() throws IOException {
        File fileConfigurazione = file("configurazione.txt");
        scrivi(fileConfigurazione, "2027-02-31", "2028-01-28", "", "0");

        ArchivioException ecc = assertThrows(ArchivioException.class,
                () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());
        assertTrue(ecc.getMessage().contains("configurazione.txt"));
    }

    /** @brief Una fine non successiva all'inizio rende il file non conforme. */
    @Test
    public void testConfigurazioneCaricaFineNonSuccessiva() throws IOException {
        File fileConfigurazione = file("configurazione.txt");
        scrivi(fileConfigurazione, "2028-01-28", "2027-09-27", "", "0");

        assertThrows(ArchivioException.class, () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());
    }

    /** @brief Un dominio non valido rende il file non conforme. */
    @Test
    public void testConfigurazioneCaricaDominioNonValido() throws IOException {
        File fileConfigurazione = file("configurazione.txt");
        scrivi(fileConfigurazione, "", "", "dominio senza punto", "0");

        assertThrows(ArchivioException.class, () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());
    }

    /** @brief Un periodo con un solo estremo o festività senza periodo rendono il file non conforme. */
    @Test
    public void testConfigurazioneCaricaPeriodoIncompleto() throws IOException {
        File fileConfigurazione = file("configurazione.txt");
        scrivi(fileConfigurazione, "2027-09-27", "", "", "0");
        assertThrows(ArchivioException.class, () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());

        scrivi(fileConfigurazione, "", "", "", "1", "2027-11-01");
        assertThrows(ArchivioException.class, () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());
    }

    /** @brief Un numero di festività che non corrisponde alle righe rende il file non conforme. */
    @Test
    public void testConfigurazioneCaricaNumeroFestivitaErrato() throws IOException {
        File fileConfigurazione = file("configurazione.txt");
        scrivi(fileConfigurazione, "2027-09-27", "2028-01-28", "", "2", "2027-11-01");

        assertThrows(ArchivioException.class, () -> new ArchivioConfigurazioneFile(fileConfigurazione).carica());
    }
}
