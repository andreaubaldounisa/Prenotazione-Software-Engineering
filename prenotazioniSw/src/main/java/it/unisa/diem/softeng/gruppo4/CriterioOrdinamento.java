/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.gruppo4;

/**
 *
 * @author Francesco
 */

/**
 * @enum CriterioOrdinamento
 * @brief Criteri di ordinamento disponibili per la lista dei docenti (IF-2.4).
 */
public enum CriterioOrdinamento {
    /** @brief Ordinamento alfabetico per cognome (e poi per nome). */
    COGNOME,

    /** @brief Ordinamento alfabetico per nome (e poi per cognome). */
    NOME
}
