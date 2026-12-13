package it.unisa.diem.softeng;

import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/**
 * @brief Icone a tratto usate dalla Home (mock-up 01_home)
 *
 *
 */
public enum Icona {

    // ==================================================================
    // VALORI
    // ==================================================================

    HOME("M3 11 L12 3 L21 11 M5 10 V20 H19 V10"),
    CALENDARIO("M5 4 H19 Q21 4 21 6 V19 Q21 21 19 21 H5 Q3 21 3 19 V6 Q3 4 5 4 Z M3 9 H21 M8 2 V6 M16 2 V6"),
    EDIFICIO("M4 21 V5 L12 2 L20 5 V21 M2 21 H22 M9 8 H10 M14 8 H15 M9 12 H10 M14 12 H15 M10 21 V16 H14 V21"),
    PERSONA("M12 12 A4 4 0 1 0 12 4 A4 4 0 1 0 12 12 Z M4 21 Q4 15 12 15 Q20 15 20 21"),
    SPUNTA("M5 12 L10 17 L19 7"),
    OROLOGIO("M12 21 A9 9 0 1 0 12 3 A9 9 0 1 0 12 21 Z M12 7 V12 L15 14"),
    AGGIORNA("M20 12 A8 8 0 1 1 17.7 6.3 M20 3 V8 H15"),
    CERCA("M11 18 A7 7 0 1 0 11 4 A7 7 0 1 0 11 18 Z M21 21 L16 16"),
    GRAFICO("M3 21 H21 M6 17 V11 M11 17 V6 M16 17 V13"),
    ETICHETTA("M3 3 H11 L21 13 L13 21 L3 11 Z M7.5 7.5 H7.6"),
    FULMINE("M13 2 L4 14 H11 L10 22 L20 10 H13 Z"),
    INGRANAGGIO("M12 15 A3 3 0 1 0 12 9 A3 3 0 1 0 12 15 Z M12 2 V5 M12 19 V22 M2 12 H5 M19 12 H22 "
            + "M4.9 4.9 L7 7 M17 17 L19.1 19.1 M4.9 19.1 L7 17 M17 7 L19.1 4.9"),
    TENDENZA("M3 17 L9 11 L13 15 L21 7 M15 7 H21 V13"),
    PIU("M12 5 V19 M5 12 H19");

    // ==================================================================
    // ATTRIBUTI E COSTRUTTORE
    // ==================================================================

    // lato della griglia in cui sono disegnati i percorsi
    private static final double LATO_GRIGLIA = 24;

    private final String percorso;

    private Icona(String percorso) {
        this.percorso = percorso;
    }

    // ==================================================================
    // CREAZIONE DEL NODO
    // ==================================================================

    /**
     * @brief Crea l'icona; ogni chiamata restituisce un nodo nuovo (un nodo sta in una sola scena).
     * @param lato lato dell'icona in pixel
     * @pre lato > 0
     * @return il nodo con l'icona, di lato fisso
     */
    public Node crea(double lato) {
        SVGPath tratto = new SVGPath();
        tratto.setContent(percorso);
        tratto.getStyleClass().add("icona");
        tratto.setStrokeLineCap(StrokeLineCap.ROUND);
        tratto.setStrokeLineJoin(StrokeLineJoin.ROUND);
        double scala = lato / LATO_GRIGLIA;
        tratto.setScaleX(scala);
        tratto.setScaleY(scala);

        // il contenitore occupa il lato richiesto, indipendentemente dalla scala del percorso
        StackPane cornice = new StackPane(tratto);
        cornice.setMinSize(lato, lato);
        cornice.setPrefSize(lato, lato);
        cornice.setMaxSize(lato, lato);
        return cornice;
    }
}
