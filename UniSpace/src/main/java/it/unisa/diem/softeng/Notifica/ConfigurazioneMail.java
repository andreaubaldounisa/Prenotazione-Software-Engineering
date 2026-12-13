package it.unisa.diem.softeng.Notifica;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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
    private static String host;
    private static int porta;
    private static String mittente;
    private static String utente;
    private static String password;

    /**
     * @brief Costruttore della classe. Legge il file fornito in inpuut.
     * @param fileConfigurazione File dal quale leggere le informazioni.
     * @post Viene creata un'istanza della classe.
     */
    public ConfigurazioneMail(File fileConfigurazione) throws IOException
    {
        if (fileConfigurazione == null) throw new IllegalArgumentException("Il file non può essere nullo!");
        
        try(DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(fileConfigurazione))))
        {
            host = dis.readUTF();            
            porta = dis.readInt();            
            mittente = dis.readUTF();
            utente = dis.readUTF();
            password = dis.readUTF();
        }

    }

    /**
     * @brief Verifica che tutti i parametri siano valorizzati correttamente.
     * @return true se la configurazione è completa, false altrimenti.
     */
    public boolean isCompleta()
    {
        return host != null && !host.trim().isEmpty() && porta > 0 && mittente != null && !mittente.trim().isEmpty()
                && utente != null && !utente.trim().isEmpty() && password != null && !password.isEmpty();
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
        return host;
    }

    /**
     * @brief Getter della porta del mail server.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Porta del server.
     */
    public int getPorta()
    {
        return porta;
    }

    /**
     * @brief Getter dell'indirizzo e-mail del mittente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Indirizzo mittente.
     */
    public String getMittente()
    {
        return mittente;
    }

    /**
     * @brief Getter del nome utente per l'autenticazione.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Utente del mail server.
     */
    public String getUtente()
    {
        return utente;
    }

    /**
     * @brief Getter della password per l'autenticazione (visibile solo nel package).
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Password del mail server.
     */
    String getPassword()
    {
        return password;
    }
}