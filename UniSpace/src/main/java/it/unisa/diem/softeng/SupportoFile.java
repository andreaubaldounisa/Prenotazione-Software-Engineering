package it.unisa.diem.softeng;

import it.unisa.diem.softeng.Eccezioni.ArchivioException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Lettura e scrittura dei file di testo dell'archivio, comuni a ArchivioAccountFile
 *        e ArchivioConfigurazioneFile (NFC-14, NFC-17, NFC-20, NFC-21).
 *
 * Scrittura sicura: le righe vanno in un file .tmp; se la scrittura riesce, la versione
 * precedente si copia nel file .bak e il .tmp sostituisce l'originale. Un errore in
 * qualunque passo lascia l'originale intatto. Classe di utilità visibile solo nel package.
 */
public final class SupportoFile {

    // classe di utilità: non si istanzia
    private SupportoFile() {
    }

    // ==================================================================
    // INPUT / OUTPUT
    // ==================================================================

    /**
     * @param file file da leggere
     * @return le righe del file, lette in UTF-8 (NFC-21)
     * @throws ArchivioException se il file non è leggibile; il messaggio indica il file (NFC-19)
     */
    public static List<String> leggi(File file) throws ArchivioException {
        List<String> righe = new ArrayList<>();
        try (BufferedReader lettore = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String riga = lettore.readLine();
            while (riga != null) {
                righe.add(riga);
                riga = lettore.readLine();
            }
        } catch (IOException e) {
            throw new ArchivioException("Impossibile leggere il file " + file.getPath());
        }
        return righe;
    }

    /**
     * @brief Sovrascrive il file con le righe date, in modo sicuro.
     * @param file file da scrivere; la cartella è creata se manca (NFC-14)
     * @param righe righe da scrivere, in UTF-8 (NFC-21)
     * @throws ArchivioException se un passo fallisce; il file resta nella versione precedente (NFC-17)
     * @post se il file esisteva, la sua versione precedente è in file.bak (NFC-20)
     */
    public static void scriviInSicurezza(File file, List<String> righe) throws ArchivioException {
        File cartella = file.getAbsoluteFile().getParentFile();
        if (cartella != null && !cartella.isDirectory() && !cartella.mkdirs()) {
            throw new ArchivioException("Impossibile creare la cartella " + cartella.getPath());
        }
        File temporaneo = new File(file.getPath() + ".tmp");
        File copiaDiSicurezza = new File(file.getPath() + ".bak");

        try (BufferedWriter scrittore = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(temporaneo), StandardCharsets.UTF_8))) {
            for (String riga : righe) {
                scrittore.write(riga);
                scrittore.newLine();
            }
        } catch (IOException e) {
            if (temporaneo.isFile()) {
                temporaneo.delete();
            }
            throw new ArchivioException("Impossibile salvare il file " + file.getPath());
        }

        try {
            if (file.exists()) {
                Files.copy(file.toPath(), copiaDiSicurezza.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
            try {
                Files.move(temporaneo.toPath(), file.toPath(),
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporaneo.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new ArchivioException("Impossibile salvare il file " + file.getPath());
        }
    }

    /**
     * @param file file che non rispetta il formato
     * @param motivo descrizione del problema
     * @return l'eccezione da lanciare, con un messaggio che indica il file (NFC-19)
     */
    public static ArchivioException nonConforme(File file, String motivo) {
        return new ArchivioException("Il file " + file.getPath() + " non è conforme al formato atteso: " + motivo);
    }
}
