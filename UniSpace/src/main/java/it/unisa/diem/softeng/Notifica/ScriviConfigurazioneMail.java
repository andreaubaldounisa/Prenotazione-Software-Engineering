package it.unisa.diem.softeng.Notifica;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * @brief Classe pensata per salvare su file la configurazione del servizio di posta elettronica del sistema.
 * @author Andrea Ubaldo Buscetto.
 */
public class ScriviConfigurazioneMail 
{

    /**
     * @brief Salva i parametri di configurazione del mail server.
     * @param file File di destinazione.
     * @param host Host del mail server
     * @param porta Numero di porta del mail server
     * @param mittente Indirizzo e-mail del mittente
     * @param utente Nome utente per l'autenticazione
     * @param password Password per l'autenticazione
     * @throws IOException In caso di errori in lettura
     */
    public static void salvaConfigurazioneMail(File file, String host, int porta, String mittente, String utente, String password) throws IOException
    {
        if(file == null) throw new IllegalArgumentException("Il file non può essere nullo!");
        if(host == null || host.isEmpty()) throw new IllegalArgumentException("L'host deve essere valorizzato!");
        if(porta <= 0) throw new IllegalArgumentException("La porta deve essere >= 0!");
        if(mittente == null || mittente.isEmpty()) throw new IllegalArgumentException("Il mittente deve essere valorizzato!");
        if(utente == null || utente.isEmpty()) throw new IllegalArgumentException("L'utente deve essere valorizzato!");
        if(password == null || password.isEmpty()) throw new IllegalArgumentException("La password deve essere valorizzata!");
        
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) 
        {
            dos.writeUTF(host);
            dos.writeInt(porta);
            dos.writeUTF(mittente);
            dos.writeUTF(utente);
            dos.writeUTF(password);
        }
    }
}