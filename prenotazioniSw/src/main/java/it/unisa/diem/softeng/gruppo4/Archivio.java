package it.unisa.diem.softeng.gruppo4;

import java.util.List;

/**
 * @brief Salvataggio e caricamento di account e configurazione.
 *
 * Il Model non sa dove stanno i dati (file, database...): lo decide la classe che implementa l'interfaccia.
 */
public interface Archivio {

    List<Account> caricaAccount();

    void salvaAccount(List<Account> account);

    Configurazione caricaConfigurazione();

    void salvaConfigurazione(Configurazione configurazione);
}
