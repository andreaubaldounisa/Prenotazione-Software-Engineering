package it.unisa.diem.softeng.gruppo4;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;

/**
 * @brief Finestre di messaggio e di conferma comuni a tutte le scene (UI-2, UI-10).
 *
 * Titoli e pulsanti sono in italiano qualunque sia la lingua del sistema operativo (NFC-5).
 */
public final class Dialoghi {

    // ==================================================================
    // PULSANTI IN ITALIANO (NFC-5)
    // ==================================================================

    private static final ButtonType OK = new ButtonType("OK", ButtonData.OK_DONE);
    private static final ButtonType CONFERMA = new ButtonType("Conferma", ButtonData.OK_DONE);
    private static final ButtonType ANNULLA = new ButtonType("Annulla", ButtonData.CANCEL_CLOSE);

    // classe di utilità: non si istanzia
    private Dialoghi() {
    }

    // ==================================================================
    // FINESTRE
    // ==================================================================

    /**
     * @brief Mostra l'esito positivo di un'operazione (UI-2).
     * @param messaggio testo da mostrare
     */
    public static void mostraInfo(String messaggio) {
        crea(AlertType.INFORMATION, "Informazione", messaggio, OK).showAndWait();
    }

    /**
     * @brief Mostra un errore senza dettagli tecnici (UI-2, NFC-6).
     * @param messaggio testo da mostrare
     */
    public static void mostraErrore(String messaggio) {
        crea(AlertType.ERROR, "Errore", messaggio, OK).showAndWait();
    }

    /**
     * @brief Chiede conferma prima di un'operazione irreversibile (UI-10, NFC-7).
     * @param messaggio riepilogo dell'operazione che sarà eseguita
     * @return true se l'utente sceglie «Conferma»; false se sceglie «Annulla» o chiude la finestra
     */
    public static boolean chiediConferma(String messaggio) {
        Optional<ButtonType> esito =
                crea(AlertType.CONFIRMATION, "Conferma operazione", messaggio, CONFERMA, ANNULLA).showAndWait();
        return esito.isPresent() && esito.get() == CONFERMA;
    }

    // ==================================================================
    // METODI DI UTILITÀ
    // ==================================================================

    // crea la finestra con titolo e pulsanti in italiano, senza intestazione
    private static Alert crea(AlertType tipo, String titolo, String messaggio, ButtonType... pulsanti) {
        Alert alert = new Alert(tipo, messaggio, pulsanti);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        return alert;
    }
}
