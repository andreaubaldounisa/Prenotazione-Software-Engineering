/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.gruppo4;
/*
 * @enum CriterioRicercaAula
 * @brief Definisce i criteri ammessi per la ricerca delle aule nell'archivio (IF-1.5).
 */
public enum CriterioRicercaAule {
    /** @brief Ricerca per corrispondenza sul nome dell'aula (A-2, A-3). */
    NOME,

    /** @brief Ricerca per corrispondenza sul codice identificativo univoco dell'aula (DF-9, A-2). */
    CODICE,

    /** @brief Ricerca delle aule con capienza maggiore o uguale a un valore minimo specificato (IF-1.5). */
    CAPIENZA_MINIMA
}