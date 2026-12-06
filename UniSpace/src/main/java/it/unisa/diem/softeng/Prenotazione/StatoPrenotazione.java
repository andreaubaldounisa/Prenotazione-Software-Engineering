package it.unisa.diem.softeng.Prenotazione;

/**
 * @brief Definisce lo stato della prenotazione (o di una sua occorrenza) in base all'orario e al giorno corrente .
 * @see Glossario, NFC-4
 * @author Andrea Ubaldo Buscetto
 */
public enum StatoPrenotazione
{
    PASSATA, //Data e ora di termine della prenotazione sono trascorse (per una prenotazione ricorrente, quando la serie è esaurita)
    IN_CORSO, //La prenotazione (o occorrenza) non è né passata né futura
    FUTURA //La data e l'ora di inizio della prenotazione non sono ancora trascorse
}