package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @brief Numeri della dashboard calcolati per un istante (mock-up 01_home).
 *
 * Considera le occorrenze delle prenotazioni: una prenotazione ricorrente conta nel giorno solo se
 * una delle sue date attive (getDateOccorrenze(), già senza le date escluse) cade in quel giorno.
 * Un'aula è «occupata ora» se una prenotazione di oggi la usa nell'istante considerato, con
 * l'ora di fine esclusa: alle 11:00 una lezione 09:00–11:00 è già finita (come in FasciaOraria).
 *
 * È un oggetto immutabile senza dipendenze dall'interfaccia grafica, quindi si collauda con JUnit.
 * @invariant numeroAule >= 0 && prenotazioniDiOggi != null
 */
public class RiepilogoGiornata {

    // ordine della tabella «Orario e prenotazioni di oggi»: ora di inizio, poi codice dell'aula
    private static final Comparator<Prenotazione> PER_ORARIO = new Comparator<Prenotazione>() {
        @Override
        public int compare(Prenotazione p1, Prenotazione p2) {
            int confronto = p1.getFasciaOraria().getOraInizio().compareTo(p2.getFasciaOraria().getOraInizio());
            return confronto != 0 ? confronto : p1.getAula().getCodice().compareTo(p2.getAula().getCodice());
        }
    };

    private static final int CENTO = 100;

    // ==================================================================
    // ATTRIBUTI
    // ==================================================================

    private final int numeroAule;
    private final List<Prenotazione> prenotazioniDiOggi;
    private final int prenotazioniDiIeri;
    private final int auleOccupateOra;
    private final int docentiCoinvoltiOggi;

    // ==================================================================
    // COSTRUTTORE
    // ==================================================================

    /**
     * @brief Calcola il riepilogo.
     * @param prenotazioni tutte le prenotazioni registrate, singole e ricorrenti
     * @param numeroAule numero di aule registrate
     * @param adesso istante a cui si riferiscono «oggi», «ieri» e «ora»
     * @pre prenotazioni != null, senza elementi null; numeroAule >= 0; adesso != null
     * @throws IllegalArgumentException se una precondizione è violata
     */
    public RiepilogoGiornata(Collection<? extends Prenotazione> prenotazioni, int numeroAule, LocalDateTime adesso) {
        if (prenotazioni == null || prenotazioni.contains(null) || numeroAule < 0 || adesso == null) {
            throw new IllegalArgumentException("Prenotazioni, numero di aule (>= 0) e istante sono obbligatori");
        }
        LocalDate oggi = adesso.toLocalDate();
        LocalDate ieri = oggi.minusDays(1);
        LocalTime ora = adesso.toLocalTime();

        List<Prenotazione> diOggi = new ArrayList<>();
        int diIeri = 0;
        Set<Aula> occupate = new HashSet<>();
        Set<Docente> docenti = new HashSet<>();
        for (Prenotazione prenotazione : prenotazioni) {
            Set<LocalDate> date = prenotazione.getDateOccorrenze();
            if (date.contains(ieri)) {
                diIeri++;
            }
            if (date.contains(oggi)) {
                diOggi.add(prenotazione);
                docenti.add(prenotazione.getDocente());
                if (isInCorso(prenotazione.getFasciaOraria(), ora)) {
                    occupate.add(prenotazione.getAula());
                }
            }
        }
        Collections.sort(diOggi, PER_ORARIO);

        this.numeroAule = numeroAule;
        this.prenotazioniDiOggi = Collections.unmodifiableList(diOggi);
        this.prenotazioniDiIeri = diIeri;
        this.auleOccupateOra = occupate.size();
        this.docentiCoinvoltiOggi = docenti.size();
    }

    // inizio incluso, fine esclusa
    private static boolean isInCorso(FasciaOraria fascia, LocalTime ora) {
        return !ora.isBefore(fascia.getOraInizio()) && ora.isBefore(fascia.getOraFine());
    }

    // ==================================================================
    // GETTER
    // ==================================================================

    /** @return le prenotazioni con un'occorrenza oggi, ordinate per ora di inizio e codice aula (non modificabile) */
    public List<Prenotazione> getPrenotazioniDiOggi() {
        return prenotazioniDiOggi;
    }

    /** @return quante prenotazioni hanno un'occorrenza oggi */
    public int getNumeroPrenotazioniOggi() {
        return prenotazioniDiOggi.size();
    }

    /** @return prenotazioni di oggi meno prenotazioni di ieri (negativo se oggi sono meno) */
    public int getVariazioneRispettoAIeri() {
        return prenotazioniDiOggi.size() - prenotazioniDiIeri;
    }

    /** @return il numero di aule registrate */
    public int getNumeroAule() {
        return numeroAule;
    }

    /** @return quante aule diverse sono occupate nell'istante considerato */
    public int getAuleOccupateOra() {
        return auleOccupateOra;
    }

    /** @return le aule registrate non occupate ora; mai negativo */
    public int getAuleLibereOra() {
        return Math.max(0, numeroAule - auleOccupateOra);
    }

    /** @return percentuale di aule occupate ora, arrotondata, tra 0 e 100; 0 se non ci sono aule */
    public int getPercentualeOccupazione() {
        if (numeroAule == 0) {
            return 0;
        }
        return Math.min(CENTO, (int) Math.round(auleOccupateOra * (double) CENTO / numeroAule));
    }

    /** @return percentuale di aule libere ora; 0 se non ci sono aule */
    public int getPercentualeDisponibilita() {
        return numeroAule == 0 ? 0 : CENTO - getPercentualeOccupazione();
    }

    /** @return quanti docenti diversi hanno almeno una prenotazione oggi */
    public int getDocentiCoinvoltiOggi() {
        return docentiCoinvoltiOggi;
    }
}
