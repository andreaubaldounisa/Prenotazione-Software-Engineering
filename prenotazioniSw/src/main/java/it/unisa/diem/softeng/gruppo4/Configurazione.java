package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.util.Collection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * @brief Configurazione del dipartimento: periodo accademico, festività e dominio e-mail (DF-5, DF-16).
 *
 * Offre anche i controlli usati dalle altre parti: isGiornoPrenotabile() per
 * ValidatorePrenotazione (DF-15.2) e isEmailIstituzionale() per i docenti (DF-5).
 * I valori cambiano solo tramite GestoreConfigurazione, che valida e salva, e
 * ArchivioConfigurazioneFile, che li ricarica: i metodi imposta*() sono visibili soltanto nel package.
 *
 * Al primo avvio periodo e dominio non sono impostati (valgono null).
 */
public class Configurazione {

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    // periodo delle attività accademiche, estremi inclusi (DF-16)
    private LocalDate inizioPeriodo;
    private LocalDate finePeriodo;
    // date festive, senza duplicati e in ordine crescente (DF-16)
    private final ObservableList<LocalDate> festivita = FXCollections.observableArrayList();
    // dominio e-mail istituzionale, in minuscolo (DF-5, A-1)
    private String dominioEmail;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /** @brief Crea una configurazione vuota: periodo, festività e dominio non impostati. */
    public Configurazione() {
    }

    // ==================================================================
    // GETTER
    // ==================================================================

    /** @return la data di inizio del periodo accademico, oppure null se non impostata */
    public LocalDate getInizioPeriodo() {
        return inizioPeriodo;
    }

    /** @return la data di fine del periodo accademico, oppure null se non impostata */
    public LocalDate getFinePeriodo() {
        return finePeriodo;
    }

    /** @return le festività in ordine crescente, in una lista non modificabile */
    public ObservableList<LocalDate> getFestivita() {
        return FXCollections.unmodifiableObservableList(festivita);
    }

    /** @return il dominio e-mail istituzionale in minuscolo (es. «unisa.it»), oppure null se non impostato */
    public String getDominioEmail() {
        return dominioEmail;
    }

    /** @return true se inizio e fine del periodo sono impostati */
    public boolean isPeriodoImpostato() {
        return inizioPeriodo != null && finePeriodo != null;
    }

    // ==================================================================
    // SETTER (solo package)
    // ==================================================================

    /**
     * @brief Imposta periodo e festività (DF-16, DF-16.1).
     * @param inizio primo giorno del periodo
     * @param fine ultimo giorno del periodo
     * @param nuoveFestivita date festive (sostituiscono le precedenti)
     * @pre inizio e fine non null, fine successiva a inizio; nuoveFestivita non null
     * @post festività senza duplicati e in ordine crescente
     */
    void impostaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> nuoveFestivita) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Imposta il dominio e-mail istituzionale (IF-4.2).
     * @param dominio nuovo dominio; è memorizzato senza spazi esterni e in minuscolo (A-2)
     * @pre dominio valido secondo isDominioValido()
     */
    void impostaDominioEmail(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    // ==================================================================
    // CONTROLLI USATI DALLE ALTRE PARTI
    // ==================================================================

    /**
     * @param data data da controllare
     * @return true se data è tra inizio e fine del periodo, estremi inclusi;
     *         false se il periodo non è impostato
     */
    public boolean isNelPeriodo(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @param data data da controllare
     * @return true se data è una festività
     */
    public boolean isFestivo(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @param data data da controllare
     * @return true se data è lunedì-sabato, nel periodo e non festiva (DF-15.2);
     *         false se il periodo non è impostato
     */
    public boolean isGiornoPrenotabile(LocalDate data) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @param email e-mail già valida secondo DF-4
     * @return true se la parte dopo la @ coincide con il dominio configurato, ignorando
     *         maiuscole e minuscole (DF-5, A-2); true anche se il dominio non è impostato,
     *         perché in quel caso il controllo non è applicabile
     */
    public boolean isEmailIstituzionale(String email) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @param dominio dominio da controllare, anche null
     * @return true se dominio rispetta le regole della parte dopo la @ di DF-4: non vuoto, senza spazi,
     *         con almeno un punto, senza punti iniziali, finali o consecutivi (UC-30 passo 5)
     */
    public static boolean isDominioValido(String dominio) {
        throw new UnsupportedOperationException("Da implementare");
    }

    // ==================================================================
    // ALTRI METODI
    // ==================================================================

    /** @return un riepilogo leggibile: periodo in formato gg-mm-aaaa, numero di festività e dominio */
    @Override
    public String toString() {
        return "Periodo: " + (isPeriodoImpostato()
                ? Formati.formatta(inizioPeriodo) + " - " + Formati.formatta(finePeriodo)
                : "non impostato")
                + "; festività: " + festivita.size()
                + "; dominio: " + (dominioEmail == null ? "non impostato" : dominioEmail);
    }
}
