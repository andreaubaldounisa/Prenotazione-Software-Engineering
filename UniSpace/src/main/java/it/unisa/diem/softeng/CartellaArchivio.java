package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @brief Cartella che contiene i file dell'archivio e controlli eseguiti all'avvio
 *        (NFC-14, NFC-18, NFC-19).
 *
 * Main la usa prima di aprire qualsiasi scena per sapere se è il primo avvio (nessun file:
 * si mostra la registrazione del primo account) o se l'archivio è incompleto (solo una parte dei
 * file: si mostra l'errore e si termina senza toccare nulla). Non legge il contenuto dei file:
 * la conformità del formato la controllano gli archivi (ArchivioAccountFile, ArchivioConfigurazioneFile, …).
 *
 * È separata da Main perché non dipende da JavaFX e si può collaudare con JUnit.
 * @invariant cartella != null
 */
public class CartellaArchivio {

    // ==================================================================
    // COSTANTI
    // ==================================================================

    /** @brief Nome della cartella dell'archivio nella home dell'utente (NFC-14). */
    public static final String NOME_CARTELLA = "UniSpace";

    // ==================================================================
    // ATTRIBUTI E COSTRUTTORE
    // ==================================================================

    private final File cartella;

    /**
     * @param cartella cartella dell'archivio (può non esistere ancora)
     * @pre cartella != null
     * @throws IllegalArgumentException se cartella è null
     */
    public CartellaArchivio(File cartella) {
        if (cartella == null) {
            throw new IllegalArgumentException("La cartella dell'archivio è obbligatoria");
        }
        this.cartella = cartella;
    }

    /**
     * @return la cartella «UniSpace» nella home dell'utente del sistema operativo (NFC-14)
     */
    public static CartellaArchivio predefinita() {
        return new CartellaArchivio(new File(System.getProperty("user.home"), NOME_CARTELLA));
    }

    // ==================================================================
    // OPERAZIONI
    // ==================================================================

    /** @return la cartella dell'archivio */
    public File getCartella() {
        return cartella;
    }

    /**
     * @param nome nome del file, es. «account.txt»
     * @return il file con quel nome dentro la cartella dell'archivio
     * @pre nome non null e non vuoto
     * @throws IllegalArgumentException se nome è null o vuoto
     */
    public File file(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del file è obbligatorio");
        }
        return new File(cartella, nome);
    }

    /**
     * @brief Prepara la cartella e stabilisce se è il primo avvio.
     *
     * - Crea la cartella se non esiste (NFC-14).
     * - Se nessuno dei file esiste è il primo avvio (NFC-18): restituisce true.
     * - Se esistono tutti i file restituisce false.
     * - Se ne esiste solo una parte lancia un'eccezione che indica i file mancanti (NFC-19);
     *   in questo caso non crea né modifica alcun file.
     * @param fileArchivio tutti i file che compongono l'archivio
     * @return true se è il primo avvio, false se l'archivio è completo
     * @pre fileArchivio non null, non vuoto e senza elementi null
     * @throws IllegalArgumentException se una precondizione è violata
     * @throws ArchivioException se la cartella non si può creare, se il percorso esiste ma non è
     *         una cartella, o se l'archivio è incompleto (il messaggio indica i file mancanti)
     * @post se restituisce un valore, la cartella esiste
     */
    public boolean preparaAvvio(List<File> fileArchivio) throws ArchivioException {
        if (fileArchivio == null || fileArchivio.isEmpty() || fileArchivio.contains(null)) {
            throw new IllegalArgumentException("Serve l'elenco completo dei file dell'archivio");
        }
        if (cartella.exists() && !cartella.isDirectory()) {
            throw new ArchivioException("Il percorso " + cartella.getPath() + " esiste ma non è una cartella");
        }

        List<String> mancanti = new ArrayList<>();
        for (File file : fileArchivio) {
            if (!file.isFile()) {
                mancanti.add(file.getName());
            }
        }

        if (!mancanti.isEmpty() && mancanti.size() < fileArchivio.size()) {
            // si controlla prima di creare la cartella: con un archivio incompleto non si tocca nulla (NFC-19)
            Collections.sort(mancanti);
            throw new ArchivioException("L'archivio in " + cartella.getPath() + " è incompleto: manca "
                    + String.join(", ", mancanti) + ". Ripristina i file mancanti (anche dalle copie .bak) e riavvia UniSpace.");
        }

        if (!cartella.isDirectory() && !cartella.mkdirs()) {
            throw new ArchivioException("Impossibile creare la cartella " + cartella.getPath());
        }
        return !mancanti.isEmpty();
    }
}
