package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * @brief Configurazione del dipartimento: periodo accademico, festività e dominio e-mail (DF-5, DF-16).
 *
 * Offre anche i controlli usati dalle altre parti: isGiornoPrenotabile() per le
 * prenotazioni (DF-15.2) e isEmailIstituzionale() per i docenti (DF-5).
 */
public class Configurazione {

    private LocalDate inizioPeriodo;
    private LocalDate finePeriodo;
    private final ObservableList<LocalDate> festivita = FXCollections.observableArrayList();
    private String dominioEmail;

    public Configurazione() {
    }

    /**
     * @brief Crea una copia di altra.
     * Serve a GestoreConfigurazione per salvare i nuovi valori senza toccare l'originale (NFC-17).
     * @pre altra non null
     */
    public Configurazione(Configurazione altra) {
        this.inizioPeriodo = altra.inizioPeriodo;
        this.finePeriodo = altra.finePeriodo;
        this.festivita.addAll(altra.festivita);
        this.dominioEmail = altra.dominioEmail;
    }

    public LocalDate getInizioPeriodo() {
        return inizioPeriodo;
    }

    public LocalDate getFinePeriodo() {
        return finePeriodo;
    }

    public ObservableList<LocalDate> getFestivita() {
        return FXCollections.unmodifiableObservableList(festivita);
    }

    public String getDominioEmail() {
        return dominioEmail;
    }

    /**
     * @brief Imposta periodo e festività (DF-16, DF-16.1).
     * @pre inizio e fine non null, fine successiva a inizio
     */
    public void impostaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> nuoveFestivita) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Imposta il dominio e-mail istituzionale (IF-4.2).
     * @pre dominio valido secondo isDominioValido()
     */
    public void impostaDominioEmail(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se data è tra inizio e fine del periodo, estremi inclusi */
    public boolean isNelPeriodo(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se data è una festività */
    public boolean isFestivo(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se data è lunedì-sabato, nel periodo e non festiva (DF-15.2) */
    public boolean isGiornoPrenotabile(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se l'e-mail appartiene al dominio configurato (DF-5) */
    public boolean isEmailIstituzionale(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @return true se dominio rispetta il formato di DF-4 */
    public static boolean isDominioValido(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }
}
