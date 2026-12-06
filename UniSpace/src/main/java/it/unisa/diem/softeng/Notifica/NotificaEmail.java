package it.unisa.diem.softeng.Notifica;

import it.unisa.diem.softeng.Eccezioni.*;
import it.unisa.diem.softeng.Prenotazione.*;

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

    /**
     * @brief Costruttore con parametro per inizializzare la configurazione e-mail.
     * @param[in] configurazione Configurazione del mail server da utilizzare.
     * @pre configurazione != null.
     * @post Viene creata e iniazializzata un'istanza della classe. L'istanza è valorizzata con la configurazione del mail server indicata.
     */
    public NotificaEmail(ConfigurazioneMail configurazione)
    {
        
    }

    /**
     * @brief Invia al docente i dati della prenotazione accompagnati dal messaggio indicato. E' l'override del metodo dell'interfaccia funzionale.
     * @param[in] p Prenotazione di riferimento.
     * @param[in] msg Messaggio da includere nella ricevuta.
     * @pre p != null && p.getDocente() != null && msg != null && this.configurazione != null.
     * @post In caso di successo la ricevuta in lingua italiana (NFC-5) è inviata su canale cifrato (NFC-27) all'e-mail del docente; in caso di configurazione incompleta, errore o timeout solleva NotificaException senza modificare le prenotazioni salvate (IF-3.9, IS-1, NFC-25, NFC-28).
     * @throws NotificaException Se l'invio dell'e-mail fallisce.
     */
    @Override
    public void inviaRicevuta(Prenotazione p, String msg) throws NotificaException
    {
        
    }
}