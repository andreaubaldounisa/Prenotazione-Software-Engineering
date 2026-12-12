package it.unisa.diem.softeng.Notifica;

/**
 * @brief Contiene i parametri di configurazione per l'uso di un mail server (NFC-25, NFC-28).
 * @invariant porta >= 0
 * @see NFC-25
 * @see NFC-28
 * @author Andrea Ubaldo Buscetto
 */
public class ConfigurazioneMail
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final String host;
    private final int porta;
    private final String mittente;
    private final String utente;
    private final String password;

    /**
     * @brief Costruttore che legge i parametri del mail server dal file specificato.
     * @param[in] fileConfigurazione File contenente i parametri di configurazione.
     * @pre Nessuna.
     * @post Viene creata ed inizializzata un'istanza della classe.
     */
    public ConfigurazioneMail()
    {
        //Bisogna leggere dal file di configurazione i dati!!
        this.host = "smtp.gmail.com";
        this.porta = 587;
        this.mittente = "unispaceemail@gmail.com";
        this.utente = "unispaceemail@gmail.com";
        this.password = "mdsk bvio knjc uqyj";
    }

    /*
    ===========================================
    Getter degli attributi della classe:
    ===========================================
    */
    /**
     * @brief Getter dell'host del mail server.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Host del server.
     */
    public String getHost()
    {
        return this.host;
    }

    /**
     * @brief Getter della porta del mail server.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Porta del server.
     */
    public int getPorta()
    {
        return this.porta;
    }

    /**
     * @brief Getter dell'indirizzo e-mail del mittente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Indirizzo mittente.
     */
    public String getMittente()
    {
        return this.mittente;
    }

    /**
     * @brief Getter del nome utente per l'autenticazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Utente del mail server.
     */
    public String getUtente()
    {
        return this.utente;
    }

    /**
     * @brief Getter della password per l'autenticazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Password del mail server.
     */
    String getPassword()
    {
        return this.password;
    }
}