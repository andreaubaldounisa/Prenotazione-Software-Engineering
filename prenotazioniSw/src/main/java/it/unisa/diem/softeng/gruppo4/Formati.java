package it.unisa.diem.softeng.gruppo4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javafx.util.StringConverter;

/**
 * @brief Formato delle date mostrate e digitate nell'interfaccia (DF-19: gg-mm-aaaa).
 *
 * Classe comune a tutte le scene che usano date (configurazione, prenotazioni,
 * RigaPrenotazione.getData()).
 */
public final class Formati {

    // ==================================================================
    // FORMATI (DF-19)
    // ==================================================================

    /** @brief Formato gg-mm-aaaa; STRICT rifiuta date inesistenti come 31-02-2027 (DF-19). */
    public static final DateTimeFormatter DATA =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    // classe di utilità: non si istanzia
    private Formati() {
    }

    // ==================================================================
    // CONVERSIONI
    // ==================================================================

    /**
     * @param data data da mostrare, anche null
     * @return la data nel formato gg-mm-aaaa, oppure una stringa vuota se data è null
     */
    public static String formatta(LocalDate data) {
        return data == null ? "" : DATA.format(data);
    }

    /**
     * @brief Convertitore per i DatePicker.
     *
     * Un testo vuoto o non valido diventa null: il picker resta senza valore
     * e il Controller disabilita il salvataggio.
     * @return un convertitore tra LocalDate e testo gg-mm-aaaa
     */
    public static StringConverter<LocalDate> convertitoreData() {
        return new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate data) {
                return formatta(data);
            }

            @Override
            public LocalDate fromString(String testo) {
                if (testo == null || testo.trim().isEmpty()) {
                    return null;
                }
                try {
                    return LocalDate.parse(testo.trim(), DATA);
                } catch (DateTimeParseException e) {
                    return null;
                }
            }
        };
    }
}
