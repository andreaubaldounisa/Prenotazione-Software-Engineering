package it.unisa.diem.softeng.Prenotazione;

/**
 * @brief Enumerazione delle attività associabili ad una prenotazione.
 * Definisce le categorie di attività che possono essere compiute in un'aula prenotata 
 * facilita la gestione delle prenotazioni (cfr. DF-15.1).
 * @see DF-15.1 
 * @author Andrea Ubaldo Buscetto
 */
public enum TipoAttivita
{
    LEZIONE,
    ESAME,
    SEMINARIO,
    ALTRO
}