package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.AccessoNegatoException;
import it.unisa.diem.softeng.Eccezioni.AccountNonValidoException;
import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @brief Test di GestoreAccount (UC-01, UC-02, UC-25, UC-26, UC-27, UC-28; DF-18; NFC-17, NFC-22, NFC-24).
 */
public class GestoreAccountTest {

    private static final String PASSWORD = "segreta12!";

    private ArchivioInMemoria<List<Account>> archivio;
    private GestoreAccount gestore;

    /** @brief Fixture: gestore senza account (primo avvio) con archivio in memoria. */
    @BeforeEach
    public void setUp() {
        archivio = new ArchivioInMemoria<>();
        gestore = new GestoreAccount(new ArrayList<Account>(), archivio);
    }

    // crea l'amministratore e un segretario, e lascia autenticato l'amministratore
    private Account creaAmministratoreESegretario() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);
        gestore.accedi("admin", PASSWORD);
        return gestore.registra("mario", PASSWORD, PASSWORD);
    }

    // ---------- password (DF-18.1) ----------

    /** @brief Password valide, anche al limite minimo di 7 caratteri, con ogni carattere speciale di DF-18.1. */
    @Test
    public void testIsPasswordValidaPasswordValide() {
        assertTrue(GestoreAccount.isPasswordValida("ab12!cd"));
        assertTrue(GestoreAccount.isPasswordValida("£" + "ab12cd"));
        assertTrue(GestoreAccount.isPasswordValida(PASSWORD));
        for (char speciale : "!\"^?/&$%£\\()[]{}".toCharArray()) {
            assertTrue(GestoreAccount.isPasswordValida("abcd12" + speciale));
        }
    }

    /** @brief Password non valide. */
    @Test
    public void testIsPasswordValidaPasswordNonValide() {
        assertFalse(GestoreAccount.isPasswordValida(null));
        assertFalse(GestoreAccount.isPasswordValida("a1!"));         // troppo corta
        assertFalse(GestoreAccount.isPasswordValida("ab12!c"));      // 6 caratteri
        assertFalse(GestoreAccount.isPasswordValida("abcdef1!"));    // una sola cifra
        assertFalse(GestoreAccount.isPasswordValida("abcd12ef"));    // nessun carattere speciale
        assertFalse(GestoreAccount.isPasswordValida("abcd12#"));     // «#» non è tra i caratteri speciali
        assertFalse(GestoreAccount.isPasswordValida("abcd12="));     // «=» non è tra i caratteri speciali
    }

    // ---------- registrazione (UC-02, A-7, DF-18.2, DF-18.3) ----------

    /** @brief Il primo account è l'amministratore, il successivo un segretario. */
    @Test
    public void testRegistraPrimoAmministratoreSuccessivoSegretario() throws ArchivioException {
        assertTrue(gestore.isPrimoAvvio());
        Account admin = gestore.registra("admin", PASSWORD, PASSWORD);
        gestore.accedi("admin", PASSWORD);
        Account mario = gestore.registra("mario", PASSWORD, PASSWORD);

        assertEquals(Ruolo.SEGRETARIO_AMMINISTRATORE, admin.getRuolo());
        assertEquals(Ruolo.SEGRETARIO, mario.getRuolo());
        assertFalse(gestore.isPrimoAvvio());
    }

    /** @brief La registrazione non autentica il nuovo account. */
    @Test
    public void testRegistraNonAutentica() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);

        assertNull(gestore.getAccountCorrente());
    }

    /** @brief L'account è salvato con sale e hash, senza password in chiaro. */
    @Test
    public void testRegistraSalvaSenzaPasswordInChiaro() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);
        Account salvato = archivio.salvato.get(0);

        assertEquals(1, archivio.numeroSalvataggi);
        assertFalse(salvato.getHashPassword().contains(PASSWORD));
        assertTrue(HashPassword.verifica(PASSWORD, salvato.getSale(), salvato.getHashPassword()));
    }

    /** @brief Il nome utente è salvato senza spazi esterni. */
    @Test
    public void testRegistraNomeSenzaSpaziEsterni() throws ArchivioException {
        Account admin = gestore.registra("  admin  ", PASSWORD, PASSWORD);

        assertEquals("admin", admin.getNomeUtente());
    }

    /** @brief Nome vuoto o nullo, password debole o diversa dalla conferma sono rifiutati senza salvare. */
    @Test
    public void testRegistraDatiNonValidi() {
        assertThrows(AccountNonValidoException.class, () -> gestore.registra("   ", PASSWORD, PASSWORD));
        assertThrows(AccountNonValidoException.class, () -> gestore.registra(null, PASSWORD, PASSWORD));
        assertThrows(AccountNonValidoException.class, () -> gestore.registra("admin", "debole", "debole"));
        assertThrows(AccountNonValidoException.class, () -> gestore.registra("admin", PASSWORD, "altra12!!"));
        assertThrows(AccountNonValidoException.class, () -> gestore.registra("ad\nmin", PASSWORD, PASSWORD));

        assertEquals(0, archivio.numeroSalvataggi);
        assertTrue(gestore.isPrimoAvvio());
    }

    /** @brief Un nome già usato è rifiutato anche se scritto con maiuscole e spazi diversi. */
    @Test
    public void testRegistraNomeGiaUsato() throws ArchivioException {
        creaAmministratoreESegretario();

        assertThrows(AccountNonValidoException.class, () -> gestore.registra("  MARIO ", PASSWORD, PASSWORD));
    }

    /** @brief Dopo il primo avvio solo l'amministratore autenticato registra nuovi account. */
    @Test
    public void testRegistraSoloAmministratore() throws ArchivioException {
        creaAmministratoreESegretario();
        gestore.esci();
        assertThrows(AccessoNegatoException.class, () -> gestore.registra("luca", PASSWORD, PASSWORD));

        gestore.accedi("mario", PASSWORD);
        assertThrows(AccessoNegatoException.class, () -> gestore.registra("luca", PASSWORD, PASSWORD));
    }

    // ---------- accesso e disconnessione (UC-01, UC-28) ----------

    /** @brief L'accesso riuscito imposta l'account corrente, ignorando maiuscole e spazi nel nome. */
    @Test
    public void testAccediCredenzialiCorrette() throws ArchivioException {
        Account admin = gestore.registra("admin", PASSWORD, PASSWORD);

        assertSame(admin, gestore.accedi(" ADMIN ", PASSWORD));
        assertSame(admin, gestore.getAccountCorrente());
        assertSame(admin, gestore.accountCorrenteProperty().get());
        assertTrue(gestore.isAmministratoreAutenticato());
    }

    /** @brief Password errata e utente inesistente danno lo stesso messaggio generico. */
    @Test
    public void testAccediCredenzialiErrate() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);

        AccessoNegatoException passwordErrata =
                assertThrows(AccessoNegatoException.class, () -> gestore.accedi("admin", "sbagliata1!"));
        AccessoNegatoException utenteInesistente =
                assertThrows(AccessoNegatoException.class, () -> gestore.accedi("nessuno", PASSWORD));
        assertThrows(AccessoNegatoException.class, () -> gestore.accedi(null, null));

        assertEquals("Nome utente o password errati", passwordErrata.getMessage());
        assertEquals(passwordErrata.getMessage(), utenteInesistente.getMessage());
        assertNull(gestore.getAccountCorrente());
    }

    /** @brief Un accesso fallito non cambia l'account già connesso (UC-01, @post). */
    @Test
    public void testAccediFallitoMantieneAccountCorrente() throws ArchivioException {
        Account admin = gestore.registra("admin", PASSWORD, PASSWORD);
        gestore.accedi("admin", PASSWORD);

        assertThrows(AccessoNegatoException.class, () -> gestore.accedi("admin", "sbagliata1!"));

        assertSame(admin, gestore.getAccountCorrente());
    }

    /** @brief La disconnessione toglie l'account corrente. */
    @Test
    public void testEsci() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);
        gestore.accedi("admin", PASSWORD);

        gestore.esci();

        assertNull(gestore.getAccountCorrente());
        assertFalse(gestore.isAmministratoreAutenticato());
    }

    // ---------- elenco degli account (UC-25, NFC-24) ----------

    /** @brief L'elenco è visibile solo all'amministratore (NFC-24). */
    @Test
    public void testGetElencoAccountSoloAmministratore() throws ArchivioException {
        creaAmministratoreESegretario();
        assertEquals(2, gestore.getElencoAccount().size());

        gestore.esci();
        assertTrue(gestore.getElencoAccount().isEmpty());

        gestore.accedi("mario", PASSWORD);
        assertTrue(gestore.getElencoAccount().isEmpty());
    }

    /**
     * @brief La lista restituita è sempre la stessa vista e si aggiorna da sola:
     *        il Controller la collega alla tabella una sola volta.
     */
    @Test
    public void testGetElencoAccountSiAggiorna() throws ArchivioException {
        java.util.List<Account> elenco = gestore.getElencoAccount();
        creaAmministratoreESegretario();
        assertEquals(2, elenco.size());

        gestore.esci();
        assertTrue(elenco.isEmpty());
    }

    /** @brief L'elenco restituito non permette di modificare quello interno. */
    @Test
    public void testGetElencoAccountNonModificabile() throws ArchivioException {
        creaAmministratoreESegretario();

        assertThrows(UnsupportedOperationException.class, () -> gestore.getElencoAccount().clear());
        assertEquals(2, gestore.getElencoAccount().size());
    }

    // ---------- rimozione (UC-26, DF-18.2, NFC-24) ----------

    /** @brief L'amministratore rimuove un segretario e la modifica è salvata. */
    @Test
    public void testRimuoviSegretario() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();

        gestore.rimuovi(mario);

        assertEquals(1, gestore.getElencoAccount().size());
        assertEquals(1, archivio.salvato.size());
    }

    /** @brief L'amministratore non può rimuovere sé stesso. */
    @Test
    public void testRimuoviAmministratore() throws ArchivioException {
        creaAmministratoreESegretario();
        Account admin = gestore.getAccountCorrente();

        assertThrows(AccountNonValidoException.class, () -> gestore.rimuovi(admin));
    }

    /** @brief Un segretario non può rimuovere account. */
    @Test
    public void testRimuoviDaSegretario() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        gestore.esci();
        gestore.accedi("mario", PASSWORD);

        assertThrows(AccessoNegatoException.class, () -> gestore.rimuovi(mario));
        assertEquals(2, archivio.salvato.size());
    }

    /** @brief Rimuovere un account non registrato o nullo è un errore. */
    @Test
    public void testRimuoviAccountNonPresente() throws ArchivioException {
        creaAmministratoreESegretario();
        Account estraneo = new Account("estraneo", Ruolo.SEGRETARIO, "s", "h");

        assertThrows(AccountNonValidoException.class, () -> gestore.rimuovi(estraneo));
        assertThrows(AccountNonValidoException.class, () -> gestore.rimuovi(null));
    }

    // ---------- ripristino password (UC-27, NFC-24) ----------

    /** @brief Il ripristino cambia sale e hash e permette l'accesso con la nuova password. */
    @Test
    public void testRipristinaPassword() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        String vecchioSale = mario.getSale();
        String vecchioHash = mario.getHashPassword();

        gestore.ripristinaPassword(mario, "nuova99$$");

        assertFalse(vecchioSale.equals(mario.getSale()));
        assertFalse(vecchioHash.equals(mario.getHashPassword()));
        assertTrue(HashPassword.verifica("nuova99$$", mario.getSale(), mario.getHashPassword()));
        gestore.esci();
        assertSame(mario, gestore.accedi("mario", "nuova99$$"));
    }

    /** @brief Password non valida e account dell'amministratore sono rifiutati. */
    @Test
    public void testRipristinaPasswordDatiNonValidi() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        Account admin = gestore.getAccountCorrente();

        assertThrows(AccountNonValidoException.class, () -> gestore.ripristinaPassword(mario, "debole"));
        assertThrows(AccountNonValidoException.class, () -> gestore.ripristinaPassword(admin, "nuova99$$"));
        assertTrue(HashPassword.verifica(PASSWORD, mario.getSale(), mario.getHashPassword()));
    }

    /** @brief Un segretario non può ripristinare le password. */
    @Test
    public void testRipristinaPasswordDaSegretario() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        gestore.esci();
        gestore.accedi("mario", PASSWORD);

        assertThrows(AccessoNegatoException.class, () -> gestore.ripristinaPassword(mario, "nuova99$$"));
    }

    // ---------- salvataggio senza effetti parziali (NFC-17) ----------

    /** @brief Se il salvataggio fallisce la registrazione non modifica l'elenco. */
    @Test
    public void testRegistraSalvataggioFallito() throws ArchivioException {
        gestore.registra("admin", PASSWORD, PASSWORD);
        gestore.accedi("admin", PASSWORD);
        archivio.fallisce = true;

        assertThrows(ArchivioException.class, () -> gestore.registra("mario", PASSWORD, PASSWORD));

        assertEquals(1, gestore.getElencoAccount().size());
        assertEquals(1, archivio.salvato.size());
    }

    /** @brief Se il salvataggio fallisce la rimozione non modifica l'elenco. */
    @Test
    public void testRimuoviSalvataggioFallito() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        archivio.fallisce = true;

        assertThrows(ArchivioException.class, () -> gestore.rimuovi(mario));

        assertEquals(2, gestore.getElencoAccount().size());
    }

    /** @brief Se il salvataggio fallisce il ripristino rimette le vecchie credenziali. */
    @Test
    public void testRipristinaPasswordSalvataggioFallito() throws ArchivioException {
        Account mario = creaAmministratoreESegretario();
        archivio.fallisce = true;

        assertThrows(ArchivioException.class, () -> gestore.ripristinaPassword(mario, "nuova99$$"));

        assertTrue(HashPassword.verifica(PASSWORD, mario.getSale(), mario.getHashPassword()));
    }
}
