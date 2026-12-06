package it.unisa.diem.softeng.Validazione;

import it.unisa.diem.softeng.Eccezioni.*;

/**
 * @brief Interfaccia funzionale generica per rendere validabili i dati dell'applicazione.
 * Applica il principio di inversione delle dipendenze.
 * @param[in] T Tipo dell'elemento da validare.
 * @author Andrea Ubaldo Buscetto
 */
public interface Validatore<T>
{
    /**
     * @brief Esegue la validazione dell'elemento passato in input.
     * @param[in] elemento Elemento da controllare.
     * @pre elemento != null.
     * @post Se l'elemento è valido termina regolarmente senza modificarne lo stato; se viola i vincoli solleva ValidazioneException.
     * @throws ValidazioneException Se l'elemento viola i vincoli di validità.
     */
    void valida(T elemento) throws ValidazioneException;
}