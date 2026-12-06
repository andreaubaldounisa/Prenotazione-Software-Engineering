package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Prenotazione.*;

/**
 * @brief Interfaccia funzionale per l'invio al docente di una ricevuta relativa a una prenotazione (cfr. 3.9, IS-1 e NFC-25).
 * @see IF-3.9
 * @see IS-1
 * @see NFC-25
 * @author Andrea Ubaldo Buscetto
 */
public interface Notificatore
{
    /**
     * @brief Invia un messaggio accompagnato dai dati della prenotazione al docente.
     * @param[in] p Prenotazione oggetto della ricevuta.
     * @param[in] msg Messaggio da includere nella notifica.
     * @pre p != null && msg != null.
     * @post In caso di successo la ricevuta è affidata al sistema di recapito per il docente; in caso di errore o timeout solleva NotificaException senza alterare le prenotazioni salvate (IF-3.9, IS-1, NFC-25).
     * @throws NotificaException In caso di errore durante l'invio della ricevuta.
     */
    void inviaRicevuta(Prenotazione p, String msg) throws NotificaException;
}