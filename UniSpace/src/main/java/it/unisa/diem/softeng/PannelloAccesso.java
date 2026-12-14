package it.unisa.diem.softeng;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * @brief Pannello scuro a sinistra delle scene di accesso e di registrazione (mock-up 00 e 08).
 *
 */
final class PannelloAccesso {

    // versione mostrata a piè di pannello
    private static final String PIEDE = "Dipartimento universitario · UniSpace 1.0";

    // classe di utilità
    private PannelloAccesso() {
    }

    /**
     * @brief Crea il pannello.
     * @param titolo frase principale
     * @param testo frase descrittiva sotto il titolo
     * @param punti voci dell'elenco puntato
     * @return il pannello, da porre a sinistra della scena
     */
    static VBox crea(String titolo, String testo, String... punti) {
        Label marchio = new Label("UniSpace");
        marchio.getStyleClass().add("accesso-marchio");
        HBox testata = new HBox(); //new HBox(12, Stile.logo(40), marchio);
        testata.setAlignment(Pos.CENTER_LEFT);

        Label lbTitolo = new Label(titolo);
        lbTitolo.getStyleClass().add("accesso-slogan");
        lbTitolo.setWrapText(true);
        Label lbTesto = new Label(testo);
        lbTesto.getStyleClass().add("accesso-testo");
        lbTesto.setWrapText(true);

        VBox elenco = new VBox(10);
        for (String punto : punti) {
            Label voce = new Label("✓  " + punto);
            voce.getStyleClass().add("accesso-punto");
            voce.setWrapText(true);
            elenco.getChildren().add(voce);
        }

        Label piede = new Label(PIEDE);
        piede.getStyleClass().add("accesso-piede");

        VBox pannello = new VBox(18, testata, spazioVerticale(), lbTitolo, lbTesto, elenco, spazioVerticale(), piede);
        pannello.getStyleClass().add("accesso-pannello");
        return pannello;
    }

    private static Region spazioVerticale() {
        Region spazio = new Region();
        VBox.setVgrow(spazio, Priority.ALWAYS);
        return spazio;
    }
}
