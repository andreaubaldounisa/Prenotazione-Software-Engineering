package it.unisa.diem.unispace.model;

/**
 * @enum CriterioRicercaAula
 * @brief Definisce i criteri ammessi per la ricerca delle aule nell'archivio (IF-1.5).
 */
public enum CriterioRicercaAula {
    /** @brief Ricerca per corrispondenza sul nome dell'aula (A-2, A-3). */
    NOME,

    /** @brief Ricerca per corrispondenza sul codice identificativo univoco dell'aula (DF-9, A-2). */
    CODICE,

    /** @brief Ricerca delle aule con capienza maggiore o uguale a un valore minimo specificato (IF-1.5). */
    CAPIENZA_MINIMA
}