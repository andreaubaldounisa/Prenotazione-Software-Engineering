package it.unisa.diem.softeng.gruppo4;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

/** @brief Finestre di messaggio e di conferma comuni a tutte le scene. */
public final class Dialoghi {

    private Dialoghi() {
    }

    public static void mostraInfo(String messaggio) {
        new Alert(AlertType.INFORMATION, messaggio).showAndWait();
    }

    public static void mostraErrore(String messaggio) {
        new Alert(AlertType.ERROR, messaggio).showAndWait();
    }

    /** @return true se l'utente conferma */
    public static boolean chiediConferma(String messaggio) {
        Optional<ButtonType> esito = new Alert(AlertType.CONFIRMATION, messaggio).showAndWait();
        return esito.isPresent() && esito.get() == ButtonType.OK;
    }
}
