/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package  it.unisa.diem.softeng.Esterno;


import java.io.Serializable;


import java.io.Serializable;
import java.util.Objects;

/**
 * @class Aula
 * @brief Rappresenta uno spazio didattico del dipartimento universitario (DF-7).
 */
public class Aula implements Serializable {
    /** @brief Codice identificativo univoco dell'aula assegnato dal dipartimento (DF-9). */
    private String codice;

    /** @brief Denominazione dell'aula; non necessariamente univoca tra edifici diversi (A-3). */
    private String nome;

    /** @brief Denominazione dell'edificio in cui è situata l'aula. */
    private String edificio;

    /** @brief Livello dell'edificio in cui si trova l'aula (0 = piano terra, valori negativi = interrati) (DF-11). */
    private int piano;

    /** @brief Numero massimo di persone che l'aula può ospitare (intero >= 1) (DF-10). */
    private int capienza;

    /**
     * @brief Costruisce una nuova istanza di Aula con i relativi dati anagrafici (IF-1.1).
     * @param codice Codice identificativo univoco dell'aula.
     * @param nome Nome dell'aula.
     * @param edificio Edificio in cui si trova l'aula.
     * @param piano Piano dell'edificio.
     * @param capienza Capienza massima dell'aula.
     */
    public Aula(String codice, String nome, String edificio, int piano, int capienza) {
        this.codice = codice != null ? codice.trim() : null;
        this.nome = nome != null ? nome.trim() : null;
        this.edificio = edificio != null ? edificio.trim() : null;
        this.piano = piano;
        this.capienza = capienza;
    }

    /**
     * @brief Restituisce il codice identificativo dell'aula.
     * @return Il codice identificativo univoco.
     */
    public String getCodice() {
        return codice;
    }

    /**
     * @brief Aggiorna il codice identificativo dell'aula (IF-1.2, A-4).
     * @param codice Nuovo codice identificativo.
     */
    public void setCodice(String codice) {
        this.codice = codice != null ? codice.trim() : null;
    }

    /**
     * @brief Restituisce il nome dell'aula.
     * @return La denominazione dell'aula.
     */
    public String getNome() {
        return nome;
    }

    /**
     * @brief Aggiorna il nome dell'aula (IF-1.2).
     * @param nome Nuovo nome dell'aula.
     */
    public void setNome(String nome) {
        this.nome = nome != null ? nome.trim() : null;
    }

    /**
     * @brief Restituisce l'edificio in cui è ubicata l'aula.
     * @return Il nome dell'edificio.
     */
    public String getEdificio() {
        return edificio;
    }

    /**
     * @brief Aggiorna l'edificio dell'aula (IF-1.2).
     * @param edificio Nuovo edificio.
     */
    public void setEdificio(String edificio) {
        this.edificio = edificio != null ? edificio.trim() : null;
    }

    /**
     * @brief Restituisce il piano dell'aula.
     * @return Il numero intero rappresentante il piano.
     */
    public int getPiano() {
        return piano;
    }

    /**
     * @brief Aggiorna il piano dell'aula (IF-1.2, DF-11).
     * @param piano Nuovo valore del piano.
     */
    public void setPiano(int piano) {
        this.piano = piano;
    }

    /**
     * @brief Restituisce la capienza massima dell'aula.
     * @return Il numero massimo di posti.
     */
    public int getCapienza() {
        return capienza;
    }

    /**
     * @brief Aggiorna la capienza massima dell'aula (IF-1.2, DF-10).
     * @param capienza Nuova capienza (intero >= 1).
     */
    public void setCapienza(int capienza) {
        this.capienza = capienza;
    }

    /**
     * @brief Verifica l'uguaglianza tra due aule confrontando il codice identificativo
     *        in modo case-insensitive e ignorando gli spazi esterni (A-2, DF-9).
     * @param obj Oggetto da confrontare.
     * @return true se le due aule hanno lo stesso codice normalizzato, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {
                if (this == obj) {
            return true;
        }
        if (!(obj instanceof Aula)) {
            return false;
        }
        Aula other = (Aula) obj;
        if (this.codice == null || other.codice == null) {
            return false;
        }
        return this.codice.trim().equalsIgnoreCase(other.codice.trim());
    }

    /**
     * @brief Calcola il codice hash dell'aula basato sul codice identificativo normalizzato (A-2).
     * @return Valore intero di hash.
     */
    @Override
    public int hashCode() {
        return codice == null ? 0 : Objects.hash(codice.trim().toLowerCase());
    }

    /**
     * @brief Restituisce una rappresentazione testuale sintetica dell'aula per la GUI e le finestre di conferma (UI-10).
     * @return Stringa descrittiva contenente codice, nome, edificio, piano e capienza.
     */
    @Override
    public String toString() {
         return codice + " - " + nome + " (Edificio " + edificio + ", Piano " + piano + ", " + capienza + " posti)";
    }
}
