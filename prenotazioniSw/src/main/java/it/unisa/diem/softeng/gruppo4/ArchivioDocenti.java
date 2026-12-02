/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.gruppo4;
import java.util.*;
/**
 *
 * @author Franc
 */
public class ArchivioDocenti {
    private final Map<String, Docente> docente = new HashMap<>();
    // metodo per aggiungere un docente alla mappa
    public void aggiungiDocente(Docente d){
    
    }
    //metodo che permette di modificare il docente tramite ricerca della sua chiave (vecchia mail) e inserisce come nuova chiave la nuova mail e come valore nuoviDati
    public void modificaDocente(String vecchiaEmail, Docente nuoviDati){
    }
    //metodo per rimuovere il docente tramite la sua mail (chiave della mappa)
    public void rimuoviDocente(String email){
    
    }
    // metodo che restituisce la lista dei docenti ordinati secondo un specifico criterio (nome o cognome)
    public List getListaDocenti(CriterioOrdinamento criterio){
    
    }
    
    // restituisce una lista di tutti i docenti con lo stesso cognome
    public List cercaPerCognome(String cognome){
    }
    //ricerca tramite la chiave (mail) restituisce il docente corrispondente alla chiave
    public Docente cercaPerEmail(String email){
    }

}
