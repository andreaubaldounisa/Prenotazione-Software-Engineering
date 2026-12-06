package it.unisa.diem.softeng.gruppo4;

/** @brief Ruolo di un account: Segretario o Segretario Amministratore (DF-18, DF-18.1). */
public enum Ruolo {

    // ==================================================================
    // VALORI
    // ==================================================================

    /** @brief Gestisce aule, docenti, prenotazioni e configurazione. */
    SEGRETARIO("Segretario"),
    /** @brief Segretario che gestisce anche gli account; è unico (DF-18.2). */
    SEGRETARIO_AMMINISTRATORE("Segretario Amministratore");

    // ==================================================================
    // ATTRIBUTI E COSTRUTTORE
    // ==================================================================

    // testo mostrato nell'interfaccia
    private final String etichetta;

    private Ruolo(String etichetta) {
        this.etichetta = etichetta;
    }

    // ==================================================================
    // ALTRI METODI
    // ==================================================================

    /** @return il testo mostrato nell'interfaccia (es. «Segretario Amministratore») */
    @Override
    public String toString() {
        return etichetta;
    }
}
