package it.unisa.diem.softeng;

import java.net.URL;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

/**
 * @brief Applica il foglio di stile di UniSpace (unispace.css) a una scena o a un suo nodo
 *        e fornisce il logo dell'applicazione.
 *
 */
public final class Stile {

    // nome dei file, cercati accanto a questa classe
    private static final String FOGLIO = "unispace.css";
    private static final String LOGO = "logo.png";

    // sigla mostrata se il file del logo manca
    private static final String SIGLA = "US";

    private Stile() {
    }

    /**
     * @brief Aggiunge il foglio di stile al nodo, una sola volta.
     * @param nodo nodo radice di una View
     * @pre nodo != null
     */
    public static void applica(Parent nodo) {
        URL foglio = Stile.class.getResource(FOGLIO);
        if (foglio == null) {
            return;
        }
        String indirizzo = foglio.toExternalForm();
        if (!nodo.getStylesheets().contains(indirizzo)) {
            nodo.getStylesheets().add(indirizzo);
        }
    }

    /**
     * @brief Icona della finestra (barra del titolo e barra delle applicazioni).
     * @return l'immagine del logo, oppure null se il file manca
     */
    public static Image icona() {
        URL immagine = Stile.class.getResource(LOGO);
        return immagine == null ? null : new Image(immagine.toExternalForm());
    }

    /**
     * @brief Crea il logo di UniSpace, usato da accesso, registrazione e barra laterale.
     *
     * Ogni chiamata crea un nodo nuovo, perché un nodo JavaFX può stare in una sola scena.
     * Se il file manca si mostra la sigla «US», così l'interfaccia resta utilizzabile.
     * @param lato lato del logo in pixel
     * @pre lato > 0
     * @return il nodo con il logo
     */
    public static Node logo(double lato) {
        URL immagine = Stile.class.getResource(LOGO);
        StackPane cornice = new StackPane();
        cornice.getStyleClass().add("logo");
        cornice.setMinSize(lato, lato);
        cornice.setPrefSize(lato, lato);
        cornice.setMaxSize(lato, lato);
        if (immagine == null) {
            Label sigla = new Label(SIGLA);
            sigla.getStyleClass().add("logo-fallback-testo");
            cornice.getStyleClass().add("logo-fallback");
            cornice.getChildren().add(sigla);
        } else {
            ImageView vista = new ImageView(new Image(immagine.toExternalForm(), lato, lato, true, true));
            cornice.getChildren().add(vista);
        }
        return cornice;
    }
}
