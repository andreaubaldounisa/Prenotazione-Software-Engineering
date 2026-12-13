package it.unisa.diem.softeng;

/**
 * @brief Sezioni dell'applicazione raggiungibili dalla barra laterale della Home (01_home).
 *
 * Ogni sezione ha il titolo mostrato nel menu, il gruppo sotto cui compare e una breve
 * descrizione, mostrata quando la sezione non è ancora disponibile. L'ordine dei valori
 * è l'ordine del menu. Le sezioni sono le stesse per Segretario e Segretario Amministratore:
 * le funzioni riservate all'amministratore (gestione degli account) stanno dentro la sezione
 * ACCOUNT e sono protette da AccountView e GestoreAccount (NFC-24).
 */
public enum Sezione {

    // ==================================================================
    // VALORI (nell'ordine del menu)
    // ==================================================================

    /** @brief Prenotazioni e ricerca delle aule disponibili (UC-14 .. UC-23, UC-29). */
    PRENOTAZIONI("Prenotazioni e Disponibilità", Gruppo.GESTIONE,
            "Cerca le aule libere, inserisci, modifica e cancella le prenotazioni."),
    /** @brief Anagrafica delle aule (UC-03 .. UC-07). */
    AULE("Gestione Aule", Gruppo.ANAGRAFICHE,
            "Inserisci, modifica, cerca e cancella le aule del dipartimento."),
    /** @brief Anagrafica dei docenti (UC-08 .. UC-12). */
    DOCENTI("Gestione Docenti", Gruppo.ANAGRAFICHE,
            "Inserisci, modifica, cerca e cancella i docenti."),
    /** @brief Periodo accademico, festività e dominio e-mail (UC-24, UC-30). */
    CONFIGURAZIONE("Configurazione", Gruppo.SISTEMA,
            "Imposta il periodo accademico, le festività e il dominio e-mail istituzionale."),
    /** @brief Account connesso e, per l'amministratore, gestione degli account (UC-25 .. UC-28). */
    ACCOUNT("Il mio account", Gruppo.SISTEMA,
            "Vedi i dati del tuo account; l'amministratore gestisce qui gli account dei segretari.");

    // ==================================================================
    // GRUPPI DEL MENU
    // ==================================================================

    /** @brief Intestazioni sotto cui sono raccolte le voci della barra laterale. */
    public enum Gruppo {
        GESTIONE("GESTIONE PRENOTAZIONI"),
        ANAGRAFICHE("ANAGRAFICHE"),
        SISTEMA("SISTEMA");

        private final String intestazione;

        private Gruppo(String intestazione) {
            this.intestazione = intestazione;
        }

        /** @return il testo dell'intestazione nel menu */
        public String getIntestazione() {
            return intestazione;
        }
    }

    // ==================================================================
    // ATTRIBUTI E COSTRUTTORE
    // ==================================================================

    private final String titolo;
    private final Gruppo gruppo;
    private final String descrizione;

    private Sezione(String titolo, Gruppo gruppo, String descrizione) {
        this.titolo = titolo;
        this.gruppo = gruppo;
        this.descrizione = descrizione;
    }

    // ==================================================================
    // GETTER
    // ==================================================================

    /** @return il testo della voce di menu e del titolo della pagina */
    public String getTitolo() {
        return titolo;
    }

    /** @return il gruppo del menu a cui appartiene la sezione */
    public Gruppo getGruppo() {
        return gruppo;
    }

    /** @return la frase che descrive la sezione */
    public String getDescrizione() {
        return descrizione;
    }
}
