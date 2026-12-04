package it.unisa.diem.softeng.gruppo4;

import java.io.IOException;
import java.util.List;

/**
 * @brief Salvataggio e caricamento di account e configurazione.
 *
 * Il Model non sa dove stanno i dati (file, database...): lo decide la classe che implementa l'interfaccia.
 * Ogni metodo lancia IOException se l'accesso ai dati non riesce (NFC-16, NFC-17).
 */
public interface Archivio {

    List<Account> caricaAccount() throws IOException;

    void salvaAccount(List<Account> account) throws IOException;

    Configurazione caricaConfigurazione() throws IOException;

    void salvaConfigurazione(Configurazione configurazione) throws IOException;
}
