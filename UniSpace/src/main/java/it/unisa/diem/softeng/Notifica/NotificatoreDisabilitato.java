package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Prenotazione.Prenotazione;

/**
 * @brief Classe da usare quando la configurazione del mail server non è completa
 * @author Andrea Ubaldo Buscetto
 */
public class NotificatoreDisabilitato implements Notificatore
{
    @Override
    public void inviaRicevuta(Prenotazione p, String msg)
    {
        System.out.println("Il servizio non è al momento disponibile. Aggiorna la configurazione del mail server.");
    }
}