/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import javafx.concurrent.Service;
import javafx.concurrent.Task;

/**
 * @brief servizio per la gestione del task ad esso associato.
 * @author Andrea Ubaldo Buscetto
 */
public class ServiceInvioEmail extends Service<Void>
{
    private final Notificatore notificatore;
    private final Prenotazione prenotazione;
    private final String messaggio;

    /**
     * @brief Costruttore del task.
     * @param notificatore Notificatore da usare per l'invio dell'e-mail.
     * @param prenotazione Prenotazione della quale inviare le informazioni.
     * @param messaggio Messaggio da associare all'e-mail.
     */
    public ServiceInvioEmail(Notificatore notificatore, Prenotazione prenotazione, String messaggio) 
    {
        if (notificatore == null || prenotazione == null || messaggio == null)
            throw new IllegalArgumentException("Gli argomenti non possono essere nulli!");
        
        this.notificatore = notificatore;
        this.prenotazione = prenotazione;
        this.messaggio = messaggio;
    }

    @Override
    protected Task<Void> createTask() 
    {
        return new TaskInvioEmail(notificatore, prenotazione, messaggio);
    }
    
}
