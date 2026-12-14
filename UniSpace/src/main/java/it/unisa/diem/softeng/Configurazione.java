package it.unisa.diem.softeng;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Locale;
import java.util.TreeSet;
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
     * @throws IllegalArgumentException se una precondizione è violata (anche per festività null)
     */
    public void impostaPeriodo(LocalDate inizio, LocalDate fine, Collection<LocalDate> nuoveFestivita) {
        if (inizio == null || fine == null || !fine.isAfter(inizio)) {
            throw new IllegalArgumentException("La fine del periodo deve essere successiva all'inizio");
        }
        if (nuoveFestivita == null || nuoveFestivita.contains(null)) {
            throw new IllegalArgumentException("Le festività non possono essere null");
        }
        this.inizioPeriodo = inizio;
        this.finePeriodo = fine;
        // TreeSet elimina i duplicati e ordina; setAll notifica una sola volta chi osserva la lista
        festivita.setAll(new TreeSet<>(nuoveFestivita));
    }

    /**
     * @brief Imposta il dominio e-mail istituzionale (IF-4.2).
     * @param dominio nuovo dominio; è memorizzato senza spazi esterni e in minuscolo (A-2)
     * @pre dominio valido secondo isDominioValido()
     * @throws IllegalArgumentException se il dominio non è valido
     */
    public void impostaDominioEmail(String dominio) {
        if (!isDominioValido(dominio)) {
            throw new IllegalArgumentException("Dominio e-mail non valido");
        }
        this.dominioEmail = dominio.trim().toLowerCase(Locale.ROOT);
    }

    // ==================================================================
    // CONTROLLI USATI DALLE ALTRE PARTI
    // ==================================================================

    /**
     * @param data data da controllare
     * @return true se data è tra inizio e fine del periodo, estremi inclusi;
     *         false se il periodo non è impostato o se data è null
     */
    public boolean isNelPeriodo(LocalDate data) {
        return isPeriodoImpostato() && data != null
                && !data.isBefore(inizioPeriodo) && !data.isAfter(finePeriodo);
    }

    /**
     * @param data data da controllare
     * @return true se data è una festività
     */
    public boolean isFestivo(LocalDate data) {
        return festivita.contains(data);
    }

    /**
     * @param data data da controllare
     * @return true se data è lunedì-sabato, nel periodo e non festiva (DF-15.2);
     *         false se il periodo non è impostato
     */
    public boolean isGiornoPrenotabile(LocalDate data) 
    {
        return isNelPeriodo(data) && data.getDayOfWeek() != DayOfWeek.SUNDAY && !isFestivo(data);
    }

    /**
     * @param email e-mail già valida secondo DF-4
     * @return true se la parte dopo la @ coincide con il dominio configurato, ignorando
     *         maiuscole e minuscole (DF-5, A-2); true anche se il dominio non è impostato,
     *         perché in quel caso il controllo non è applicabile
     */
    public boolean isEmailIstituzionale(String email) {
        if (dominioEmail == null) {
            return true;
        }
        if (email == null) {
            return false;
        }
        int chiocciola = email.lastIndexOf('@');
        // i sottodomini non valgono: «mail.unisa.it» è diverso da «unisa.it»
        return chiocciola > 0 && email.substring(chiocciola + 1).trim().toLowerCase(Locale.ROOT).equals(dominioEmail);
    }

    /**
     * @param dominio dominio da controllare, anche null
     * @return true se dominio rispetta le regole della parte dopo la @ di DF-4: non vuoto, senza spazi
     *         né @, con almeno un punto, senza punti iniziali, finali o consecutivi (UC-30 passo 5);
     *         gli spazi esterni sono ignorati
     */
    public static boolean isDominioValido(String dominio) {
        if (dominio == null) {
            return false;
        }
        String d = dominio.trim();
        if (d.isEmpty() || d.indexOf('@') >= 0 || !d.contains(".")
                || d.startsWith(".") || d.endsWith(".") || d.contains("..")) {
            return false;
        }
        for (int i = 0; i < d.length(); i++) {
            if (Character.isWhitespace(d.charAt(i))) {
                return false;
            }
        }
        return true;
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
