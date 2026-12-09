package  it.unisa.diem.softeng.Esterno;

/**
 * @class Docente
 * @brief Rappresenta un docente del dipartimento associabile alle prenotazioni (DF-1).
 *
 * Un docente è identificato univocamente dalla propria e-mail istituzionale (DF-3).
 */
public class Docente {

    /** @brief Nome del docente. */
    private String nome;

    /** @brief Cognome del docente. */
    private String cognome;

    /** @brief E-mail istituzionale del docente (identificativo univoco). */
    private String email;

    /**
     * @brief Costruisce un nuovo oggetto Docente.
     * @param nome Nome del docente.
     * @param cognome Cognome del docente.
     * @param email E-mail istituzionale del docente.
     */
    public Docente(String nome, String cognome, String email) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
    }

    /**
     * @brief Restituisce il nome del docente.
     * @return Il nome del docente.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @brief Restituisce il cognome del docente.
     * @return Il cognome del docente.
     */
    public String getCognome() {
        return cognome;
    }

    /**
     * @brief Restituisce l'e-mail istituzionale del docente.
     * @return L'e-mail istituzionale del docente.
     */
    public String getEmail() {
        return email;
    }

    /**
     * @brief Imposta il nome del docente.
     * @param nome Nuovo nome del docente.
     */
    public void setNome(String nome) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Imposta il cognome del docente.
     * @param cognome Nuovo cognome del docente.
     */
    public void setCognome(String cognome) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Imposta l'e-mail istituzionale del docente.
     * @param email Nuova e-mail istituzionale del docente.
     */
    public void setEmail(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Confronta questo docente con un altro oggetto in base all'e-mail istituzionale (DF-3, A-2).
     * @param o Oggetto da confrontare.
     * @return true se l'oggetto rappresenta lo stesso docente, false altrimenti.
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Calcola il codice hash del docente coerentemente con equals().
     * @return Codice hash basato sull'e-mail normalizzata.
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
