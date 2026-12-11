/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.softeng.Filtri;

import it.unisa.diem.softeng.Esterno.Aula;
import it.unisa.diem.softeng.Esterno.Docente;
import it.unisa.diem.softeng.Prenotazione.FasciaOraria;
import it.unisa.diem.softeng.Prenotazione.Prenotazione;
import it.unisa.diem.softeng.Prenotazione.PrenotazioneSingola;
import it.unisa.diem.softeng.Prenotazione.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe FiltroTipoAttivita
 * @author Andrea Ubaldo Buscetto
 */
public class FiltroTipoAttivitaTest 
{
    private FiltroTipoAttivita filtro;
    private TipoAttivita tipoAttivita;
    
    /**
     * @brief Fixture da eseguire prima di ogni test: crea una nuova istanza del filtro
     */
    @BeforeEach
    public void setUp() 
    {
        tipoAttivita = TipoAttivita.LEZIONE;
        filtro = new FiltroTipoAttivita(tipoAttivita);
    }
    
    /**
     * @brief Verifica del costruttore
     * @post Il test ha successo se viene sollevata un'eccezione (tipoAttività nulla).
     */
    @Test
    public void testFiltroTipoAttivita()
    {
        System.out.println("Test di FiltroTipoAttivita: tipoAttività nulla");
        
        assertThrows(IllegalArgumentException.class, () -> new FiltroTipoAttivita(null));
    }
    
    /**
     * @brief Verifica di checkFilter.
     * @post Il test ha successo se viene rilevata l'uguaglianza.
     */
    @Test
    public void testCheckFilter1() 
    {
        System.out.println("Test di checkFilter: True");
        
        PrenotazioneSingola p = new PrenotazioneSingola(new Aula("001", "A", "E", 1,100),new Docente("Roberto", "Calvino", "r.calvino@unisa.it"),tipoAttivita,"Attività ordinaria",new FasciaOraria(LocalTime.of(10,30), LocalTime.of(15,30)),LocalDate.of(2000,12,10));
        boolean result = filtro.checkFilter(p);
        assertTrue(result);
    }
    
    /**
     * @brief Verifica di checkFilter.
     * @post Il test ha successo se non viene rilevata l'uguaglianza.
     */
    @Test
    public void testCheckFilter2() 
    {
        System.out.println("Test di checkFilter: False");
        
        PrenotazioneSingola p = new PrenotazioneSingola(new Aula("005", "A","K", -1, 150),new Docente("Roberto", "Calvino", "r.calvino@unisa.it"),TipoAttivita.SEMINARIO,"Attività ordinaria",new FasciaOraria(LocalTime.of(10,30), LocalTime.of(15,30)),LocalDate.of(2000,12,10));
        boolean result = filtro.checkFilter(p);
        assertFalse(result);
    }
    
    /**
     * @brief Verifica di checkFilter.
     * @post Il test ha successo se viene sollevata un'eccezione.
     */
    @Test
    public void testCheckFilter3() 
    {
        System.out.println("Test di checkFilter: prenotazione nulla");
        
        assertThrows(IllegalArgumentException.class, () -> filtro.checkFilter(null));
    }
}
