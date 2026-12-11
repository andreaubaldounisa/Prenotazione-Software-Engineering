package it.unisa.diem.softeng;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * @brief Test di Account e Ruolo (DF-18, DF-18.1, A-2).
 */
public class AccountTest {

    /** @brief I getter restituiscono i dati passati al costruttore. */
    @Test
    public void testAccountGetter() {
        Account account = new Account("mario", Ruolo.SEGRETARIO, "sale", "hash");

        assertEquals("mario", account.getNomeUtente());
        assertEquals(Ruolo.SEGRETARIO, account.getRuolo());
        assertEquals("sale", account.getSale());
        assertEquals("hash", account.getHashPassword());
    }

    /** @brief Nome vuoto, ruolo, sale o hash mancanti violano la precondizione. */
    @Test
    public void testAccountPrecondizioni() {
        assertThrows(IllegalArgumentException.class, () -> new Account(null, Ruolo.SEGRETARIO, "s", "h"));
        assertThrows(IllegalArgumentException.class, () -> new Account("  ", Ruolo.SEGRETARIO, "s", "h"));
        assertThrows(IllegalArgumentException.class, () -> new Account("mario", null, "s", "h"));
        assertThrows(IllegalArgumentException.class, () -> new Account("mario", Ruolo.SEGRETARIO, null, "h"));
        assertThrows(IllegalArgumentException.class, () -> new Account("mario", Ruolo.SEGRETARIO, "s", ""));
    }

    /** @brief impostaCredenziali sostituisce sale e hash. */
    @Test
    public void testImpostaCredenziali() {
        Account account = new Account("mario", Ruolo.SEGRETARIO, "sale", "hash");

        account.impostaCredenziali("nuovoSale", "nuovoHash");

        assertEquals("nuovoSale", account.getSale());
        assertEquals("nuovoHash", account.getHashPassword());
    }

    /** @brief isAmministratore è vero solo per il Segretario Amministratore. */
    @Test
    public void testIsAmministratore() {
        assertTrue(new Account("admin", Ruolo.SEGRETARIO_AMMINISTRATORE, "s", "h").isAmministratore());
        assertFalse(new Account("mario", Ruolo.SEGRETARIO, "s", "h").isAmministratore());
    }

    /** @brief PER_NOME_UTENTE ordina alfabeticamente ignorando le maiuscole (A-2). */
    @Test
    public void testPerNomeUtente() {
        Account luca = new Account("luca", Ruolo.SEGRETARIO, "s", "h");
        Account anna = new Account("Anna", Ruolo.SEGRETARIO, "s", "h");
        Account mario = new Account("MARIO", Ruolo.SEGRETARIO, "s", "h");
        List<Account> elenco = new ArrayList<>(Arrays.asList(luca, mario, anna));

        Collections.sort(elenco, Account.PER_NOME_UTENTE);

        assertEquals(Arrays.asList(anna, luca, mario), elenco);
    }

    /** @brief toString restituisce il nome utente, mai sale o hash. */
    @Test
    public void testToString() {
        assertEquals("mario", new Account("mario", Ruolo.SEGRETARIO, "sale", "hash").toString());
    }

    /** @brief Il ruolo mostra l'etichetta dell'interfaccia. */
    @Test
    public void testRuoloToString() {
        assertEquals("Segretario", Ruolo.SEGRETARIO.toString());
        assertEquals("Segretario Amministratore", Ruolo.SEGRETARIO_AMMINISTRATORE.toString());
    }
}
