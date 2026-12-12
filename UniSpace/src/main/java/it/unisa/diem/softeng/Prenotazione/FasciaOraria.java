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
public final class FasciaOraria
{
    /**
     * @brief Attributi d'istanza.
     * Sono private in accordo con il principio di information-hiding.
     */
    private final LocalTime oraInizio;
    private final LocalTime oraFine;

    /**
     * @brief Costruttore con parametri per inizializzare una fascia oraria.
     * @param[in] oraInizio Ora di inizio dell'intervallo giornaliero.
     * @param[in] oraFine Ora di fine dell'intervallo giornaliero.
     * @pre oraInizio != null && oraFine != null && oraFine.isAfter(oraInizio) (cfr. DF-14, DF-15.3, DF-19).
     * @post Viene creata un'istanza della classe con oraInizio e oraFine specificate.
     * @throws IllegalArgumentException
     */
    public FasciaOraria(LocalTime oraInizio, LocalTime oraFine) throws IllegalArgumentException ///E' una scelta di stile informare che il metodo può lanciare una RuntimeException
    {
        //Controlli sui dati:
        if(oraInizio == null || oraFine == null) throw new IllegalArgumentException("L'ora di inizio e quella di fine devono essere valorizzate != null!");
        if(oraFine.isBefore(oraInizio) || oraFine.equals(oraInizio)) throw new IllegalArgumentException("L'ora di fine non può precedere quella di inizio!");
        
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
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
        return this.oraInizio;
    }

    /**
     * @brief Getter dell'ora di fine della fascia oraria.
     * @pre Nessuna.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Ora di fine.
     */
    public LocalTime getOraFine()
    {
        return this.oraFine;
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
     * @pre otherFasciaOraria != null.
     * @post Lo stato dell'oggetto non viene modificato.
     * @return Restituisce true se gli intervalli [oraInizio, oraFine) e [other.oraInizio, other.oraFine) si intersecano; false altrimenti. Stato invariato.
     */
    public boolean siSovrappone(FasciaOraria otherFasciaOraria)
    {
        return this.oraInizio.isBefore(otherFasciaOraria.getOraFine()) && otherFasciaOraria.getOraInizio().isBefore(this.oraFine);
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
        if(obj == null) return false; //Nullità
        if(this == obj) return true; //Riflessività
        if(this.getClass() != obj.getClass()) return false; //Simmetria
        
        FasciaOraria f = (FasciaOraria) obj;
        return this.getOraInizio().equals(f.getOraInizio()) && this.getOraFine().equals(f.getOraFine());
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
        int hash = 17; ///Per migliorare l'uniforme distribuzione dei codici hash è consigliato avere come base un numero primo
        hash = 31 * hash + this.oraInizio.hashCode(); ///Stesse considerazioni espresse sopra con l'aggiunta che il 31, essendo 2^5 - 1 è efficientemente risolvibile dai calcolatori
        hash = 31 * hash + this.oraFine.hashCode();
        
        return hash;
    }
    
    @Override
    public String toString()
    {
        return this.oraInizio.toString() + "-" + this.oraFine.toString();
    }
}