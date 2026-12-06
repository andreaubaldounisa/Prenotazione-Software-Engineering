package it.unisa.diem.softeng.Prenotazione;

import java.time.LocalTime;

/**
 * @brief Rappresenta l'intervallo temporale giornaliero durante il quale si svolge una prenotazione.
 * Introdotta in accordo ai principi di Single Responsibility e DRY per centralizzare i controlli orari.
 * @invariant oraInizio != null && oraFine != null && oraFine.isAfter(oraInizio)
 * @see DF-14
 * @see DF-15.3
 * @see DF-19
 * @see NFC-2
 * @see NFC-3
 * @author Andrea Ubaldo Buscetto
 */
public class FasciaOraria
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private LocalTime oraInizio;
    private LocalTime oraFine;

    /**
     * @brief Costruttore con parametri per inizializzare una fascia oraria.
     * @param[in] oraInizio Ora di inizio dell'intervallo giornaliero.
     * @param[in] oraFine Ora di fine dell'intervallo giornaliero.
     * @pre oraInizio != null && oraFine != null && oraFine.isAfter(oraInizio) (cfr. DF-14, DF-15.3, DF-19).
     * @post Viene creata un'istanza della classe con oraInizio e oraFine specificate.
     */
    public FasciaOraria(LocalTime oraInizio, LocalTime oraFine)
    {
        
    }

    /*
    ===========================================
    Getter degli attributi della classe:
    ===========================================
    */
    /**
     * @brief Getter dell'ora di inizio della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Ora di inizio.
     */
    public LocalTime getOraInizio()
    {
        
    }

    /**
     * @brief Getter dell'ora di fine della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Ora di fine.
     */
    public LocalTime getOraFine()
    {
        
    }

    /*
    ===========================================
    Metodi di utilità:
    ===========================================
    */
    /**
     * @brief Verifica se la fascia oraria corrente si sovrappone temporalmente (secondo l'ora) con un'altra fascia oraria.
     * Le fasce orarie che condividono soltanto l'estremo finale dell'una e quello iniziale dell'altra non sono considerate sovrapposte (NFC-2 e NFC-3).
     * @param[in] otherFasciaOraria Altra fascia oraria con la quale verificare la sovrapposizione.
     * @pre otherFasciaOraria != null && this.oraInizio != null && this.oraFine != null && otherFasciaOraria.getOraInizio() != null && otherFasciaOraria.getOraFine() != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Restituisce true se gli intervalli [oraInizio, oraFine) e [other.oraInizio, other.oraFine) si intersecano; false altrimenti. Stato invariato.
     */
    public boolean siSovrappone(FasciaOraria otherFasciaOraria)
    {
        
    }

    /*
    ===========================================
    Metodi di confronto:
    ===========================================
    */
    /**
     * @brief Verifica se la fascia oraria corrente coincide con l'oggetto passato in input.
     * @param[in] obj Oggetto da confrontare con l'istanza corrente.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return true se obj è una FasciaOraria con stessi oraInizio e oraFine; false altrimenti.
     */
    @Override
    public boolean equals(Object obj)
    {
        
    }

    /**
     * @brief Restituisce l'hash code della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Hash code della fascia oraria.
     */
    @Override
    public int hashCode()
    {
        
    }
}