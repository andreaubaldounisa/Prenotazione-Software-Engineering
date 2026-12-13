package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Dialoghi;
import it.unisa.diem.softeng.Eccezioni.NotificaException;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;

/**
 * @brief Invia le notifiche e-mail in maniera asincrona.
 * @author Andrea Ubaldo Buscetto
 */
public class NotificatoreAsincrono implements Notificatore
{
    private final Notificatore notificatore;

    public NotificatoreAsincrono(Notificatore notificatore)
    {
        if (notificatore == null) throw new IllegalArgumentException("Il notificatore non può essere nullo!");

        this.notificatore = notificatore;
    }

    @Override
    public void inviaRicevuta(Prenotazione p, String messaggio)
    {
        if (p == null || messaggio == null) throw new IllegalArgumentException("Gli argomenti non possono essere nulli!");

        ServiceInvioEmail servizio = new ServiceInvioEmail(notificatore, p, messaggio);

        servizio.setOnFailed(e -> Dialoghi.mostraInfo("Si è verificato un errore durante l'invio della ricevuta."));
        servizio.start();
    }
}
