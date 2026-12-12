package it.unisa.diem.softeng.Notifica;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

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
    File fileConfigurazione = new File("config-mail.bin");


    public ConfigurazioneMail() throws IOException
    {
        leggiConfigurazioneMail();
    }
    
    /**
     * @brief Legge il file di configurazione.
     * @throws IOException In caso di errori in lettura.
     */
    private void leggiConfigurazioneMail() throws IOException
    {
        try(DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(fileConfigurazione))))
        {
            this.host = dis.readUTF();            
            this.porta = dis.readInt();            
            this.mittente = dis.readUTF();
            this.utente = dis.readUTF();
            this.password = dis.readUTF();
        }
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
     * @brief Getter della password per l'autenticazione (visibile solo nel package).
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Password del mail server.
     */
    String getPassword()
    {
        return this.password;
    }
}