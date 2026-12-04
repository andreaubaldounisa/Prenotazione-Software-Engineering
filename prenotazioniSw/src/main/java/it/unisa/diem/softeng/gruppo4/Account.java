package it.unisa.diem.softeng.gruppo4;

/**
 * @brief Account di un segretario: nome utente, ruolo e credenziali (DF-18).
 *
 * La password in chiaro non è memorizzata: si conservano solo sale e hash (NFC-22).
 */
public class Account {

    private final String nomeUtente;
    private final Ruolo ruolo;
    private String sale;
    private String hashPassword;

    /** @pre nomeUtente non vuoto; ruolo, sale e hashPassword non null */
    public Account(String nomeUtente, Ruolo ruolo, String sale, String hashPassword) {
        this.nomeUtente = nomeUtente;
        this.ruolo = ruolo;
        this.sale = sale;
        this.hashPassword = hashPassword;
    }

    public String getNomeUtente() {
        return nomeUtente;
    }

    public Ruolo getRuolo() {
        return ruolo;
    }

    public String getSale() {
        return sale;
    }

    public String getHashPassword() {
        return hashPassword;
    }

    /**
     * @brief Sostituisce le credenziali (ripristino password, UC-27).
     * @post getSale() == sale e getHashPassword() == hashPassword
     */
    public void impostaCredenziali(String sale, String hashPassword) {
        this.sale = sale;
        this.hashPassword = hashPassword;
    }

    public boolean isAmministratore() {
        return ruolo == Ruolo.SEGRETARIO_AMMINISTRATORE;
    }

    @Override
    public String toString() {
        return nomeUtente;
    }
}
