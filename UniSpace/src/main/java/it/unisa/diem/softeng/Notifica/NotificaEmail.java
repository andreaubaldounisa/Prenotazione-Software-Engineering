package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Prenotazione.*;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 * @brief Implementa l'invio di una ricevuta al docente tramite e-mail (cfr. IF-3.9, IS-1, NFC-25).
 * @invariant configurazione != null
 * @see IF-3.9
 * @see IS-1
 * @see NFC-5
 * @see NFC-25
 * @see NFC-27
 * @see NFC-28
 * @author Andrea Ubaldo Buscetto
 */
public class NotificaEmail implements Notificatore
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private ConfigurazioneMail configurazione;
    private Session sessione;
    
    /**
     * @brief Costruttore con parametro per inizializzare la configurazione e-mail.
     * @param[in] configurazione Configurazione del mail server da utilizzare.
     * @pre configurazione != null.
     * @post Viene creata e inizializzata un'istanza della classe. L'istanza è valorizzata con la configurazione del mail server indicata.
     * @throws IllegalArgumentException Se le precondizioni non sono verificate.
     */
    public NotificaEmail(ConfigurazioneMail configurazione) throws NotificaException
    {
        if(configurazione == null) throw new IllegalArgumentException("La configurazione non pu� essere nulla!");
        
        this.configurazione = configurazione;
        try 
        {
            this.configurazione.leggiConfigurazioneMail();
        } 
        catch (IOException ex) {
            throw new NotificaException("Si è verificato un errore durante la lettura del file di configurazione!");
        }
        
        //Configurazione del server
        Properties proprieta = new Properties();

        proprieta.put("mail.smtp.host", configurazione.getHost());
        proprieta.put("mail.smtp.port", configurazione.getPorta());
        proprieta.put("mail.smtp.auth", "true");
        proprieta.put("mail.smtp.starttls.enable", "true");

        //Cifratura:
        proprieta.put("mail.smtp.starttls.required", "true");
        proprieta.put("mail.smtp.ssl.checkserveridentity", "true");
        proprieta.put("mail.smtp.connectiontimeout", "10000");
        proprieta.put("mail.smtp.timeout", "10000");
        proprieta.put("mail.smtp.writetimeout", "10000");
        proprieta.put("mail.smtp.auth", "true");
        proprieta.put("mail.smtp.starttls.enable", "true");

        //Autenticazione
        sessione = Session.getInstance(proprieta,
            new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(
                        NotificaEmail.this.configurazione.getUtente(),
                        NotificaEmail.this.configurazione.getPassword());
                }
            }
        );
    }

    /**
     * @brief Invia al docente i dati della prenotazione accompagnati dal messaggio indicato. E' l'override del metodo dell'interfaccia funzionale.
     * @param[in] p Prenotazione di riferimento.
     * @param[in] msg Messaggio da includere nella ricevuta.
     * @pre p != null && p.getDocente() != null && msg != null && this.configurazione != null.
     * @post In caso di successo la ricevuta in lingua italiana (NFC-5) � inviata su canale cifrato (NFC-27) all'e-mail del docente; in caso di configurazione incompleta, errore o timeout solleva NotificaException senza modificare le prenotazioni salvate (IF-3.9, IS-1, NFC-25, NFC-28).
     * @throws NotificaException Se l'invio dell'e-mail fallisce.
     */
    @Override
    public void inviaRicevuta(Prenotazione p, String msg) throws NotificaException
    {
        if (p == null || p.getDocente() == null) throw new IllegalArgumentException("Gli argomenti devono essere valorizzati!");
        
        try 
        {
            Message messaggio = new MimeMessage(sessione);
            messaggio.setFrom(new InternetAddress(configurazione.getMittente()));
            messaggio.setRecipient(Message.RecipientType.TO,new InternetAddress(p.getDocente().getEmail()));
            messaggio.setSubject("Ricevuta prenotazione: ");
            messaggio.setText(p.toString() + "\n" + msg);
            
            Transport.send(messaggio);
        } 
        catch (MessagingException ex) 
        {
            throw new NotificaException("Si è verificato un errore durante l'invio della notifica!");
        }
    }
}