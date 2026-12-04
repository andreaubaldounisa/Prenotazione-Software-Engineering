package it.unisa.diem.softeng.gruppo4;

/** @brief Ruolo di un account: Segretario o Segretario Amministratore (DF-18). */
public enum Ruolo {
    SEGRETARIO("Segretario"),
    SEGRETARIO_AMMINISTRATORE("Segretario Amministratore");

    private final String etichetta;

    private Ruolo(String etichetta) {
        this.etichetta = etichetta;
    }

    // testo mostrato nell'interfaccia
    @Override
    public String toString() {
        return etichetta;
    }
}
