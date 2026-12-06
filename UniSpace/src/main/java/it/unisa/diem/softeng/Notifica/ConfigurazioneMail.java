package it.unisa.diem.softeng.Notifica;

import java.io.File;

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
    private String host;
    private int porta;
    private String mittente;
    private String utente;
    private String password;

    /**
     * @brief Costruttore che legge i parametri del mail server dal file specificato.
     * @param[in] fileConfigurazione File contenente i parametri di configurazione.
     * @pre Nessuna.
     * @post Viene creata ed inizializzata un'istanza della classe.
     */
    public ConfigurazioneMail(File fileConfigurazione)
    {
        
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
        
    }

    /**
     * @brief Getter della porta del mail server.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Porta del server.
     */
    public int getPorta()
    {
        
    }

    /**
     * @brief Getter dell'indirizzo e-mail del mittente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Indirizzo mittente.
     */
    public String getMittente()
    {
        
    }

    /**
     * @brief Getter del nome utente per l'autenticazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Utente del mail server.
     */
    public String getUtente()
    {
        
    }

    /**
     * @brief Getter della password per l'autenticazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Password del mail server.
     */
    private String getPassword()
    {
        
    }
    
    /**
     * @brief Verifica che i dati per instaurare la connessione siano tutti presenti
     * @return true se tutti i dati sono presenti; false altrimenti
     */
    public boolean isCompleta()
    {
        
    }
}