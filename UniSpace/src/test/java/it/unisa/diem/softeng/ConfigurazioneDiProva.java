package it.unisa.diem.softeng;

import java.time.LocalDate;
import java.util.Collection;

/**
 * @brief Aiuto per i test di altri package: imposta il periodo di una Configurazione.
 *
 * Configurazione.impostaPeriodo() è visibile solo nel package, perché in produzione solo
 * GestoreConfigurazione può modificarla. Questa classe, che sta solo nei test, ne permette l'uso
 * senza renderla pubblica.
 */
public final class ConfigurazioneDiProva {

    private ConfigurazioneDiProva() {
    }

    public static void impostaPeriodo(Configurazione configurazione, LocalDate inizio, LocalDate fine,
            Collection<LocalDate> festivita) {
        configurazione.impostaPeriodo(inizio, fine, festivita);
    }
}
