package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import javafx.concurrent.Task;

/**
 * @brief Task per l'invio delle e-mail in maniera asincrona.
 * Con ciò si evita il blocco dell'interfaccia utente durante l'operazione di invio dell'e-mail.
 * @author Andrea Ubaldo Buscetto
 */    
public class TaskInvioEmail extends Task<Void> {

    private final Notificatore notificatore;
    private final Prenotazione prenotazione;
    private final String messaggio;

    /**
     * @brief Costruttore del task.
     * @param notificatore Notificatore da usare per l'invio dell'e-mail.
     * @param prenotazione Prenotazione della quale inviare le informazioni.
     * @param messaggio Messaggio da associare all'e-mail.
     */
    public TaskInvioEmail(Notificatore notificatore, Prenotazione prenotazione, String messaggio) 
    {
        if (notificatore == null || prenotazione == null || messaggio == null) 
            throw new IllegalArgumentException("Gli argomenti non possono essere nulli!");

        this.notificatore = notificatore;
        this.prenotazione = prenotazione;
        this.messaggio = messaggio;
    }

    @Override
    protected Void call() throws Exception 
    {
        notificatore.inviaRicevuta(prenotazione, messaggio);
        return null;
    }
    
}
