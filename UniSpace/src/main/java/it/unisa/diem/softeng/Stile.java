package it.unisa.diem.softeng;

import java.net.URL;
import javafx.scene.Parent;

/**
 * @brief Applica il foglio di stile di UniSpace (unispace.css) a una scena o a un suo nodo.
 *
 * Il foglio sta in src/main/resources, nello stesso package di questa classe. 
 */
public final class Stile {

    // nome del file, cercato accanto a questa classe
    private static final String FOGLIO = "unispace.css";

    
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
}
